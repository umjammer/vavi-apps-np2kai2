// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normRoundPackToF128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normRoundPackToF128.c
 */
@SuppressWarnings("unused")
public final class S_normRoundPackToF128 {

    private S_normRoundPackToF128() {}

    public static int softfloat_normRoundPackToF128(int sign, int exp, long sig64, long sig0, int ret_) {
        final int fp = enter(112);
        int shiftDist = 0;
        final int sig128 = fp + 0;
        final int uZ = fp + 16;
        long sigExtra = 0;
        final int sig128Extra = fp + 32;
        if (sig64 == 0) {
            exp -= 64;
            sig64 = sig0;
            sig0 = 0L;
        }
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig64) - 15;
        exp -= shiftDist;
        if (0 <= shiftDist) {
            if (shiftDist != 0) {
                copy(sig128, Primitives_h.softfloat_shortShiftLeft128(sig64, sig0, shiftDist, fp + 56), uint128.SIZEOF);
                sig64 = ld64(sig128 + uint128.v64);
                sig0 = ld64(sig128 + uint128.v0);
            }
            if (Integer.compareUnsigned(exp, 0x7FFD) < 0) {
                st64(uZ + ui128_f128.ui + uint128.v64, ((long) sign << 63) + ((long) ((sig64 | sig0) != 0 ? exp : 0) << 48) + sig64);
                st64(uZ + ui128_f128.ui + uint128.v0, sig0);
                copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
                leave(fp + 112);
                return ret_;
            }
            sigExtra = 0L;
        } else {
            copy(sig128Extra, Primitives_h.softfloat_shortShiftRightJam128Extra(sig64, sig0, 0L, -shiftDist, fp + 72), uint128_extra.SIZEOF);
            sig64 = ld64(sig128Extra + uint128_extra.v + uint128.v64);
            sig0 = ld64(sig128Extra + uint128_extra.v + uint128.v0);
            sigExtra = ld64(sig128Extra + uint128_extra.extra);
        }
        copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(sign, exp, sig64, sig0, sigExtra, fp + 96), sw_float128_t.SIZEOF);
        leave(fp + 112);
        return ret_;
    }
}
