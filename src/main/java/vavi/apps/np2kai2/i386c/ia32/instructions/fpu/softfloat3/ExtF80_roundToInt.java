// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_roundToInt;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_roundToInt.c
 */
@SuppressWarnings("unused")
public final class ExtF80_roundToInt {

    private ExtF80_roundToInt() {}

    public static int extF80_roundToInt(int a, int roundingMode, int exact, int ret_) {
        final int fp = enter(96);
        final int uA = fp + 0;
        int uiA64 = 0;
        int signUI64 = 0;
        int exp = 0;
        long sigA = 0;
        int uiZ64 = 0;
        long sigZ = 0;
        final int normExpSig = fp + 16;
        final int uiZ = fp + 32;
        long lastBitMask = 0;
        long roundBitsMask = 0;
        final int uZ = fp + 48;
        L1: {
            copy(uA + Anon_ExtF80_roundToInt.f, a, sw_extFloat80_t.SIZEOF);
            uiA64 = ldu16(uA + Anon_ExtF80_roundToInt.s + sw_extFloat80_t.signExp);
            signUI64 = uiA64 & (1 << 15 | 0);
            exp = uiA64 & 0x7FFF;
            sigA = ld64(uA + Anon_ExtF80_roundToInt.s + sw_extFloat80_t.signif);
            if ((sigA & 0x8000000000000000L) == 0 && exp != 0x7FFF) {
                if (sigA == 0) {
                    uiZ64 = signUI64;
                    sigZ = 0L;
                    break L1;
                }
                copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigA, fp + 64), exp32_sig64.SIZEOF);
                exp += ld32(normExpSig + exp32_sig64.exp);
                sigA = ld64(normExpSig + exp32_sig64.sig);
            }
            if (0x403E <= exp) {
                if (exp == 0x7FFF) {
                    if ((sigA & 0x7fffffffffffffffL) != 0) {
                        copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, sigA, 0, 0L, fp + 80), uint128.SIZEOF);
                        uiZ64 = (int) ld64(uiZ + uint128.v64);
                        sigZ = ld64(uiZ + uint128.v0);
                        break L1;
                    }
                    sigZ = 0x8000000000000000L;
                } else {
                    sigZ = sigA;
                }
                uiZ64 = signUI64 | exp;
                break L1;
            }
            if (exp <= 0x3FFE) {
                L2: {
                    if (exact != 0) {
                        Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                    }
                    switch (roundingMode) {
                    case Softfloat_h.softfloat_round_near_even:
                        if ((sigA & 0x7fffffffffffffffL) == 0) {
                            break;
                        }
                    case Softfloat_h.softfloat_round_near_maxMag:
                        if (exp == 0x3FFE) {
                            break L2;
                        }
                        break;
                    case Softfloat_h.softfloat_round_min:
                        if (signUI64 != 0) {
                            break L2;
                        }
                        break;
                    case Softfloat_h.softfloat_round_max:
                        if (signUI64 == 0) {
                            break L2;
                        }
                        break;
                    }
                    uiZ64 = signUI64;
                    sigZ = 0L;
                    break L1;
                }
                uiZ64 = signUI64 | 0x3FFF;
                sigZ = 0x8000000000000000L;
                break L1;
            }
            uiZ64 = signUI64 | exp;
            lastBitMask = 1L << 0x403E - exp;
            roundBitsMask = lastBitMask - 1L;
            sigZ = sigA;
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                sigZ += lastBitMask >>> 1;
            } else if (roundingMode == Softfloat_h.softfloat_round_near_even) {
                sigZ += lastBitMask >>> 1;
                if ((sigZ & roundBitsMask) == 0) {
                    sigZ &= ~lastBitMask;
                }
            } else if (roundingMode == (signUI64 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                sigZ += roundBitsMask;
            }
            sigZ &= ~roundBitsMask;
            if (sigZ == 0) {
                uiZ64++;
                sigZ = 0x8000000000000000L;
            }
            if (sigZ != sigA) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
        }
        st16(uZ + Anon_ExtF80_roundToInt.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_ExtF80_roundToInt.s + sw_extFloat80_t.signif, sigZ);
        copy(ret_, uZ + Anon_ExtF80_roundToInt.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
