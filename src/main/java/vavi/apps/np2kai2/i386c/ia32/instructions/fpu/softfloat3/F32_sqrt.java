// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_sqrt.c
 */
@SuppressWarnings("unused")
public final class F32_sqrt {

    private F32_sqrt() {}

    public static int f32_sqrt(int a, int ret_) {
        final int fp = enter(32);
        final int uA = fp + 0;
        int uiA = 0;
        int signA = 0;
        int expA = 0;
        int sigA = 0;
        int uiZ = 0;
        final int normExpSig = fp + 4;
        int expZ = 0;
        int sigZ = 0;
        int shiftedSigZ = 0;
        int negRem = 0;
        final int uZ = fp + 12;
        L2: {
            L1: {
                copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
                uiA = ld32(uA + ui32_f32.ui);
                signA = uiA >>> 31;
                expA = uiA >>> 23 & 0xFF;
                sigA = uiA & 0x007FFFFF;
                if (expA == 0xFF) {
                    if (sigA != 0) {
                        uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, 0);
                        break L2;
                    }
                    if (signA == 0) {
                        copy(ret_, a, sw_float32_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    break L1;
                }
                if (signA != 0) {
                    if ((expA | sigA) == 0) {
                        copy(ret_, a, sw_float32_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    break L1;
                }
                if (expA == 0) {
                    if (sigA == 0) {
                        copy(ret_, a, sw_float32_t.SIZEOF);
                        leave(fp + 32);
                        return ret_;
                    }
                    copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigA, fp + 16), exp16_sig32.SIZEOF);
                    expA = ld32(normExpSig + exp16_sig32.exp);
                    sigA = ld32(normExpSig + exp16_sig32.sig);
                }
                expZ = (expA - 0x7F >> 1) + 0x7E;
                expA &= 1;
                sigA = (sigA | 0x00800000) << 8;
                sigZ = (int) ((sigA & 0xffffffffL) * (S_approxRecipSqrt32_1.softfloat_approxRecipSqrt32_1(expA, sigA) & 0xffffffffL) >>> 32);
                if (expA != 0) {
                    sigZ >>>= 1;
                }
                sigZ += 2;
                if ((sigZ & 0x3F) < 2) {
                    shiftedSigZ = sigZ >>> 2;
                    negRem = shiftedSigZ * shiftedSigZ;
                    sigZ &= ~3;
                    if ((negRem & 0x80000000) != 0) {
                        sigZ |= 1;
                    } else {
                        if (negRem != 0) {
                            sigZ--;
                        }
                    }
                }
                copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(0, expZ, sigZ, fp + 24), sw_float32_t.SIZEOF);
                leave(fp + 32);
                return ret_;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xFFC00000;
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
