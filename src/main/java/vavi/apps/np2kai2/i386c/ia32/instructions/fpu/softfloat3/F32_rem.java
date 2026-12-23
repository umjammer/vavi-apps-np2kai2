// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_rem.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_rem.c
 */
@SuppressWarnings("unused")
public final class F32_rem {

    private F32_rem() {}

    public static int f32_rem(int a, int b, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA = 0;
        int signA = 0;
        int expA = 0;
        int sigA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        int expB = 0;
        int sigB = 0;
        final int normExpSig = fp + 8;
        int rem = 0;
        int expDiff = 0;
        int q = 0;
        int recip32 = 0;
        int altRem = 0;
        int meanRem = 0;
        int signRem = 0;
        int uiZ = 0;
        final int uZ = fp + 16;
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
                    expB = uiB >>> 23 & 0xFF;
                    sigB = uiB & 0x007FFFFF;
                    if (expA == 0xFF) {
                        if (sigA != 0 || expB == 0xFF && sigB != 0) {
                            break L1;
                        }
                        break L2;
                    }
                    if (expB == 0xFF) {
                        if (sigB != 0) {
                            break L1;
                        }
                        copy(ret_, a, sw_float32_t.SIZEOF);
                        leave(fp + 48);
                        return ret_;
                    }
                    if (expB == 0) {
                        if (sigB == 0) {
                            break L2;
                        }
                        copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigB, fp + 20), exp16_sig32.SIZEOF);
                        expB = ld32(normExpSig + exp16_sig32.exp);
                        sigB = ld32(normExpSig + exp16_sig32.sig);
                    }
                    if (expA == 0) {
                        if (sigA == 0) {
                            copy(ret_, a, sw_float32_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigA, fp + 28), exp16_sig32.SIZEOF);
                        expA = ld32(normExpSig + exp16_sig32.exp);
                        sigA = ld32(normExpSig + exp16_sig32.sig);
                    }
                    rem = sigA | 0x00800000;
                    sigB |= 0x00800000;
                    expDiff = expA - expB;
                    if (expDiff < 1) {
                        if (expDiff < -1) {
                            copy(ret_, a, sw_float32_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        sigB <<= 6;
                        if (expDiff != 0) {
                            rem <<= 5;
                            q = 0;
                        } else {
                            rem <<= 6;
                            q = Integer.compareUnsigned(sigB, rem) <= 0 ? 1 : 0;
                            if (q != 0) {
                                rem -= sigB;
                            }
                        }
                    } else {
                        recip32 = S_approxRecip32_1.softfloat_approxRecip32_1(sigB << 8);
                        // | Changing the shift of `rem' here requires also changing the initial
                        // | subtraction from `expDiff'.
                        rem <<= 7;
                        expDiff -= 31;
                        // | The scale of `sigB' affects how many bits are obtained during each
                        // | cycle of the loop.  Currently this is 29 bits per loop iteration,
                        // | which is believed to be the maximum possible.
                        sigB <<= 6;
                        for (; ; ) {
                            q = (int) ((rem & 0xffffffffL) * (recip32 & 0xffffffffL) >>> 32);
                            if (expDiff < 0) {
                                break;
                            }
                            rem = -(q * sigB);
                            expDiff -= 29;
                        }
                        // | (`expDiff' cannot be less than -30 here.)
                        q >>>= ~expDiff & 31;
                        rem = (rem << expDiff + 30) - q * sigB;
                    }
                    do {
                        altRem = rem;
                        q++;
                        rem -= sigB;
                    } while ((rem & 0x80000000) == 0);
                    meanRem = rem + altRem;
                    if ((meanRem & 0x80000000) != 0 || meanRem == 0 && (q & 1) != 0) {
                        rem = altRem;
                    }
                    signRem = signA;
                    if (Integer.compareUnsigned(0x80000000, rem) <= 0) {
                        signRem = signRem == 0 ? 1 : 0;
                        rem = -rem;
                    }
                    copy(ret_, S_normRoundPackToF32.softfloat_normRoundPackToF32(signRem, expB, rem, fp + 36), sw_float32_t.SIZEOF);
                    leave(fp + 48);
                    return ret_;
                }
                uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, uiB);
                break L3;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xFFC00000;
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
