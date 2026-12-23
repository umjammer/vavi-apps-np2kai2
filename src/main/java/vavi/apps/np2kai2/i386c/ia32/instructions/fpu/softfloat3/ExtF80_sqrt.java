// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_sqrt;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_sqrt.c
 */
@SuppressWarnings("unused")
public final class ExtF80_sqrt {

    private ExtF80_sqrt() {}

    public static int extF80_sqrt(int a, int ret_) {
        final int fp = enter(304);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uiZ = fp + 16;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int normExpSig = fp + 32;
        int expZ = 0;
        int sig32A = 0;
        int recipSqrt32 = 0;
        int sig32Z = 0;
        final int rem = fp + 48;
        long q = 0;
        long x64 = 0;
        long sigZ = 0;
        final int y = fp + 64;
        final int term = fp + 80;
        long sigZExtra = 0;
        final int uZ = fp + 96;
        L3: {
            L2: {
                L1: {
                    copy(uA + Anon_ExtF80_sqrt.f, a, sw_extFloat80_t.SIZEOF);
                    uiA64 = ldu16(uA + Anon_ExtF80_sqrt.s + sw_extFloat80_t.signExp);
                    uiA0 = ld64(uA + Anon_ExtF80_sqrt.s + sw_extFloat80_t.signif);
                    signA = (uiA64 & 0xffff) >> 15;
                    expA = uiA64 & 0x7FFF;
                    sigA = uiA0;
                    if (expA == 0x7FFF) {
                        if ((sigA & 0x7fffffffffffffffL) != 0) {
                            copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, 0, 0L, fp + 112), uint128.SIZEOF);
                            uiZ64 = (int) ld64(uiZ + uint128.v64);
                            uiZ0 = ld64(uiZ + uint128.v0);
                            break L3;
                        }
                        if (signA == 0) {
                            copy(ret_, a, sw_extFloat80_t.SIZEOF);
                            leave(fp + 304);
                            return ret_;
                        }
                        break L1;
                    }
                    if (signA != 0) {
                        if (sigA == 0) {
                            break L2;
                        }
                        break L1;
                    }
                    if (expA == 0) {
                        expA = 1;
                    }
                    if ((sigA & 0x8000000000000000L) == 0) {
                        if (sigA == 0) {
                            break L2;
                        }
                        copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigA, fp + 128), exp32_sig64.SIZEOF);
                        expA += ld32(normExpSig + exp32_sig64.exp);
                        sigA = ld64(normExpSig + exp32_sig64.sig);
                    }
                    // | (`sig32Z' is guaranteed to be a lower bound on the square root of
                    // | `sig32A', which makes `sig32Z' also a lower bound on the square root of
                    // | `sigA'.)
                    expZ = (expA - 0x3FFF >> 1) + 0x3FFF;
                    expA &= 1;
                    sig32A = (int) (sigA >>> 32);
                    recipSqrt32 = S_approxRecipSqrt32_1.softfloat_approxRecipSqrt32_1(expA, sig32A);
                    sig32Z = (int) ((sig32A & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32);
                    if (expA != 0) {
                        sig32Z >>>= 1;
                        copy(rem, Primitives_h.softfloat_shortShiftLeft128(0L, sigA, 61, fp + 144), uint128.SIZEOF);
                    } else {
                        copy(rem, Primitives_h.softfloat_shortShiftLeft128(0L, sigA, 62, fp + 160), uint128.SIZEOF);
                    }
                    st64(rem + uint128.v64, ld64(rem + uint128.v64) - (sig32Z & 0xffffffffL) * (sig32Z & 0xffffffffL));
                    q = ((int) (ld64(rem + uint128.v64) >>> 2) & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32;
                    x64 = (sig32Z & 0xffffffffL) << 32;
                    sigZ = x64 + (q << 3);
                    copy(y, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 176), uint128.SIZEOF);
                    // | (Repeating this loop is a rare occurrence.)
                    for (; ; ) {
                        copy(term, Primitives_h.softfloat_mul64ByShifted32To128(x64 + sigZ, (int) q, fp + 192), uint128.SIZEOF);
                        copy(rem, Primitives_h.softfloat_sub128(ld64(y + uint128.v64), ld64(y + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 208), uint128.SIZEOF);
                        if ((ld64(rem + uint128.v64) & 0x8000000000000000L) == 0) {
                            break;
                        }
                        q--;
                        sigZ -= (long) (1 << 3);
                    }
                    q = ((ld64(rem + uint128.v64) >>> 2) * (recipSqrt32 & 0xffffffffL) >>> 32) + 2L;
                    x64 = sigZ;
                    sigZ = (sigZ << 1) + (q >>> 25);
                    sigZExtra = q << 39;
                    if ((q & (long) 0xFFFFFF) <= 2L) {
                        q &= ~((long) 0xFFFF);
                        sigZExtra = q << 39;
                        copy(term, Primitives_h.softfloat_mul64ByShifted32To128(x64 + (q >>> 27), (int) q, fp + 224), uint128.SIZEOF);
                        x64 = ((int) (q << 5) & 0xffffffffL) * ((int) q & 0xffffffffL);
                        copy(term, Primitives_h.softfloat_add128(ld64(term + uint128.v64), ld64(term + uint128.v0), 0L, x64, fp + 240), uint128.SIZEOF);
                        copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 28, fp + 256), uint128.SIZEOF);
                        copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 272), uint128.SIZEOF);
                        if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                            if (sigZExtra == 0) {
                                sigZ--;
                            }
                            sigZExtra--;
                        } else {
                            if ((ld64(rem + uint128.v64) | ld64(rem + uint128.v0)) != 0) {
                                sigZExtra |= 1L;
                            }
                        }
                    }
                    copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(0, expZ, sigZ, sigZExtra, Softfloat_state.extF80_roundingPrecision, fp + 288), sw_extFloat80_t.SIZEOF);
                    leave(fp + 304);
                    return ret_;
                }
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                uiZ64 = 0xFFFF;
                uiZ0 = 0xc000000000000000L;
                break L3;
            }
            uiZ64 = signA << 15 | 0;
            uiZ0 = 0L;
        }
        st16(uZ + Anon_ExtF80_sqrt.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_ExtF80_sqrt.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_ExtF80_sqrt.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 304);
        return ret_;
    }
}
