// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_sqrt.c
 */
@SuppressWarnings("unused")
public final class F128_sqrt {

    private F128_sqrt() {}

    public static int f128_sqrt(int a, int ret_) {
        final int fp = enter(544);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        final int sigA = fp + 16;
        final int uiZ = fp + 32;
        final int normExpSig = fp + 48;
        int expZ = 0;
        int sig32A = 0;
        int recipSqrt32 = 0;
        int sig32Z = 0;
        final int rem = fp + 72;
        final int qs = fp + 88;
        int q = 0;
        long x64 = 0;
        long sig64Z = 0;
        final int y = fp + 104;
        final int term = fp + 120;
        long sigZExtra = 0;
        final int sigZ = fp + 136;
        final int uZ = fp + 152;
        L2: {
            L1: {
                copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
                uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
                uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
                signA = uiA64 >>> 63 != 0 ? 1 : 0;
                expA = (int) (uiA64 >>> 48) & 0x7FFF;
                st64(sigA + uint128.v64, uiA64 & 0xffffffffffffL);
                st64(sigA + uint128.v0, uiA0);
                if (expA == 0x7FFF) {
                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0) {
                        copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, 0L, 0L, fp + 168), uint128.SIZEOF);
                        break L2;
                    }
                    if (signA == 0) {
                        copy(ret_, a, sw_float128_t.SIZEOF);
                        leave(fp + 544);
                        return ret_;
                    }
                    break L1;
                }
                if (signA != 0) {
                    if (((long) expA | ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                        copy(ret_, a, sw_float128_t.SIZEOF);
                        leave(fp + 544);
                        return ret_;
                    }
                    break L1;
                }
                if (expA == 0) {
                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                        copy(ret_, a, sw_float128_t.SIZEOF);
                        leave(fp + 544);
                        return ret_;
                    }
                    copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 184), exp32_sig128.SIZEOF);
                    expA = ld32(normExpSig + exp32_sig128.exp);
                    copy(sigA, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                }
                // | (`sig32Z' is guaranteed to be a lower bound on the square root of
                // | `sig32A', which makes `sig32Z' also a lower bound on the square root of
                // | `sigA'.)
                expZ = (expA - 0x3FFF >> 1) + 0x3FFE;
                expA &= 1;
                st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                sig32A = (int) (ld64(sigA + uint128.v64) >>> 17);
                recipSqrt32 = S_approxRecipSqrt32_1.softfloat_approxRecipSqrt32_1(expA, sig32A);
                sig32Z = (int) ((sig32A & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32);
                if (expA != 0) {
                    sig32Z >>>= 1;
                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), 12, fp + 208), uint128.SIZEOF);
                } else {
                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), 13, fp + 224), uint128.SIZEOF);
                }
                st32(qs + 8, sig32Z);
                st64(rem + uint128.v64, ld64(rem + uint128.v64) - (sig32Z & 0xffffffffL) * (sig32Z & 0xffffffffL));
                q = (int) (((int) (ld64(rem + uint128.v64) >>> 2) & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32);
                x64 = (sig32Z & 0xffffffffL) << 32;
                sig64Z = x64 + ((q & 0xffffffffL) << 3);
                copy(y, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 240), uint128.SIZEOF);
                // | (Repeating this loop is a rare occurrence.)
                for (; ; ) {
                    copy(term, Primitives_h.softfloat_mul64ByShifted32To128(x64 + sig64Z, q, fp + 256), uint128.SIZEOF);
                    copy(rem, Primitives_h.softfloat_sub128(ld64(y + uint128.v64), ld64(y + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 272), uint128.SIZEOF);
                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) == 0) {
                        break;
                    }
                    q--;
                    sig64Z -= (long) (1 << 3);
                }
                st32(qs + 4, q);
                q = (int) ((ld64(rem + uint128.v64) >>> 2) * (recipSqrt32 & 0xffffffffL) >>> 32);
                copy(y, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 288), uint128.SIZEOF);
                sig64Z <<= 1;
                // | (Repeating this loop is a rare occurrence.)
                for (; ; ) {
                    copy(term, Primitives_h.softfloat_shortShiftLeft128(0L, sig64Z, 32, fp + 304), uint128.SIZEOF);
                    copy(term, Primitives_h.softfloat_add128(ld64(term + uint128.v64), ld64(term + uint128.v0), 0L, (q & 0xffffffffL) << 6, fp + 320), uint128.SIZEOF);
                    copy(term, Primitives_h.softfloat_mul128By32(ld64(term + uint128.v64), ld64(term + uint128.v0), q, fp + 336), uint128.SIZEOF);
                    copy(rem, Primitives_h.softfloat_sub128(ld64(y + uint128.v64), ld64(y + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 352), uint128.SIZEOF);
                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) == 0) {
                        break;
                    }
                    q--;
                }
                st32(qs, q);
                q = (int) (((ld64(rem + uint128.v64) >>> 2) * (recipSqrt32 & 0xffffffffL) >>> 32) + 2L);
                sigZExtra = (q & 0xffffffffL) << 59;
                copy(term, Primitives_h.softfloat_shortShiftLeft128(0L, ld32(qs + 4) & 0xffffffffL, 53, fp + 368), uint128.SIZEOF);
                copy(sigZ, Primitives_h.softfloat_add128((ld32(qs + 8) & 0xffffffffL) << 18, ((ld32(qs) & 0xffffffffL) << 24) + (long) (q >>> 5), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 384), uint128.SIZEOF);
                if ((q & 0xF) <= 2) {
                    q &= ~3;
                    sigZExtra = (q & 0xffffffffL) << 59;
                    copy(y, Primitives_h.softfloat_shortShiftLeft128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), 6, fp + 400), uint128.SIZEOF);
                    st64(y + uint128.v0, ld64(y + uint128.v0) | sigZExtra >>> 58);
                    copy(term, Primitives_h.softfloat_sub128(ld64(y + uint128.v64), ld64(y + uint128.v0), 0L, q & 0xffffffffL, fp + 416), uint128.SIZEOF);
                    copy(y, Primitives_h.softfloat_mul64ByShifted32To128(ld64(term + uint128.v0), q, fp + 432), uint128.SIZEOF);
                    copy(term, Primitives_h.softfloat_mul64ByShifted32To128(ld64(term + uint128.v64), q, fp + 448), uint128.SIZEOF);
                    copy(term, Primitives_h.softfloat_add128(ld64(term + uint128.v64), ld64(term + uint128.v0), 0L, ld64(y + uint128.v64), fp + 464), uint128.SIZEOF);
                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 20, fp + 480), uint128.SIZEOF);
                    copy(term, Primitives_h.softfloat_sub128(ld64(term + uint128.v64), ld64(term + uint128.v0), ld64(rem + uint128.v64), ld64(rem + uint128.v0), fp + 496), uint128.SIZEOF);
                    // | The concatenation of `term' and `y.v0' is now the negative remainder
                    // | (3 words altogether).
                    if ((ld64(term + uint128.v64) & 0x8000000000000000L) != 0) {
                        sigZExtra |= 1L;
                    } else {
                        if ((ld64(term + uint128.v64) | ld64(term + uint128.v0) | ld64(y + uint128.v0)) != 0) {
                            if (sigZExtra != 0) {
                                sigZExtra--;
                            } else {
                                copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), 0L, 1L, fp + 512), uint128.SIZEOF);
                                sigZExtra = (long) ~0;
                            }
                        }
                    }
                }
                copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(0, expZ, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, fp + 528), sw_float128_t.SIZEOF);
                leave(fp + 544);
                return ret_;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            st64(uiZ + uint128.v64, 0xffff800000000000L);
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 544);
        return ret_;
    }
}
