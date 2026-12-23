// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundToUI32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundToUI32.c
 */
@SuppressWarnings("unused")
public final class S_roundToUI32 {

    private S_roundToUI32() {}

    public static int softfloat_roundToUI32(int sign, long sig, int roundingMode, int exact) {
        int roundIncrement = 0;
        int roundBits = 0;
        int z = 0;
        L1: {
            roundIncrement = 0x800;
            if (roundingMode != Softfloat_h.softfloat_round_near_maxMag && roundingMode != Softfloat_h.softfloat_round_near_even) {
                roundIncrement = 0;
                if (sign != 0) {
                    if (sig == 0) {
                        return 0;
                    }
                    if (roundingMode == Softfloat_h.softfloat_round_min) {
                        break L1;
                    }
                } else {
                    if (roundingMode == Softfloat_h.softfloat_round_max) {
                        roundIncrement = 0xFFF;
                    }
                }
            }
            roundBits = (int) (sig & (long) 0xFFF);
            sig += roundIncrement & 0xffffffffL;
            if ((sig & 0xfffff00000000000L) != 0) {
                break L1;
            }
            z = (int) (sig >>> 12);
            if (roundBits == 0x800 && roundingMode == Softfloat_h.softfloat_round_near_even) {
                z &= ~1;
            }
            if (sign != 0 && z != 0) {
                break L1;
            }
            if (roundBits != 0) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
            return z;
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return sign != 0 ? 0xFFFFFFFF : 0xFFFFFFFF;
    }
}
