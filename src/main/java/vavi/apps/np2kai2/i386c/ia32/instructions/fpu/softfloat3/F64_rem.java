// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_rem.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_rem.c
 */
@SuppressWarnings("unused")
public final class F64_rem {

    private F64_rem() {}

    public static int f64_rem(int a, int b, int ret_) {
        final int fp = enter(80);
        final int uA = fp + 0;
        long uiA = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uB = fp + 8;
        long uiB = 0;
        int expB = 0;
        long sigB = 0;
        final int normExpSig = fp + 16;
        long rem = 0;
        int expDiff = 0;
        int q = 0;
        int recip32 = 0;
        long q64 = 0;
        long altRem = 0;
        long meanRem = 0;
        int signRem = 0;
        long uiZ = 0;
        final int uZ = fp + 32;
        L4: {
            L3: {
                L2: {
                    L1: {
                        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
                        uiA = ld64(uA + ui64_f64.ui);
                        signA = uiA >>> 63 != 0 ? 1 : 0;
                        expA = (int) (uiA >>> 52) & 0x7FF;
                        sigA = uiA & 0xfffffffffffffL;
                        copy(uB + ui64_f64.f, b, sw_float64_t.SIZEOF);
                        uiB = ld64(uB + ui64_f64.ui);
                        expB = (int) (uiB >>> 52) & 0x7FF;
                        sigB = uiB & 0xfffffffffffffL;
                        if (expA == 0x7FF) {
                            if (sigA != 0 || expB == 0x7FF && sigB != 0) {
                                break L2;
                            }
                            break L3;
                        }
                        if (expB == 0x7FF) {
                            if (sigB != 0) {
                                break L2;
                            }
                            copy(ret_, a, sw_float64_t.SIZEOF);
                            leave(fp + 80);
                            return ret_;
                        }
                        if (expA < expB - 1) {
                            copy(ret_, a, sw_float64_t.SIZEOF);
                            leave(fp + 80);
                            return ret_;
                        }
                        if (expB == 0) {
                            if (sigB == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigB, fp + 40), exp16_sig64.SIZEOF);
                            expB = ld32(normExpSig + exp16_sig64.exp);
                            sigB = ld64(normExpSig + exp16_sig64.sig);
                        }
                        if (expA == 0) {
                            if (sigA == 0) {
                                copy(ret_, a, sw_float64_t.SIZEOF);
                                leave(fp + 80);
                                return ret_;
                            }
                            copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigA, fp + 56), exp16_sig64.SIZEOF);
                            expA = ld32(normExpSig + exp16_sig64.exp);
                            sigA = ld64(normExpSig + exp16_sig64.sig);
                        }
                        rem = sigA | 0x10000000000000L;
                        sigB |= 0x10000000000000L;
                        expDiff = expA - expB;
                        if (expDiff < 1) {
                            if (expDiff < -1) {
                                copy(ret_, a, sw_float64_t.SIZEOF);
                                leave(fp + 80);
                                return ret_;
                            }
                            sigB <<= 9;
                            if (expDiff != 0) {
                                rem <<= 8;
                                q = 0;
                            } else {
                                rem <<= 9;
                                q = Long.compareUnsigned(sigB, rem) <= 0 ? 1 : 0;
                                if (q != 0) {
                                    rem -= sigB;
                                }
                            }
                        } else {
                            recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (sigB >>> 21));
                            // | Changing the shift of `rem' here requires also changing the initial
                            // | subtraction from `expDiff'.
                            rem <<= 9;
                            expDiff -= 30;
                            // | The scale of `sigB' affects how many bits are obtained during each
                            // | cycle of the loop.  Currently this is 29 bits per loop iteration,
                            // | the maximum possible.
                            sigB <<= 9;
                            for (; ; ) {
                                q64 = ((int) (rem >>> 32) & 0xffffffffL) * (recip32 & 0xffffffffL);
                                if (expDiff < 0) {
                                    break;
                                }
                                q = (int) (q64 + (0x80000000 & 0xffffffffL) >>> 32);
                                rem <<= 29;
                                rem -= (q & 0xffffffffL) * sigB;
                                if ((rem & 0x8000000000000000L) != 0) {
                                    rem += sigB;
                                }
                                expDiff -= 29;
                            }
                            // | (`expDiff' cannot be less than -29 here.)
                            q = (int) (q64 >>> 32) >>> (~expDiff & 31);
                            rem = (rem << expDiff + 30) - (q & 0xffffffffL) * sigB;
                            if ((rem & 0x8000000000000000L) != 0) {
                                altRem = rem + sigB;
                                break L1;
                            }
                        }
                        do {
                            altRem = rem;
                            q++;
                            rem -= sigB;
                        } while ((rem & 0x8000000000000000L) == 0);
                    }
                    meanRem = rem + altRem;
                    if ((meanRem & 0x8000000000000000L) != 0 || meanRem == 0 && (q & 1) != 0) {
                        rem = altRem;
                    }
                    signRem = signA;
                    if ((rem & 0x8000000000000000L) != 0) {
                        signRem = signRem == 0 ? 1 : 0;
                        rem = -rem;
                    }
                    copy(ret_, S_normRoundPackToF64.softfloat_normRoundPackToF64(signRem, expB, rem, fp + 72), sw_float64_t.SIZEOF);
                    leave(fp + 80);
                    return ret_;
                }
                uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, uiB);
                break L4;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xfff8000000000000L;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 80);
        return ret_;
    }
}
