// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normRoundPackToF16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normRoundPackToF16.c
 */
@SuppressWarnings("unused")
public final class S_normRoundPackToF16 {

    private S_normRoundPackToF16() {}

    public static int softfloat_normRoundPackToF16(int sign, int exp, int sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int uZ = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros16(sig & 0xffff) - 1;
        exp -= shiftDist;
        if (4 <= shiftDist && Integer.compareUnsigned(exp, 0x1D) < 0) {
            st16(uZ + ui16_f16.ui, (sign << 15) + (((sig != 0 ? exp : 0) & 0xffff) << 10) + (sig << shiftDist - 4) & 0xffff);
            copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, exp, sig << shiftDist, fp + 4), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
