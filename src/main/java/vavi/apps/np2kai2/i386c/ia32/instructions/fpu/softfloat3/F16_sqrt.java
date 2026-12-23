// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_sqrt.c
 */
@SuppressWarnings("unused")
public final class F16_sqrt {

    private F16_sqrt() {}

    public static int f16_sqrt(int a, int ret_) {
        final int fp = enter(32);
        final int uA = fp + 0;
        int uiA = 0;
        int signA = 0;
        int expA = 0;
        int sigA = 0;
        int uiZ = 0;
        final int normExpSig = fp + 4;
        int expZ = 0;
        int index = 0;
        int r0 = 0;
        int ESqrR0 = 0;
        int sigma0 = 0;
        int recipSqrt16 = 0;
        int sigZ = 0;
        int shiftedSigZ = 0;
        int negRem = 0;
        final int uZ = fp + 12;
        L2: {
            L1: {
                copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
                uiA = ldu16(uA + ui16_f16.ui);
                signA = (uiA & 0xffff) >> 15;
                expA = uiA >>> 10 & 0x1F;
                sigA = uiA & 0x03FF;
                if (expA == 0x1F) {
                    if (sigA != 0) {
                        uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, 0);
                        break L2;
                    }
                    if (signA == 0) {
                        copy(ret_, a, sw_float16_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    break L1;
                }
                if (signA != 0) {
                    if ((expA | sigA) == 0) {
                        copy(ret_, a, sw_float16_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    break L1;
                }
                if (expA == 0) {
                    if (sigA == 0) {
                        copy(ret_, a, sw_float16_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigA, fp + 16), exp8_sig16.SIZEOF);
                    expA = ld32(normExpSig + exp8_sig16.exp);
                    sigA = ld32(normExpSig + exp8_sig16.sig);
                }
                expZ = (expA - 0xF >> 1) + 0xE;
                expA &= 1;
                sigA |= 0x0400;
                index = (sigA >>> 6 & 0xE) + expA;
                r0 = ldu16(S_approxRecipSqrt_1Ks.softfloat_approxRecipSqrt_1k0s + index * 2) - (ldu16(S_approxRecipSqrt_1Ks.softfloat_approxRecipSqrt_1k1s + index * 2) * (sigA & 0x7F) >> 11);
                ESqrR0 = r0 * r0 >>> 1;
                if (expA != 0) {
                    ESqrR0 >>>= 1;
                }
                sigma0 = ~(ESqrR0 * sigA >>> 16) & 0xffff;
                recipSqrt16 = r0 + (r0 * sigma0 >>> 25);
                if ((recipSqrt16 & 0x8000) == 0) {
                    recipSqrt16 = 0x8000;
                }
                sigZ = (sigA << 5) * recipSqrt16 >>> 16;
                if (expA != 0) {
                    sigZ >>>= 1;
                }
                sigZ++;
                if ((sigZ & 7) == 0) {
                    shiftedSigZ = sigZ >>> 1;
                    negRem = shiftedSigZ * shiftedSigZ & 0xffff;
                    sigZ &= ~1;
                    if ((negRem & 0x8000) != 0) {
                        sigZ |= 1;
                    } else {
                        if (negRem != 0) {
                            sigZ--;
                        }
                    }
                }
                copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(0, expZ, sigZ, fp + 24), sw_float16_t.SIZEOF);
                leave(fp + 32);
                return ret_;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xFE00;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
