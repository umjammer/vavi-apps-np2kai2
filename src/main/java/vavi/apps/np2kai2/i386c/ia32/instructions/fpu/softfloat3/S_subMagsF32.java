// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_subMagsF32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_subMagsF32.c
 */
@SuppressWarnings("unused")
public final class S_subMagsF32 {

    private S_subMagsF32() {}

    public static int softfloat_subMagsF32(int uiA, int uiB, int ret_) {
        final int fp = enter(16);
        int expA = 0;
        int sigA = 0;
        int expB = 0;
        int sigB = 0;
        int expDiff = 0;
        int uiZ = 0;
        int sigDiff = 0;
        int signZ = 0;
        int shiftDist = 0;
        int expZ = 0;
        int sigX = 0;
        int sigY = 0;
        final int uZ = fp + 0;
        L2: {
            L1: {
                expA = uiA >>> 23 & 0xFF;
                sigA = uiA & 0x007FFFFF;
                expB = uiB >>> 23 & 0xFF;
                sigB = uiB & 0x007FFFFF;
                expDiff = expA - expB;
                if (expDiff == 0) {
                    if (expA == 0xFF) {
                        if ((sigA | sigB) != 0) {
                            break L1;
                        }
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        uiZ = 0xFFC00000;
                        break L2;
                    }
                    sigDiff = sigA - sigB;
                    if (sigDiff == 0) {
                        uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 31) + (0 << 23) + 0;
                        break L2;
                    }
                    if (expA != 0) {
                        expA--;
                    }
                    signZ = uiA >>> 31;
                    if (sigDiff < 0) {
                        signZ = signZ == 0 ? 1 : 0;
                        sigDiff = -sigDiff;
                    }
                    shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(sigDiff) - 8;
                    expZ = expA - shiftDist;
                    if (expZ < 0) {
                        shiftDist = expA;
                        expZ = 0;
                    }
                    uiZ = (signZ << 31) + (expZ << 23) + (sigDiff << shiftDist);
                    break L2;
                } else {
                    signZ = uiA >>> 31;
                    sigA <<= 7;
                    sigB <<= 7;
                    if (expDiff < 0) {
                        signZ = signZ == 0 ? 1 : 0;
                        if (expB == 0xFF) {
                            if (sigB != 0) {
                                break L1;
                            }
                            uiZ = (signZ << 31) + (0xFF << 23) + 0;
                            break L2;
                        }
                        expZ = expB - 1;
                        sigX = sigB | 0x40000000;
                        sigY = sigA + (expA != 0 ? 0x40000000 : sigA);
                        expDiff = -expDiff;
                    } else {
                        if (expA == 0xFF) {
                            if (sigA != 0) {
                                break L1;
                            }
                            uiZ = uiA;
                            break L2;
                        }
                        expZ = expA - 1;
                        sigX = sigA | 0x40000000;
                        sigY = sigB + (expB != 0 ? 0x40000000 : sigB);
                    }
                    copy(ret_, S_normRoundPackToF32.softfloat_normRoundPackToF32(signZ, expZ, sigX - Primitives_h.softfloat_shiftRightJam32(sigY, expDiff), fp + 4), sw_float32_t.SIZEOF);
                    leave(fp + 16);
                    return ret_;
                }
            }
            uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, uiB);
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
