// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normRoundPackToExtF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normRoundPackToExtF80.c
 */
@SuppressWarnings("unused")
public final class S_normRoundPackToExtF80 {

    private S_normRoundPackToExtF80() {}

    public static int softfloat_normRoundPackToExtF80(int sign, int exp, long sig, long sigExtra, int roundingPrecision, int ret_) {
        final int fp = enter(48);
        int shiftDist = 0;
        final int sig128 = fp + 0;
        if (sig == 0) {
            exp -= 64;
            sig = sigExtra;
            sigExtra = 0L;
        }
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig);
        exp -= shiftDist;
        if (shiftDist != 0) {
            copy(sig128, Primitives_h.softfloat_shortShiftLeft128(sig, sigExtra, shiftDist, fp + 16), uint128.SIZEOF);
            sig = ld64(sig128 + uint128.v64);
            sigExtra = ld64(sig128 + uint128.v0);
        }
        copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(sign, exp, sig, sigExtra, roundingPrecision, fp + 32), sw_extFloat80_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
