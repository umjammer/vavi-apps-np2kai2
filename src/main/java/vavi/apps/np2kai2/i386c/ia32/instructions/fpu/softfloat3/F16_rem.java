// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_rem.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_rem.c
 */
@SuppressWarnings("unused")
public final class F16_rem {

    private F16_rem() {}

    public static int f16_rem(int a, int b, int ret_) {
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
        int q32 = 0;
        int altRem = 0;
        int meanRem = 0;
        int signRem = 0;
        int uiZ = 0;
        final int uZ = fp + 16;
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
                    expB = uiB >>> 10 & 0x1F;
                    sigB = uiB & 0x03FF;
                    if (expA == 0x1F) {
                        if (sigA != 0 || expB == 0x1F && sigB != 0) {
                            break L1;
                        }
                        break L2;
                    }
                    if (expB == 0x1F) {
                        if (sigB != 0) {
                            break L1;
                        }
                        copy(ret_, a, sw_float16_t.SIZEOF);
                        leave(fp + 48);
                        return ret_;
                    }
                    if (expB == 0) {
                        if (sigB == 0) {
                            break L2;
                        }
                        copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigB, fp + 20), exp8_sig16.SIZEOF);
                        expB = ld32(normExpSig + exp8_sig16.exp);
                        sigB = ld32(normExpSig + exp8_sig16.sig);
                    }
                    if (expA == 0) {
                        if (sigA == 0) {
                            copy(ret_, a, sw_float16_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigA, fp + 28), exp8_sig16.SIZEOF);
                        expA = ld32(normExpSig + exp8_sig16.exp);
                        sigA = ld32(normExpSig + exp8_sig16.sig);
                    }
                    rem = (sigA | 0x0400) & 0xffff;
                    sigB |= 0x0400;
                    expDiff = expA - expB;
                    if (expDiff < 1) {
                        if (expDiff < -1) {
                            copy(ret_, a, sw_float16_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        sigB <<= 3;
                        if (expDiff != 0) {
                            rem = rem << 2 & 0xffff;
                            q = 0;
                        } else {
                            rem = rem << 3 & 0xffff;
                            q = Integer.compareUnsigned(sigB, rem) <= 0 ? 1 : 0;
                            if (q != 0) {
                                rem = rem - sigB & 0xffff;
                            }
                        }
                    } else {
                        recip32 = S_approxRecip32_1.softfloat_approxRecip32_1(sigB << 21);
                        // | Changing the shift of `rem' here requires also changing the initial
                        // | subtraction from `expDiff'.
                        rem = rem << 4 & 0xffff;
                        expDiff -= 31;
                        // | The scale of `sigB' affects how many bits are obtained during each
                        // | cycle of the loop.  Currently this is 29 bits per loop iteration,
                        // | which is believed to be the maximum possible.
                        sigB <<= 3;
                        for (; ; ) {
                            q32 = (int) ((long) rem * (recip32 & 0xffffffffL) >> 16);
                            if (expDiff < 0) {
                                break;
                            }
                            rem = -(q32 * sigB) & 0xffff;
                            expDiff -= 29;
                        }
                        // | (`expDiff' cannot be less than -30 here.)
                        q32 >>>= ~expDiff & 31;
                        q = q32;
                        rem = (rem << expDiff + 30) - q * sigB & 0xffff;
                    }
                    do {
                        altRem = rem;
                        q++;
                        rem = rem - sigB & 0xffff;
                    } while ((rem & 0x8000) == 0);
                    meanRem = rem + altRem & 0xffff;
                    if ((meanRem & 0x8000) != 0 || meanRem == 0 && (q & 1) != 0) {
                        rem = altRem;
                    }
                    signRem = signA;
                    if (0x8000 <= rem) {
                        signRem = signRem == 0 ? 1 : 0;
                        rem = -rem & 0xffff;
                    }
                    copy(ret_, S_normRoundPackToF16.softfloat_normRoundPackToF16(signRem, expB, rem, fp + 36), sw_float16_t.SIZEOF);
                    leave(fp + 48);
                    return ret_;
                }
                uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, uiB);
                break L3;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xFE00;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
