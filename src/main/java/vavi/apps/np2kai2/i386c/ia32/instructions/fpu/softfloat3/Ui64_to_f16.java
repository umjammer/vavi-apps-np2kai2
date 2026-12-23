// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_f16.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_f16 {

    private Ui64_to_f16() {}

    public static int ui64_to_f16(long a, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int u = fp + 0;
        int sig = 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(a) - 53;
        if (0 <= shiftDist) {
            st16(u + ui16_f16.ui, (a != 0 ? (0 << 15) + ((0x18 - shiftDist & 0xffff) << 10) + ((int) a << shiftDist) : 0) & 0xffff);
            copy(ret_, u + ui16_f16.f, sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            shiftDist += 4;
            sig = (int) (shiftDist < 0 ? Primitives_h.softfloat_shortShiftRightJam64(a, -shiftDist) : (int) a << shiftDist & 0xffffffffL);
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(0, 0x1C - shiftDist, sig, fp + 4), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
