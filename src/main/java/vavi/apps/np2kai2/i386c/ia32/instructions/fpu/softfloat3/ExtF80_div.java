// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_div;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_div.c
 */
@SuppressWarnings("unused")
public final class ExtF80_div {

    private ExtF80_div() {}

    public static int extF80_div(int a, int b, int ret_) {
        final int fp = enter(368);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        int expB = 0;
        long sigB = 0;
        int signZ = 0;
        final int normExpSig = fp + 32;
        int expZ = 0;
        final int rem = fp + 48;
        int recip32 = 0;
        long sigZ = 0;
        int ix = 0;
        long q64 = 0;
        int q = 0;
        final int term = fp + 64;
        long sigZExtra = 0;
        final int uiZ = fp + 80;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int uZ = fp + 96;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            copy(uA + Anon_ExtF80_div.f, a, sw_extFloat80_t.SIZEOF);
                            uiA64 = ldu16(uA + Anon_ExtF80_div.s + sw_extFloat80_t.signExp);
                            uiA0 = ld64(uA + Anon_ExtF80_div.s + sw_extFloat80_t.signif);
                            signA = (uiA64 & 0xffff) >> 15;
                            expA = uiA64 & 0x7FFF;
                            sigA = uiA0;
                            copy(uB + Anon_ExtF80_div.f, b, sw_extFloat80_t.SIZEOF);
                            uiB64 = ldu16(uB + Anon_ExtF80_div.s + sw_extFloat80_t.signExp);
                            uiB0 = ld64(uB + Anon_ExtF80_div.s + sw_extFloat80_t.signif);
                            signB = (uiB64 & 0xffff) >> 15;
                            expB = uiB64 & 0x7FFF;
                            sigB = uiB0;
                            signZ = signA ^ signB;
                            if (expA == 0x7FFF) {
                                if ((sigA & 0x7fffffffffffffffL) != 0) {
                                    break L1;
                                }
                                if (expB == 0x7FFF) {
                                    if ((sigB & 0x7fffffffffffffffL) != 0) {
                                        break L1;
                                    }
                                    break L2;
                                }
                                break L3;
                            }
                            if (expB == 0x7FFF) {
                                if ((sigB & 0x7fffffffffffffffL) != 0) {
                                    break L1;
                                }
                                break L4;
                            }
                            if (expB == 0) {
                                expB = 1;
                            }
                            if ((sigB & 0x8000000000000000L) == 0) {
                                if (sigB == 0) {
                                    if (sigA == 0) {
                                        break L2;
                                    }
                                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_infinite);
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigB, fp + 112), exp32_sig64.SIZEOF);
                                expB += ld32(normExpSig + exp32_sig64.exp);
                                sigB = ld64(normExpSig + exp32_sig64.sig);
                            }
                            if (expA == 0) {
                                expA = 1;
                            }
                            if ((sigA & 0x8000000000000000L) == 0) {
                                if (sigA == 0) {
                                    break L4;
                                }
                                copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigA, fp + 128), exp32_sig64.SIZEOF);
                                expA += ld32(normExpSig + exp32_sig64.exp);
                                sigA = ld64(normExpSig + exp32_sig64.sig);
                            }
                            expZ = expA - expB + 0x3FFF;
                            if (Long.compareUnsigned(sigA, sigB) < 0) {
                                expZ--;
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(0L, sigA, 32, fp + 144), uint128.SIZEOF);
                            } else {
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(0L, sigA, 31, fp + 160), uint128.SIZEOF);
                            }
                            recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (sigB >>> 32));
                            sigZ = 0L;
                            ix = 2;
                            for (; ; ) {
                                q64 = ((int) (ld64(rem + uint128.v64) >>> 2) & 0xffffffffL) * (recip32 & 0xffffffffL);
                                q = (int) (q64 + (0x80000000 & 0xffffffffL) >>> 32);
                                ix--;
                                if (ix < 0) {
                                    break;
                                }
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 176), uint128.SIZEOF);
                                copy(term, Primitives_h.softfloat_mul64ByShifted32To128(sigB, q, fp + 192), uint128.SIZEOF);
                                copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 208), uint128.SIZEOF);
                                if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                    q--;
                                    copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), sigB >>> 32, sigB << 32, fp + 224), uint128.SIZEOF);
                                }
                                sigZ = (sigZ << 29) + (q & 0xffffffffL);
                            }
                            if ((q + 1 & 0x3FFFFF) < 2) {
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 240), uint128.SIZEOF);
                                copy(term, Primitives_h.softfloat_mul64ByShifted32To128(sigB, q, fp + 256), uint128.SIZEOF);
                                copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 272), uint128.SIZEOF);
                                copy(term, Primitives_h.softfloat_shortShiftLeft128(0L, sigB, 32, fp + 288), uint128.SIZEOF);
                                if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                    q--;
                                    copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 304), uint128.SIZEOF);
                                } else if (Primitives_h.softfloat_le128(ld64(term + uint128.v64), ld64(term + uint128.v0), ld64(rem + uint128.v64), ld64(rem + uint128.v0)) != 0) {
                                    q++;
                                    copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 320), uint128.SIZEOF);
                                }
                                if ((ld64(rem + uint128.v64) | ld64(rem + uint128.v0)) != 0) {
                                    q |= 1;
                                }
                            }
                            sigZ = (sigZ << 6) + (long) (q >>> 23);
                            sigZExtra = (q & 0xffffffffL) << 41;
                            copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(signZ, expZ, sigZ, sigZExtra, Softfloat_state.extF80_roundingPrecision, fp + 336), sw_extFloat80_t.SIZEOF);
                            leave(fp + 368);
                            return ret_;
                        }
                        copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, uiB64, uiB0, fp + 352), uint128.SIZEOF);
                        uiZ64 = (int) ld64(uiZ + uint128.v64);
                        uiZ0 = ld64(uiZ + uint128.v0);
                        break L5;
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ64 = 0xFFFF;
                    uiZ0 = 0xc000000000000000L;
                    break L5;
                }
                uiZ64 = signZ << 15 | 0x7FFF;
                uiZ0 = 0x8000000000000000L;
                break L5;
            }
            uiZ64 = signZ << 15 | 0;
            uiZ0 = 0L;
        }
        st16(uZ + Anon_ExtF80_div.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_ExtF80_div.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_ExtF80_div.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 368);
        return ret_;
    }
}
