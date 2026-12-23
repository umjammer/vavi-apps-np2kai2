// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundPackToF128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundPackToF128.c
 */
@SuppressWarnings("unused")
public final class S_roundPackToF128 {

    private S_roundPackToF128() {}

    public static int softfloat_roundPackToF128(int sign, int exp, long sig64, long sig0, long sigExtra, int ret_) {
        final int fp = enter(96);
        int roundingMode = 0;
        int roundNearEven = 0;
        int doIncrement = 0;
        int isTiny = 0;
        final int sig128Extra = fp + 0;
        long uiZ64 = 0;
        long uiZ0 = 0;
        final int sig128 = fp + 24;
        final int uZ = fp + 40;
        L1: {
            roundingMode = Softfloat_state.softfloat_roundingMode;
            roundNearEven = roundingMode == Softfloat_h.softfloat_round_near_even ? 1 : 0;
            doIncrement = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
            if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                doIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) && sigExtra != 0 ? 1 : 0;
            }
            if (Integer.compareUnsigned(0x7FFD, exp) <= 0) {
                if (exp < 0) {
                    isTiny = Softfloat_state.softfloat_detectTininess == Softfloat_h.softfloat_tininess_beforeRounding || exp < -1 || doIncrement == 0 || Primitives_h.softfloat_lt128(sig64, sig0, 0x1ffffffffffffL, -1L) != 0 ? 1 : 0;
                    copy(sig128Extra, S_shiftRightJam128Extra.softfloat_shiftRightJam128Extra(sig64, sig0, sigExtra, -exp, fp + 56), uint128_extra.SIZEOF);
                    sig64 = ld64(sig128Extra + uint128_extra.v + uint128.v64);
                    sig0 = ld64(sig128Extra + uint128_extra.v + uint128.v0);
                    sigExtra = ld64(sig128Extra + uint128_extra.extra);
                    exp = 0;
                    if (isTiny != 0 && sigExtra != 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_underflow);
                    }
                    doIncrement = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
                    if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                        doIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) && sigExtra != 0 ? 1 : 0;
                    }
                } else if (0x7FFD < exp || exp == 0x7FFD && Primitives_h.softfloat_eq128(sig64, sig0, 0x1ffffffffffffL, -1L) != 0 && doIncrement != 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_overflow | Softfloat_h.softfloat_flag_inexact);
                    if (roundNearEven != 0 || roundingMode == Softfloat_h.softfloat_round_near_maxMag || roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                        uiZ64 = ((long) sign << 63) + ((long) 0x7FFF << 48) + 0L;
                        uiZ0 = 0L;
                    } else {
                        uiZ64 = ((long) sign << 63) + ((long) 0x7FFE << 48) + 0xffffffffffffL;
                        uiZ0 = -1L;
                    }
                    break L1;
                }
            }
            if (sigExtra != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            if (doIncrement != 0) {
                copy(sig128, Primitives_h.softfloat_add128(sig64, sig0, 0L, 1L, fp + 80), uint128.SIZEOF);
                sig64 = ld64(sig128 + uint128.v64);
                sig0 = ld64(sig128 + uint128.v0) & ~((long) (((sigExtra & 0x7fffffffffffffffL) == 0 ? 1 : 0) & roundNearEven));
            } else {
                if ((sig64 | sig0) == 0) {
                    exp = 0;
                }
            }
            uiZ64 = ((long) sign << 63) + ((long) exp << 48) + sig64;
            uiZ0 = sig0;
        }
        st64(uZ + ui128_f128.ui + uint128.v64, uiZ64);
        st64(uZ + ui128_f128.ui + uint128.v0, uiZ0);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
