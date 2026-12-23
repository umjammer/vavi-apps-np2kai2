// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundPackToExtF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_S_roundPackToExtF80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundPackToExtF80.c
 */
@SuppressWarnings("unused")
public final class S_roundPackToExtF80 {

    private S_roundPackToExtF80() {}

    public static int softfloat_roundPackToExtF80(int sign, int exp, long sig, long sigExtra, int roundingPrecision, int ret_) {
        final int fp = enter(48);
        int roundingMode = 0;
        int roundNearEven = 0;
        long roundIncrement = 0;
        long roundMask = 0;
        long roundBits = 0;
        int isTiny = 0;
        int doIncrement = 0;
        final int sig64Extra = fp + 0;
        final int uZ = fp + 16;
        L2: {
            L1: {
                roundingMode = Softfloat_state.softfloat_roundingMode;
                roundNearEven = roundingMode == Softfloat_h.softfloat_round_near_even ? 1 : 0;
                if (roundingPrecision == 80) {
                    break L1;
                }
                if (roundingPrecision == 64) {
                    roundIncrement = 1024L;
                    roundMask = 2047L;
                } else if (roundingPrecision == 32) {
                    roundIncrement = 0x8000000000L;
                    roundMask = 0xffffffffffL;
                } else {
                    break L1;
                }
                sig |= (long) (sigExtra != 0L ? 1 : 0);
                if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                    roundIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) ? roundMask : 0L;
                }
                roundBits = sig & roundMask;
                if (Integer.compareUnsigned(0x7FFD, exp - 1) <= 0) {
                    if (exp <= 0) {
                        isTiny = Softfloat_state.softfloat_detectTininess == Softfloat_h.softfloat_tininess_beforeRounding || exp < 0 || Long.compareUnsigned(sig, sig + roundIncrement) <= 0 ? 1 : 0;
                        sig = Primitives_h.softfloat_shiftRightJam64(sig, 1 - exp);
                        roundBits = sig & roundMask;
                        if (roundBits != 0) {
                            if (isTiny != 0) {
                                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_underflow);
                            }
                            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                        }
                        sig += roundIncrement;
                        exp = (sig & 0x8000000000000000L) != 0L ? 1 : 0;
                        roundIncrement = roundMask + 1L;
                        if (roundNearEven != 0 && roundBits << 1 == roundIncrement) {
                            roundMask |= roundIncrement;
                        }
                        sig &= ~roundMask;
                        break L2;
                    }
                    if (0x7FFE < exp || exp == 0x7FFE && Long.compareUnsigned(sig + roundIncrement, sig) < 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_overflow | Softfloat_h.softfloat_flag_inexact);
                        if (roundNearEven != 0 || roundingMode == Softfloat_h.softfloat_round_near_maxMag || roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                            exp = 0x7FFF;
                            sig = 0x8000000000000000L;
                        } else {
                            exp = 0x7FFE;
                            sig = ~roundMask;
                        }
                        break L2;
                    }
                }
                if (roundBits != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                sig = sig + roundIncrement;
                if (Long.compareUnsigned(sig, roundIncrement) < 0) {
                    exp++;
                    sig = 0x8000000000000000L;
                }
                roundIncrement = roundMask + 1L;
                if (roundNearEven != 0 && roundBits << 1 == roundIncrement) {
                    roundMask |= roundIncrement;
                }
                sig &= ~roundMask;
                break L2;
            }
            doIncrement = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
            if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                doIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) && sigExtra != 0 ? 1 : 0;
            }
            if (Integer.compareUnsigned(0x7FFD, exp - 1) <= 0) {
                if (exp <= 0) {
                    isTiny = Softfloat_state.softfloat_detectTininess == Softfloat_h.softfloat_tininess_beforeRounding || exp < 0 || doIncrement == 0 || Long.compareUnsigned(sig, -1L) < 0 ? 1 : 0;
                    copy(sig64Extra, Primitives_h.softfloat_shiftRightJam64Extra(sig, sigExtra, 1 - exp, fp + 32), uint64_extra.SIZEOF);
                    exp = 0;
                    sig = ld64(sig64Extra + uint64_extra.v);
                    sigExtra = ld64(sig64Extra + uint64_extra.extra);
                    if (sigExtra != 0) {
                        if (isTiny != 0) {
                            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_underflow);
                        }
                        Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                    }
                    doIncrement = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
                    if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                        doIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) && sigExtra != 0 ? 1 : 0;
                    }
                    if (doIncrement != 0) {
                        sig++;
                        sig &= ~((long) (((sigExtra & 0x7fffffffffffffffL) == 0 ? 1 : 0) & roundNearEven));
                        exp = (sig & 0x8000000000000000L) != 0L ? 1 : 0;
                    }
                    break L2;
                }
                if (0x7FFE < exp || exp == 0x7FFE && sig == -1L && doIncrement != 0) {
                    roundMask = 0L;
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_overflow | Softfloat_h.softfloat_flag_inexact);
                    if (roundNearEven != 0 || roundingMode == Softfloat_h.softfloat_round_near_maxMag || roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                        exp = 0x7FFF;
                        sig = 0x8000000000000000L;
                    } else {
                        exp = 0x7FFE;
                        sig = ~roundMask;
                    }
                    break L2;
                }
            }
            if (sigExtra != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            if (doIncrement != 0) {
                sig++;
                if (sig == 0) {
                    exp++;
                    sig = 0x8000000000000000L;
                } else {
                    sig &= ~((long) (((sigExtra & 0x7fffffffffffffffL) == 0 ? 1 : 0) & roundNearEven));
                }
            }
        }
        st16(uZ + Anon_S_roundPackToExtF80.s + sw_extFloat80_t.signExp, (sign << 15 | exp) & 0xffff);
        st64(uZ + Anon_S_roundPackToExtF80.s + sw_extFloat80_t.signif, sig);
        copy(ret_, uZ + Anon_S_roundPackToExtF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
