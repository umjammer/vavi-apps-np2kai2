// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_f16.c
 */
@SuppressWarnings("unused")
public final class I32_to_f16 {

    private I32_to_f16() {}

    public static int i32_to_f16(int a, int ret_) {
        final int fp = enter(16);
        int sign = 0;
        int absA = 0;
        int shiftDist = 0;
        final int u = fp + 0;
        int sig = 0;
        sign = a < 0 ? 1 : 0;
        absA = sign != 0 ? -a : a;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(absA) - 21;
        if (0 <= shiftDist) {
            st16(u + ui16_f16.ui, (a != 0 ? (sign << 15) + ((0x18 - shiftDist & 0xffff) << 10) + (absA << shiftDist) : 0) & 0xffff);
            copy(ret_, u + ui16_f16.f, sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            shiftDist += 4;
            sig = shiftDist < 0 ? absA >>> -shiftDist | (absA << (shiftDist & 31) != 0 ? 1 : 0) : absA << shiftDist;
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, 0x1C - shiftDist, sig, fp + 4), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
