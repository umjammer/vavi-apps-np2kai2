// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_div.c
 */
@SuppressWarnings("unused")
public final class F16_div {

    private F16_div() {}

    public static int f16_div(int a, int b, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA = 0;
        int signA = 0;
        int expA = 0;
        int sigA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        int signB = 0;
        int expB = 0;
        int sigB = 0;
        int signZ = 0;
        final int normExpSig = fp + 8;
        int expZ = 0;
        int index = 0;
        int r0 = 0;
        int sigZ = 0;
        int rem = 0;
        int uiZ = 0;
        final int uZ = fp + 16;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
                            uiA = ldu16(uA + ui16_f16.ui);
                            signA = (uiA & 0xffff) >> 15;
                            expA = uiA >>> 10 & 0x1F;
                            sigA = uiA & 0x03FF;
                            copy(uB + ui16_f16.f, b, sw_float16_t.SIZEOF);
                            uiB = ldu16(uB + ui16_f16.ui);
                            signB = (uiB & 0xffff) >> 15;
                            expB = uiB >>> 10 & 0x1F;
                            sigB = uiB & 0x03FF;
                            signZ = signA ^ signB;
                            if (expA == 0x1F) {
                                if (sigA != 0) {
                                    break L1;
                                }
                                if (expB == 0x1F) {
                                    if (sigB != 0) {
                                        break L1;
                                    }
                                    break L2;
                                }
                                break L3;
                            }
                            if (expB == 0x1F) {
                                if (sigB != 0) {
                                    break L1;
                                }
                                break L4;
                            }
                            if (expB == 0) {
                                if (sigB == 0) {
                                    if ((expA | sigA) == 0) {
                                        break L2;
                                    }
                                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_infinite);
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigB, fp + 20), exp8_sig16.SIZEOF);
                                expB = ld32(normExpSig + exp8_sig16.exp);
                                sigB = ld32(normExpSig + exp8_sig16.sig);
                            }
                            if (expA == 0) {
                                if (sigA == 0) {
                                    break L4;
                                }
                                copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigA, fp + 28), exp8_sig16.SIZEOF);
                                expA = ld32(normExpSig + exp8_sig16.exp);
                                sigA = ld32(normExpSig + exp8_sig16.sig);
                            }
                            expZ = expA - expB + 0xE;
                            sigA |= 0x0400;
                            sigB |= 0x0400;
                            if (Integer.compareUnsigned(sigA, sigB) < 0) {
                                expZ--;
                                sigA <<= 5;
                            } else {
                                sigA <<= 4;
                            }
                            index = sigB >>> 6 & 0xF;
                            r0 = ldu16(S_approxRecip_1Ks.softfloat_approxRecip_1k0s + index * 2) - (ldu16(S_approxRecip_1Ks.softfloat_approxRecip_1k1s + index * 2) * (sigB & 0x3F) >> 10) & 0xffff;
                            sigZ = sigA * r0 >>> 16;
                            rem = (sigA << 10) - sigZ * sigB;
                            sigZ += rem * r0 >>> 26;
                            sigZ++;
                            if ((sigZ & 7) == 0) {
                                sigZ &= ~1;
                                rem = (sigA << 10) - sigZ * sigB;
                                if ((rem & 0x8000) != 0) {
                                    sigZ -= 2;
                                } else {
                                    if (rem != 0) {
                                        sigZ |= 1;
                                    }
                                }
                            }
                            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(signZ, expZ, sigZ, fp + 36), sw_float16_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, uiB);
                        break L5;
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xFE00;
                    break L5;
                }
                uiZ = (signZ << 15) + (0x1F << 10) + 0;
                break L5;
            }
            uiZ = (signZ << 15) + (0 << 10) + 0;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
