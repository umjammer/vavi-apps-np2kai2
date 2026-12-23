// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normRoundPackToF64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normRoundPackToF64.c
 */
@SuppressWarnings("unused")
public final class S_normRoundPackToF64 {

    private S_normRoundPackToF64() {}

    public static int softfloat_normRoundPackToF64(int sign, int exp, long sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int uZ = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig) - 1;
        exp -= shiftDist;
        if (10 <= shiftDist && Integer.compareUnsigned(exp, 0x7FD) < 0) {
            st64(uZ + ui64_f64.ui, ((long) sign << 63) + ((long) (sig != 0 ? exp : 0) << 52) + (sig << shiftDist - 10));
            copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(sign, exp, sig << shiftDist, fp + 8), sw_float64_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
