// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_sqrt.c
 */
@SuppressWarnings("unused")
public final class F64_sqrt {

    private F64_sqrt() {}

    public static int f64_sqrt(int a, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        long uiA = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        long uiZ = 0;
        final int normExpSig = fp + 8;
        int expZ = 0;
        int sig32A = 0;
        int recipSqrt32 = 0;
        int sig32Z = 0;
        long rem = 0;
        int q = 0;
        long sigZ = 0;
        long shiftedSigZ = 0;
        final int uZ = fp + 24;
        L2: {
            L1: {
                copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
                uiA = ld64(uA + ui64_f64.ui);
                signA = uiA >>> 63 != 0 ? 1 : 0;
                expA = (int) (uiA >>> 52) & 0x7FF;
                sigA = uiA & 0xfffffffffffffL;
                if (expA == 0x7FF) {
                    if (sigA != 0) {
                        uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, 0L);
                        break L2;
                    }
                    if (signA == 0) {
                        copy(ret_, a, sw_float64_t.SIZEOF);
                        leave(fp + 64);
                        return ret_;
                    }
                    break L1;
                }
                if (signA != 0) {
                    if (((long) expA | sigA) == 0) {
                        copy(ret_, a, sw_float64_t.SIZEOF);
                        leave(fp + 64);
                        return ret_;
                    }
                    break L1;
                }
                if (expA == 0) {
                    if (sigA == 0) {
                        copy(ret_, a, sw_float64_t.SIZEOF);
                        leave(fp + 64);
                        return ret_;
                    }
                    copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigA, fp + 32), exp16_sig64.SIZEOF);
                    expA = ld32(normExpSig + exp16_sig64.exp);
                    sigA = ld64(normExpSig + exp16_sig64.sig);
                }
                // | (`sig32Z' is guaranteed to be a lower bound on the square root of
                // | `sig32A', which makes `sig32Z' also a lower bound on the square root of
                // | `sigA'.)
                expZ = (expA - 0x3FF >> 1) + 0x3FE;
                expA &= 1;
                sigA |= 0x10000000000000L;
                sig32A = (int) (sigA >>> 21);
                recipSqrt32 = S_approxRecipSqrt32_1.softfloat_approxRecipSqrt32_1(expA, sig32A);
                sig32Z = (int) ((sig32A & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32);
                if (expA != 0) {
                    sigA <<= 8;
                    sig32Z >>>= 1;
                } else {
                    sigA <<= 9;
                }
                rem = sigA - (sig32Z & 0xffffffffL) * (sig32Z & 0xffffffffL);
                q = (int) (((int) (rem >>> 2) & 0xffffffffL) * (recipSqrt32 & 0xffffffffL) >>> 32);
                sigZ = ((sig32Z & 0xffffffffL) << 32 | (long) (1 << 5)) + ((q & 0xffffffffL) << 3);
                if ((sigZ & (long) 0x1FF) < (long) 0x22) {
                    sigZ &= ~((long) 0x3F);
                    shiftedSigZ = sigZ >>> 6;
                    rem = (sigA << 52) - shiftedSigZ * shiftedSigZ;
                    if ((rem & 0x8000000000000000L) != 0) {
                        sigZ--;
                    } else {
                        if (rem != 0) {
                            sigZ |= 1L;
                        }
                    }
                }
                copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(0, expZ, sigZ, fp + 48), sw_float64_t.SIZEOF);
                leave(fp + 64);
                return ret_;
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            uiZ = 0xfff8000000000000L;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
