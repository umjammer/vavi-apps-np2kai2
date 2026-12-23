// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normRoundPackToF32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normRoundPackToF32.c
 */
@SuppressWarnings("unused")
public final class S_normRoundPackToF32 {

    private S_normRoundPackToF32() {}

    public static int softfloat_normRoundPackToF32(int sign, int exp, int sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int uZ = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(sig) - 1;
        exp -= shiftDist;
        if (7 <= shiftDist && Integer.compareUnsigned(exp, 0xFD) < 0) {
            st32(uZ + ui32_f32.ui, (sign << 31) + ((sig != 0 ? exp : 0) << 23) + (sig << shiftDist - 7));
            copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(sign, exp, sig << shiftDist, fp + 4), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
