// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_rem.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_rem.c
 */
@SuppressWarnings("unused")
public final class F128_rem {

    private F128_rem() {}

    public static int f128_rem(int a, int b, int ret_) {
        final int fp = enter(480);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        final int sigA = fp + 16;
        final int uB = fp + 32;
        long uiB64 = 0;
        long uiB0 = 0;
        int expB = 0;
        final int sigB = fp + 48;
        final int normExpSig = fp + 64;
        final int rem = fp + 88;
        int expDiff = 0;
        int q = 0;
        int recip32 = 0;
        long q64 = 0;
        final int term = fp + 104;
        final int altRem = fp + 120;
        final int meanRem = fp + 136;
        int signRem = 0;
        final int uiZ = fp + 152;
        final int uZ = fp + 168;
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
                        expB = (int) (uiB64 >>> 48) & 0x7FFF;
                        st64(sigB + uint128.v64, uiB64 & 0xffffffffffffL);
                        st64(sigB + uint128.v0, uiB0);
                        if (expA == 0x7FFF) {
                            if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0 || expB == 0x7FFF && (ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                break L2;
                            }
                            break L3;
                        }
                        if (expB == 0x7FFF) {
                            if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                break L2;
                            }
                            copy(ret_, a, sw_float128_t.SIZEOF);
                            leave(fp + 480);
                            return ret_;
                        }
                        if (expB == 0) {
                            if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 184), exp32_sig128.SIZEOF);
                            expB = ld32(normExpSig + exp32_sig128.exp);
                            copy(sigB, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                        }
                        if (expA == 0) {
                            if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                                copy(ret_, a, sw_float128_t.SIZEOF);
                                leave(fp + 480);
                                return ret_;
                            }
                            copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 208), exp32_sig128.SIZEOF);
                            expA = ld32(normExpSig + exp32_sig128.exp);
                            copy(sigA, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                        }
                        st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                        st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x1000000000000L);
                        copy(rem, sigA, uint128.SIZEOF);
                        expDiff = expA - expB;
                        if (expDiff < 1) {
                            if (expDiff < -1) {
                                copy(ret_, a, sw_float128_t.SIZEOF);
                                leave(fp + 480);
                                return ret_;
                            }
                            if (expDiff != 0) {
                                expB--;
                                copy(sigB, Primitives_h.softfloat_add128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 232), uint128.SIZEOF);
                                q = 0;
                            } else {
                                q = Primitives_h.softfloat_le128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), ld64(rem + uint128.v64), ld64(rem + uint128.v0));
                                if (q != 0) {
                                    copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 248), uint128.SIZEOF);
                                }
                            }
                        } else {
                            recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (ld64(sigB + uint128.v64) >>> 17));
                            expDiff -= 30;
                            for (; ; ) {
                                q64 = ((int) (ld64(rem + uint128.v64) >>> 19) & 0xffffffffL) * (recip32 & 0xffffffffL);
                                if (expDiff < 0) {
                                    break;
                                }
                                q = (int) (q64 + (0x80000000 & 0xffffffffL) >>> 32);
                                copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), 29, fp + 264), uint128.SIZEOF);
                                copy(term, Primitives_h.softfloat_mul128By32(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), q, fp + 280), uint128.SIZEOF);
                                copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 296), uint128.SIZEOF);
                                if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                    copy(rem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 312), uint128.SIZEOF);
                                }
                                expDiff -= 29;
                            }
                            // | (`expDiff' cannot be less than -29 here.)
                            q = (int) (q64 >>> 32) >>> (~expDiff & 31);
                            copy(rem, Primitives_h.softfloat_shortShiftLeft128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), expDiff + 30, fp + 328), uint128.SIZEOF);
                            copy(term, Primitives_h.softfloat_mul128By32(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), q, fp + 344), uint128.SIZEOF);
                            copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(term + uint128.v64), ld64(term + uint128.v0), fp + 360), uint128.SIZEOF);
                            if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                                copy(altRem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 376), uint128.SIZEOF);
                                break L1;
                            }
                        }
                        do {
                            copy(altRem, rem, uint128.SIZEOF);
                            q++;
                            copy(rem, Primitives_h.softfloat_sub128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 392), uint128.SIZEOF);
                        } while ((ld64(rem + uint128.v64) & 0x8000000000000000L) == 0);
                    }
                    copy(meanRem, Primitives_h.softfloat_add128(ld64(rem + uint128.v64), ld64(rem + uint128.v0), ld64(altRem + uint128.v64), ld64(altRem + uint128.v0), fp + 408), uint128.SIZEOF);
                    if ((ld64(meanRem + uint128.v64) & 0x8000000000000000L) != 0 || (ld64(meanRem + uint128.v64) | ld64(meanRem + uint128.v0)) == 0 && (q & 1) != 0) {
                        copy(rem, altRem, uint128.SIZEOF);
                    }
                    signRem = signA;
                    if ((ld64(rem + uint128.v64) & 0x8000000000000000L) != 0) {
                        signRem = signRem == 0 ? 1 : 0;
                        copy(rem, Primitives_h.softfloat_sub128(0L, 0L, ld64(rem + uint128.v64), ld64(rem + uint128.v0), fp + 424), uint128.SIZEOF);
                    }
                    copy(ret_, S_normRoundPackToF128.softfloat_normRoundPackToF128(signRem, expB - 1, ld64(rem + uint128.v64), ld64(rem + uint128.v0), fp + 440), sw_float128_t.SIZEOF);
                    leave(fp + 480);
                    return ret_;
                }
                copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 456), uint128.SIZEOF);
                break L4;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            st64(uiZ + uint128.v64, 0xffff800000000000L);
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 480);
        return ret_;
    }
}
