// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_subMagsF16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_subMagsF16.c
 */
@SuppressWarnings("unused")
public final class S_subMagsF16 {

    private S_subMagsF16() {}

    public static int softfloat_subMagsF16(int uiA, int uiB, int ret_) {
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
        int sigZ = 0;
        int sigX = 0;
        int sigY = 0;
        int sig32Z = 0;
        int roundingMode = 0;
        final int uZ = fp + 0;
        L4: {
            L3: {
                L2: {
                    L1: {
                        expA = uiA >>> 10 & 0x1F;
                        sigA = uiA & 0x03FF;
                        expB = uiB >>> 10 & 0x1F;
                        sigB = uiB & 0x03FF;
                        expDiff = expA - expB;
                        if (expDiff == 0) {
                            if (expA == 0x1F) {
                                if ((sigA | sigB) != 0) {
                                    break L1;
                                }
                                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                                uiZ = 0xFE00;
                                break L4;
                            }
                            sigDiff = sigA - sigB;
                            if (sigDiff == 0) {
                                uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 15) + (0 << 10) + 0;
                                break L4;
                            }
                            if (expA != 0) {
                                expA--;
                            }
                            signZ = (uiA & 0xffff) >> 15;
                            if (sigDiff < 0) {
                                signZ = signZ == 0 ? 1 : 0;
                                sigDiff = -sigDiff;
                            }
                            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros16(sigDiff & 0xffff) - 5;
                            expZ = expA - shiftDist;
                            if (expZ < 0) {
                                shiftDist = expA;
                                expZ = 0;
                            }
                            sigZ = sigDiff << shiftDist;
                            break L3;
                        } else {
                            signZ = (uiA & 0xffff) >> 15;
                            if (expDiff < 0) {
                                signZ = signZ == 0 ? 1 : 0;
                                if (expB == 0x1F) {
                                    if (sigB != 0) {
                                        break L1;
                                    }
                                    uiZ = (signZ << 15) + (0x1F << 10) + 0;
                                    break L4;
                                }
                                if (expDiff <= -13) {
                                    uiZ = (signZ << 15) + ((expB & 0xffff) << 10) + sigB;
                                    if ((expA | sigA) != 0) {
                                        break L2;
                                    }
                                    break L4;
                                }
                                expZ = expA + 19;
                                sigX = sigB | 0x0400;
                                sigY = sigA + (expA != 0 ? 0x0400 : sigA);
                                expDiff = -expDiff;
                            } else {
                                uiZ = uiA;
                                if (expA == 0x1F) {
                                    if (sigA != 0) {
                                        break L1;
                                    }
                                    break L4;
                                }
                                if (13 <= expDiff) {
                                    if ((expB | sigB) != 0) {
                                        break L2;
                                    }
                                    break L4;
                                }
                                expZ = expB + 19;
                                sigX = sigA | 0x0400;
                                sigY = sigB + (expB != 0 ? 0x0400 : sigB);
                            }
                            sig32Z = (sigX << expDiff) - sigY;
                            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(sig32Z) - 1;
                            sig32Z <<= shiftDist;
                            expZ -= shiftDist;
                            sigZ = sig32Z >>> 16;
                            if ((sig32Z & 0xFFFF) != 0) {
                                sigZ |= 1;
                            } else {
                                if ((sigZ & 0xF) == 0 && Integer.compareUnsigned(expZ, 0x1E) < 0) {
                                    sigZ >>>= 4;
                                    break L3;
                                }
                            }
                            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(signZ, expZ, sigZ, fp + 4), sw_float16_t.SIZEOF);
                            leave(fp + 16);
                            return ret_;
                        }
                    }
                    uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, uiB);
                    break L4;
                }
                roundingMode = Softfloat_state.softfloat_roundingMode;
                if (roundingMode != Softfloat_h.softfloat_round_near_even) {
                    if (roundingMode == Softfloat_h.softfloat_round_minMag || roundingMode == ((uiZ & 0xffff) >> 15 != 0 ? Softfloat_h.softfloat_round_max : Softfloat_h.softfloat_round_min)) {
                        uiZ--;
                    }
                }
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                break L4;
            }
            uiZ = (signZ << 15) + ((expZ & 0xffff) << 10) + sigZ;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
