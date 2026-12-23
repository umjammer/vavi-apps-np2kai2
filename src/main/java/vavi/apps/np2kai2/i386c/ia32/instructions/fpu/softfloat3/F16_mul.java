// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_mul.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_mul.c
 */
@SuppressWarnings("unused")
public final class F16_mul {

    private F16_mul() {}

    public static int f16_mul(int a, int b, int ret_) {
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
        int magBits = 0;
        final int normExpSig = fp + 8;
        int expZ = 0;
        int sig32Z = 0;
        int sigZ = 0;
        int uiZ = 0;
        final int uZ = fp + 16;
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
                            if (sigA != 0 || expB == 0x1F && sigB != 0) {
                                break L1;
                            }
                            magBits = expB | sigB;
                            break L2;
                        }
                        if (expB == 0x1F) {
                            if (sigB != 0) {
                                break L1;
                            }
                            magBits = expA | sigA;
                            break L2;
                        }
                        if (expA == 0) {
                            if (sigA == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigA, fp + 20), exp8_sig16.SIZEOF);
                            expA = ld32(normExpSig + exp8_sig16.exp);
                            sigA = ld32(normExpSig + exp8_sig16.sig);
                        }
                        if (expB == 0) {
                            if (sigB == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigB, fp + 28), exp8_sig16.SIZEOF);
                            expB = ld32(normExpSig + exp8_sig16.exp);
                            sigB = ld32(normExpSig + exp8_sig16.sig);
                        }
                        expZ = expA + expB - 0xF;
                        sigA = (sigA | 0x0400) << 4;
                        sigB = (sigB | 0x0400) << 5;
                        sig32Z = sigA * sigB;
                        sigZ = sig32Z >>> 16;
                        if ((sig32Z & 0xFFFF) != 0) {
                            sigZ |= 1;
                        }
                        if (Integer.compareUnsigned(sigZ, 0x4000) < 0) {
                            expZ--;
                            sigZ <<= 1;
                        }
                        copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(signZ, expZ, sigZ, fp + 36), sw_float16_t.SIZEOF);
                        leave(fp + 48);
                        return ret_;
                    }
                    uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, uiB);
                    break L4;
                }
                if (magBits == 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xFE00;
                } else {
                    uiZ = (signZ << 15) + (0x1F << 10) + 0;
                }
                break L4;
            }
            uiZ = (signZ << 15) + (0 << 10) + 0;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
