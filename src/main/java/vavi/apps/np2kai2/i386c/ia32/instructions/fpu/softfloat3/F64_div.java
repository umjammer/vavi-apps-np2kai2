// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_div.c
 */
@SuppressWarnings("unused")
public final class F64_div {

    private F64_div() {}

    public static int f64_div(int a, int b, int ret_) {
        final int fp = enter(80);
        final int uA = fp + 0;
        long uiA = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uB = fp + 8;
        long uiB = 0;
        int signB = 0;
        int expB = 0;
        long sigB = 0;
        int signZ = 0;
        final int normExpSig = fp + 16;
        int expZ = 0;
        int recip32 = 0;
        int sig32Z = 0;
        int doubleTerm = 0;
        long rem = 0;
        int q = 0;
        long sigZ = 0;
        long uiZ = 0;
        final int uZ = fp + 32;
        L5: {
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
                            signB = uiB >>> 63 != 0 ? 1 : 0;
                            expB = (int) (uiB >>> 52) & 0x7FF;
                            sigB = uiB & 0xfffffffffffffL;
                            signZ = signA ^ signB;
                            if (expA == 0x7FF) {
                                if (sigA != 0) {
                                    break L1;
                                }
                                if (expB == 0x7FF) {
                                    if (sigB != 0) {
                                        break L1;
                                    }
                                    break L2;
                                }
                                break L3;
                            }
                            if (expB == 0x7FF) {
                                if (sigB != 0) {
                                    break L1;
                                }
                                break L4;
                            }
                            if (expB == 0) {
                                if (sigB == 0) {
                                    if (((long) expA | sigA) == 0) {
                                        break L2;
                                    }
                                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_infinite);
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigB, fp + 40), exp16_sig64.SIZEOF);
                                expB = ld32(normExpSig + exp16_sig64.exp);
                                sigB = ld64(normExpSig + exp16_sig64.sig);
                            }
                            if (expA == 0) {
                                if (sigA == 0) {
                                    break L4;
                                }
                                copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigA, fp + 56), exp16_sig64.SIZEOF);
                                expA = ld32(normExpSig + exp16_sig64.exp);
                                sigA = ld64(normExpSig + exp16_sig64.sig);
                            }
                            expZ = expA - expB + 0x3FE;
                            sigA |= 0x10000000000000L;
                            sigB |= 0x10000000000000L;
                            if (Long.compareUnsigned(sigA, sigB) < 0) {
                                expZ--;
                                sigA <<= 11;
                            } else {
                                sigA <<= 10;
                            }
                            sigB <<= 11;
                            recip32 = S_approxRecip32_1.softfloat_approxRecip32_1((int) (sigB >>> 32)) - 2;
                            sig32Z = (int) (((int) (sigA >>> 32) & 0xffffffffL) * (recip32 & 0xffffffffL) >>> 32);
                            doubleTerm = sig32Z << 1;
                            rem = (sigA - (doubleTerm & 0xffffffffL) * ((int) (sigB >>> 32) & 0xffffffffL) << 28) - (doubleTerm & 0xffffffffL) * (long) ((int) sigB >>> 4);
                            q = (int) ((((int) (rem >>> 32) & 0xffffffffL) * (recip32 & 0xffffffffL) >>> 32) + 4L);
                            sigZ = ((sig32Z & 0xffffffffL) << 32) + ((q & 0xffffffffL) << 4);
                            if ((sigZ & (long) 0x1FF) < (long) (4 << 4)) {
                                q &= ~7;
                                sigZ &= ~((long) 0x7F);
                                doubleTerm = q << 1;
                                rem = (rem - (doubleTerm & 0xffffffffL) * ((int) (sigB >>> 32) & 0xffffffffL) << 28) - (doubleTerm & 0xffffffffL) * (long) ((int) sigB >>> 4);
                                if ((rem & 0x8000000000000000L) != 0) {
                                    sigZ -= (long) (1 << 7);
                                } else {
                                    if (rem != 0) {
                                        sigZ |= 1L;
                                    }
                                }
                            }
                            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(signZ, expZ, sigZ, fp + 72), sw_float64_t.SIZEOF);
                            leave(fp + 80);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, uiB);
                        break L5;
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xfff8000000000000L;
                    break L5;
                }
                uiZ = ((long) signZ << 63) + ((long) 0x7FF << 52) + 0L;
                break L5;
            }
            uiZ = ((long) signZ << 63) + (0L << 52) + 0L;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 80);
        return ret_;
    }
}
