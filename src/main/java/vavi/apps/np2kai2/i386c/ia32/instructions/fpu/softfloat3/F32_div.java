// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_div.c
 */
@SuppressWarnings("unused")
public final class F32_div {

    private F32_div() {}

    public static int f32_div(int a, int b, int ret_) {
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
        int sigZ = 0;
        long rem = 0;
        int uiZ = 0;
        final int uZ = fp + 16;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
                            uiA = ld32(uA + ui32_f32.ui);
                            signA = uiA >>> 31;
                            expA = uiA >>> 23 & 0xFF;
                            sigA = uiA & 0x007FFFFF;
                            copy(uB + ui32_f32.f, b, sw_float32_t.SIZEOF);
                            uiB = ld32(uB + ui32_f32.ui);
                            signB = uiB >>> 31;
                            expB = uiB >>> 23 & 0xFF;
                            sigB = uiB & 0x007FFFFF;
                            signZ = signA ^ signB;
                            if (expA == 0xFF) {
                                if (sigA != 0) {
                                    break L1;
                                }
                                if (expB == 0xFF) {
                                    if (sigB != 0) {
                                        break L1;
                                    }
                                    break L2;
                                }
                                break L3;
                            }
                            if (expB == 0xFF) {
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
                                copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigB, fp + 20), exp16_sig32.SIZEOF);
                                expB = ld32(normExpSig + exp16_sig32.exp);
                                sigB = ld32(normExpSig + exp16_sig32.sig);
                            }
                            if (expA == 0) {
                                if (sigA == 0) {
                                    break L4;
                                }
                                copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigA, fp + 28), exp16_sig32.SIZEOF);
                                expA = ld32(normExpSig + exp16_sig32.exp);
                                sigA = ld32(normExpSig + exp16_sig32.sig);
                            }
                            expZ = expA - expB + 0x7E;
                            sigA |= 0x00800000;
                            sigB |= 0x00800000;
                            if (Integer.compareUnsigned(sigA, sigB) < 0) {
                                expZ--;
                                sigA <<= 8;
                            } else {
                                sigA <<= 7;
                            }
                            sigB <<= 8;
                            sigZ = (int) ((sigA & 0xffffffffL) * (S_approxRecip32_1.softfloat_approxRecip32_1(sigB) & 0xffffffffL) >>> 32);
                            sigZ += 2;
                            if ((sigZ & 0x3F) < 2) {
                                sigZ &= ~3;
                                rem = ((sigA & 0xffffffffL) << 31) - (sigZ & 0xffffffffL) * (sigB & 0xffffffffL);
                                if ((rem & 0x8000000000000000L) != 0) {
                                    sigZ -= 4;
                                } else {
                                    if (rem != 0) {
                                        sigZ |= 1;
                                    }
                                }
                            }
                            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(signZ, expZ, sigZ, fp + 36), sw_float32_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, uiB);
                        break L5;
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xFFC00000;
                    break L5;
                }
                uiZ = (signZ << 31) + (0xFF << 23) + 0;
                break L5;
            }
            uiZ = (signZ << 31) + (0 << 23) + 0;
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
