// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_mul.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_mul.c
 */
@SuppressWarnings("unused")
public final class F64_mul {

    private F64_mul() {}

    public static int f64_mul(int a, int b, int ret_) {
        final int fp = enter(112);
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
        long magBits = 0;
        final int normExpSig = fp + 16;
        int expZ = 0;
        final int sig128Z = fp + 32;
        long sigZ = 0;
        long uiZ = 0;
        final int uZ = fp + 48;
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
                            if (sigA != 0 || expB == 0x7FF && sigB != 0) {
                                break L1;
                            }
                            magBits = (long) expB | sigB;
                            break L2;
                        }
                        if (expB == 0x7FF) {
                            if (sigB != 0) {
                                break L1;
                            }
                            magBits = (long) expA | sigA;
                            break L2;
                        }
                        if (expA == 0) {
                            if (sigA == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigA, fp + 56), exp16_sig64.SIZEOF);
                            expA = ld32(normExpSig + exp16_sig64.exp);
                            sigA = ld64(normExpSig + exp16_sig64.sig);
                        }
                        if (expB == 0) {
                            if (sigB == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigB, fp + 72), exp16_sig64.SIZEOF);
                            expB = ld32(normExpSig + exp16_sig64.exp);
                            sigB = ld64(normExpSig + exp16_sig64.sig);
                        }
                        expZ = expA + expB - 0x3FF;
                        sigA = (sigA | 0x10000000000000L) << 10;
                        sigB = (sigB | 0x10000000000000L) << 11;
                        copy(sig128Z, S_mul64To128.softfloat_mul64To128(sigA, sigB, fp + 88), uint128.SIZEOF);
                        sigZ = ld64(sig128Z + uint128.v64) | (long) (ld64(sig128Z + uint128.v0) != 0L ? 1 : 0);
                        if (Long.compareUnsigned(sigZ, 0x4000000000000000L) < 0) {
                            expZ--;
                            sigZ <<= 1;
                        }
                        copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(signZ, expZ, sigZ, fp + 104), sw_float64_t.SIZEOF);
                        leave(fp + 112);
                        return ret_;
                    }
                    uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, uiB);
                    break L4;
                }
                if (magBits == 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xfff8000000000000L;
                } else {
                    uiZ = ((long) signZ << 63) + ((long) 0x7FF << 52) + 0L;
                }
                break L4;
            }
            uiZ = ((long) signZ << 63) + (0L << 52) + 0L;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 112);
        return ret_;
    }
}
