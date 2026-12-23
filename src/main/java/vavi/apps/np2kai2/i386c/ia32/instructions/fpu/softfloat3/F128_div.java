// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_div.c
 */
@SuppressWarnings("unused")
public final class F128_div {

    private F128_div() {}

    public static int f128_div(int a, int b, int ret_) {
        final int fp = enter(464);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        final int sigA = fp + 16;
        final int uB = fp + 32;
        long uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        int expB = 0;
        final int sigB = fp + 48;
        int signZ = 0;
        final int normExpSig = fp + 64;
        int expZ = 0;
        final int rem = fp + 88;
        int recip32 = 0;
        int ix = 0;
        long q64 = 0;
        int q = 0;
        final int term = fp + 104;
        final int qs = fp + 120;
        long sigZExtra = 0;
        final int sigZ = fp + 136;
        final int uiZ = fp + 152;
        final int uZ = fp + 168;
        L6: {
            L5: {
                L4: {
                    L3: {
                        L2: {
                            L1: {
                                copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
                                uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
                                uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
                                signA = uiA64 >>> 63 != 0 ? 1 : 0;
                                expA = (int) (uiA64 >>> 48) & 0x7FFF;
                                st64(sigA + uint128.v64, uiA64 & 0xffffffffffffL);
                                st64(sigA + uint128.v0, uiA0);
                                copy(uB + ui128_f128.f, b, sw_float128_t.SIZEOF);
                                uiB64 = ld64(uB + ui128_f128.ui + uint128.v64);
                                uiB0 = ld64(uB + ui128_f128.ui + uint128.v0);
                                signB = uiB64 >>> 63 != 0 ? 1 : 0;
                                expB = (int) (uiB64 >>> 48) & 0x7FFF;
                                st64(sigB + uint128.v64, uiB64 & 0xffffffffffffL);
                                st64(sigB + uint128.v0, uiB0);
                                signZ = signA ^ signB;
                                if (expA == 0x7FFF) {
                                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0) {
                                        break L1;
                                    }
                                    if (expB == 0x7FFF) {
                                        if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                            break L1;
                                        }
                                        break L2;
                                    }
                                    break L3;
                                }
                                if (expB == 0x7FFF) {
                                    if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                        break L1;
                                    }
                                    break L4;
                                }
                                if (expB == 0) {
                                    if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) == 0) {
                                        if (((long) expA | ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                                            break L2;
                                        }
                                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_infinite);
                                        break L3;
                                    }
                                    copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 184), exp32_sig128.SIZEOF);
                                    expB = ld32(normExpSig + exp32_sig128.exp);
                                    copy(sigB, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                                }
                                if (expA == 0) {
                                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                                        break L4;
                                    }
                                    copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 208), exp32_sig128.SIZEOF);
                                    expA = ld32(normExpSig + exp32_sig128.exp);
                                    copy(sigA, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                                }
                                expZ = expA - expB + 0x3FFE;
                                st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                                st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x1000000000000L);
                                copy(rem, sigA, uint128.SIZEOF);
                                if (Primitives_h.softfloat_lt128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0)) != 0) {
                                    expZ--;
                                    copy(rem, Primitives_h.softfloat_add128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 232), uint128.SIZEOF);
                                }
                                recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (ld64(sigB + uint128.v64) >>> 17));
                                ix = 3;
                                for (; ; ) {
                                    q64 = ((int) (ld64(rem + uint128.v64) >>> 19) & 0xffffffffL) * (recip32 & 0xffffffffL);
                                    q = (int) (q64 + (0x80000000 & 0xffffffffL) >>> 32);
                                    ix--;
                                    if (ix < 0) {
                                        break;
                                    }
                                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 248), uint128.SIZEOF);
                                    copy(term, Primitives_h.softfloat_mul128By32(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), q, fp + 264), uint128.SIZEOF);
                                    copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 280), uint128.SIZEOF);
                                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                        q--;
                                        copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 296), uint128.SIZEOF);
                                    }
                                    st32(qs + ix * 4, q);
                                }
                                if ((q + 1 & 7) < 2) {
                                    copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 312), uint128.SIZEOF);
                                    copy(term, Primitives_h.softfloat_mul128By32(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), q, fp + 328), uint128.SIZEOF);
                                    copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 344), uint128.SIZEOF);
                                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                        q--;
                                        copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 360), uint128.SIZEOF);
                                    } else if (Primitives_h.softfloat_le128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), ld64(rem + uint128.v64), ld64(rem + uint128.v0)) != 0) {
                                        q++;
                                        copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 376), uint128.SIZEOF);
                                    }
                                    if ((ld64(rem + uint128.v64) | ld64(rem + uint128.v0)) != 0) {
                                        q |= 1;
                                    }
                                }
                                sigZExtra = (q & 0xffffffffL) << 60;
                                copy(term, Primitives_h.softfloat_shortShiftLeft128(0L, ld32(qs + 4) & 0xffffffffL, 54, fp + 392), uint128.SIZEOF);
                                copy(sigZ, Primitives_h.softfloat_add128((ld32(qs + 8) & 0xffffffffL) << 19, ((ld32(qs) & 0xffffffffL) << 25) + (long) (q >>> 4), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 408), uint128.SIZEOF);
                                copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(signZ, expZ, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, fp + 424), sw_float128_t.SIZEOF);
                                leave(fp + 464);
                                return ret_;
                            }
                            copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 440), uint128.SIZEOF);
                            break L6;
                        }
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        st64(uiZ + uint128.v64, 0xffff800000000000L);
                        st64(uiZ + uint128.v0, 0L);
                        break L6;
                    }
                    st64(uiZ + uint128.v64, ((long) signZ << 63) + ((long) 0x7FFF << 48) + 0L);
                    break L5;
                }
                st64(uiZ + uint128.v64, ((long) signZ << 63) + (0L << 48) + 0L);
            }
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 464);
        return ret_;
    }
}
