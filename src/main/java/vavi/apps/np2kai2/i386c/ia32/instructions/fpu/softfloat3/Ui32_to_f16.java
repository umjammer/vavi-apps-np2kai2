// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui32_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui32_to_f16.c
 */
@SuppressWarnings("unused")
public final class Ui32_to_f16 {

    private Ui32_to_f16() {}

    public static int ui32_to_f16(int a, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int u = fp + 0;
        int sig = 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(a) - 21;
        if (0 <= shiftDist) {
            st16(u + ui16_f16.ui, (a != 0 ? (0 << 15) + ((0x18 - shiftDist & 0xffff) << 10) + (a << shiftDist) : 0) & 0xffff);
            copy(ret_, u + ui16_f16.f, sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            shiftDist += 4;
            sig = shiftDist < 0 ? a >>> -shiftDist | (a << (shiftDist & 31) != 0 ? 1 : 0) : a << shiftDist;
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(0, 0x1C - shiftDist, sig, fp + 4), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
