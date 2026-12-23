// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundToUI64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundToUI64.c
 */
@SuppressWarnings("unused")
public final class S_roundToUI64 {

    private S_roundToUI64() {}

    public static long softfloat_roundToUI64(int sign, long sig, long sigExtra, int roundingMode, int exact) {
        int increment = 0;
        L1: {
            increment = 0;
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag || roundingMode == Softfloat_h.softfloat_round_near_even) {
                increment = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
            } else {
                if (sign != 0) {
                    if ((sig | sigExtra) == 0) {
                        return 0L;
                    }
                    if (roundingMode == Softfloat_h.softfloat_round_min) {
                        break L1;
                    }
                } else {
                    increment = roundingMode == Softfloat_h.softfloat_round_max && sigExtra != 0 ? 1 : 0;
                }
            }
            {
                {
                    if (increment != 0) {
                        sig++;
                        if (sig == 0) {
                            break L1;
                        }
                        if (sigExtra == 0x8000000000000000L && roundingMode == Softfloat_h.softfloat_round_near_even) {
                            sig &= ~1L;
                        }
                    }
                }
            }
            if (sign != 0 && sig != 0) {
                break L1;
            }
            if (sigExtra != 0) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
            return sig;
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return sign != 0 ? -1L : -1L;
    }
}
