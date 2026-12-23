// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_rem.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_rem;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_rem.c
 */
@SuppressWarnings("unused")
public final class ExtF80_rem {

    private ExtF80_rem() {}

    public static int extF80_rem(int a, int b, int ret_) {
        final int fp = enter(464);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        int expB = 0;
        long sigB = 0;
        final int normExpSig = fp + 32;
        int expDiff = 0;
        final int rem = fp + 48;
        final int shiftedSigB = fp + 64;
        int q = 0;
        int recip32 = 0;
        long q64 = 0;
        final int term = fp + 80;
        final int altRem = fp + 96;
        final int meanRem = fp + 112;
        int signRem = 0;
        final int uiZ = fp + 128;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int uZ = fp + 144;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            copy(uA + Anon_ExtF80_rem.f, a, sw_extFloat80_t.SIZEOF);
                            uiA64 = ldu16(uA + Anon_ExtF80_rem.s + sw_extFloat80_t.signExp);
                            uiA0 = ld64(uA + Anon_ExtF80_rem.s + sw_extFloat80_t.signif);
                            signA = (uiA64 & 0xffff) >> 15;
                            expA = uiA64 & 0x7FFF;
                            sigA = uiA0;
                            copy(uB + Anon_ExtF80_rem.f, b, sw_extFloat80_t.SIZEOF);
                            uiB64 = ldu16(uB + Anon_ExtF80_rem.s + sw_extFloat80_t.signExp);
                            uiB0 = ld64(uB + Anon_ExtF80_rem.s + sw_extFloat80_t.signif);
                            expB = uiB64 & 0x7FFF;
                            sigB = uiB0;
                            if (expA == 0x7FFF) {
                                if ((sigA & 0x7fffffffffffffffL) != 0 || expB == 0x7FFF && (sigB & 0x7fffffffffffffffL) != 0) {
                                    break L2;
                                }
                                break L3;
                            }
                            if (expB == 0x7FFF) {
                                if ((sigB & 0x7fffffffffffffffL) != 0) {
                                    break L2;
                                }
                                // | Argument b is an infinity.  Doubling `expB' is an easy way to ensure
                                // | that `expDiff' later is less than -1, which will result in returning
                                // | a canonicalized version of argument a.
                                expB += expB;
                            }
                            if (expB == 0) {
                                expB = 1;
                            }
                            if ((sigB & 0x8000000000000000L) == 0) {
                                if (sigB == 0) {
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigB, fp + 160), exp32_sig64.SIZEOF);
                                expB += ld32(normExpSig + exp32_sig64.exp);
                                sigB = ld64(normExpSig + exp32_sig64.sig);
                            }
                            if (expA == 0) {
                                expA = 1;
                            }
                            if ((sigA & 0x8000000000000000L) == 0) {
                                if (sigA == 0) {
                                    expA = 0;
                                    break L4;
                                }
                                copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigA, fp + 176), exp32_sig64.SIZEOF);
                                expA += ld32(normExpSig + exp32_sig64.exp);
                                sigA = ld64(normExpSig + exp32_sig64.sig);
                            }
                            expDiff = expA - expB;
                            if (expDiff < -1) {
                                break L4;
                            }
                            copy(rem, Primitives_h.softfloat_shortShiftLeft128(0L, sigA, 32, fp + 192), uint128.SIZEOF);
                            copy(shiftedSigB, Primitives_h.softfloat_shortShiftLeft128(0L, sigB, 32, fp + 208), uint128.SIZEOF);
                            if (expDiff < 1) {
                                if (expDiff != 0) {
                                    expB--;
                                    copy(shiftedSigB, Primitives_h.softfloat_shortShiftLeft128(0L, sigB, 33, fp + 224), uint128.SIZEOF);
                                    q = 0;
                                } else {
                                    q = Long.compareUnsigned(sigB, sigA) <= 0 ? 1 : 0;
                                    if (q != 0) {
                                        copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(shiftedSigB + uint128.v64), ld64(shiftedSigB + uint128.v0), fp + 240), uint128.SIZEOF);
                                    }
                                }
                            } else {
                                recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (sigB >>> 32));
                                expDiff -= 30;
                                for (; ; ) {
                                    q64 = ((int) (ld64(rem + uint128.v64) >>> 2) & 0xffffffffL) * (recip32 & 0xffffffffL);
                                    if (expDiff < 0) {
                                        break;
                                    }
                                    q = (int) (q64 + (0x80000000 & 0xffffffffL) >>> 32);
                                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 256), uint128.SIZEOF);
                                    copy(term, Primitives_h.softfloat_mul64ByShifted32To128(sigB, q, fp + 272), uint128.SIZEOF);
                                    copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 288), uint128.SIZEOF);
                                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                        copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(shiftedSigB + uint128.v64), ld64(shiftedSigB + uint128.v0), fp + 304), uint128.SIZEOF);
                                    }
                                    expDiff -= 29;
                                }
                                // | (`expDiff' cannot be less than -29 here.)
                                q = (int) (q64 >>> 32) >>> (~expDiff & 31);
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), expDiff + 30, fp + 320), uint128.SIZEOF);
                                copy(term, Primitives_h.softfloat_mul64ByShifted32To128(sigB, q, fp + 336), uint128.SIZEOF);
                                copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 352), uint128.SIZEOF);
                                if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                    copy(altRem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(shiftedSigB + uint128.v64), ld64(shiftedSigB + uint128.v0), fp + 368), uint128.SIZEOF);
                                    break L1;
                                }
                            }
                            do {
                                copy(altRem, rem, uint128.SIZEOF);
                                q++;
                                copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(shiftedSigB + uint128.v64), ld64(shiftedSigB + uint128.v0), fp + 384), uint128.SIZEOF);
                            } while ((ld64(rem + uint128.v64) & 0x8000000000000000L) == 0);
                        }
                        copy(meanRem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(altRem + uint128.v64), ld64(altRem + uint128.v0), fp + 400), uint128.SIZEOF);
                        if ((ld64(meanRem + uint128.v64) & 0x8000000000000000L) != 0 || (ld64(meanRem + uint128.v64) | ld64(meanRem + uint128.v0)) == 0 && (q & 1) != 0) {
                            copy(rem, altRem, uint128.SIZEOF);
                        }
                        signRem = signA;
                        if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                            signRem = signRem == 0 ? 1 : 0;
                            copy(rem, Primitives_h.softfloat_sub128(0L, 0L, ld64(rem + uint128.v64), ld64(rem + uint128.v0), fp + 416), uint128.SIZEOF);
                        }
                        copy(ret_, S_normRoundPackToExtF80.softfloat_normRoundPackToExtF80(signRem, (ld64(rem + uint128.v64) | ld64(rem + uint128.v0)) != 0 ? expB + 32 : 0, ld64(rem + uint128.v64), ld64(rem + uint128.v0), 80, fp + 432), sw_extFloat80_t.SIZEOF);
                        leave(fp + 464);
                        return ret_;
                    }
                    copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, uiB64, uiB0, fp + 448), uint128.SIZEOF);
                    uiZ64 = (int) ld64(uiZ + uint128.v64);
                    uiZ0 = ld64(uiZ + uint128.v0);
                    break L5;
                }
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                uiZ64 = 0xFFFF;
                uiZ0 = 0xc000000000000000L;
                break L5;
            }
            if (expA < 1) {
                sigA >>>= 1 - expA;
                expA = 0;
            }
            uiZ64 = signA << 15 | expA;
            uiZ0 = sigA;
        }
        st16(uZ + Anon_ExtF80_rem.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_ExtF80_rem.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_ExtF80_rem.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 464);
        return ret_;
    }
}
