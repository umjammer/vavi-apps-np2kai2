// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_subMagsF64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_subMagsF64.c
 */
@SuppressWarnings("unused")
public final class S_subMagsF64 {

    private S_subMagsF64() {}

    public static int softfloat_subMagsF64(long uiA, long uiB, int signZ, int ret_) {
        final int fp = enter(16);
        int expA = 0;
        long sigA = 0;
        int expB = 0;
        long sigB = 0;
        int expDiff = 0;
        long uiZ = 0;
        long sigDiff = 0;
        int shiftDist = 0;
        int expZ = 0;
        long sigZ = 0;
        final int uZ = fp + 0;
        L2: {
            L1: {
                expA = (int) (uiA >>> 52) & 0x7FF;
                sigA = uiA & 0xfffffffffffffL;
                expB = (int) (uiB >>> 52) & 0x7FF;
                sigB = uiB & 0xfffffffffffffL;
                expDiff = expA - expB;
                if (expDiff == 0) {
                    if (expA == 0x7FF) {
                        if ((sigA | sigB) != 0) {
                            break L1;
                        }
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        uiZ = 0xfff8000000000000L;
                        break L2;
                    }
                    sigDiff = sigA - sigB;
                    if (sigDiff == 0) {
                        uiZ = ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 52) + 0L;
                        break L2;
                    }
                    if (expA != 0) {
                        expA--;
                    }
                    if (sigDiff < 0L) {
                        signZ = signZ == 0 ? 1 : 0;
                        sigDiff = -sigDiff;
                    }
                    shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sigDiff) - 11;
                    expZ = expA - shiftDist;
                    if (expZ < 0) {
                        shiftDist = expA;
                        expZ = 0;
                    }
                    uiZ = ((long) signZ << 63) + ((long) expZ << 52) + (sigDiff << shiftDist);
                    break L2;
                } else {
                    sigA <<= 10;
                    sigB <<= 10;
                    if (expDiff < 0) {
                        signZ = signZ == 0 ? 1 : 0;
                        if (expB == 0x7FF) {
                            if (sigB != 0) {
                                break L1;
                            }
                            uiZ = ((long) signZ << 63) + ((long) 0x7FF << 52) + 0L;
                            break L2;
                        }
                        sigA += expA != 0 ? 0x4000000000000000L : sigA;
                        sigA = Primitives_h.softfloat_shiftRightJam64(sigA, -expDiff);
                        sigB |= 0x4000000000000000L;
                        expZ = expB;
                        sigZ = sigB - sigA;
                    } else {
                        if (expA == 0x7FF) {
                            if (sigA != 0) {
                                break L1;
                            }
                            uiZ = uiA;
                            break L2;
                        }
                        sigB += expB != 0 ? 0x4000000000000000L : sigB;
                        sigB = Primitives_h.softfloat_shiftRightJam64(sigB, expDiff);
                        sigA |= 0x4000000000000000L;
                        expZ = expA;
                        sigZ = sigA - sigB;
                    }
                    copy(ret_, S_normRoundPackToF64.softfloat_normRoundPackToF64(signZ, expZ - 1, sigZ, fp + 8), sw_float64_t.SIZEOF);
                    leave(fp + 16);
                    return ret_;
                }
            }
            uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, uiB);
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
