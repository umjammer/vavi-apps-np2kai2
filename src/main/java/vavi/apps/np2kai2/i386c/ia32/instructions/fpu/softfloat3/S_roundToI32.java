// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundToI32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_S_roundToI32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundToI32.c
 */
@SuppressWarnings("unused")
public final class S_roundToI32 {

    private S_roundToI32() {}

    public static int softfloat_roundToI32(int sign, long sig, int roundingMode, int exact) {
        final int fp = enter(16);
        int roundIncrement = 0;
        int roundBits = 0;
        int sig32 = 0;
        final int uZ = fp + 0;
        int z = 0;
        L1: {
            roundIncrement = 0x800;
            if (roundingMode != Softfloat_h.softfloat_round_near_maxMag && roundingMode != Softfloat_h.softfloat_round_near_even) {
                roundIncrement = 0;
                if (sign != 0 ? roundingMode == Softfloat_h.softfloat_round_min : roundingMode == Softfloat_h.softfloat_round_max) {
                    roundIncrement = 0xFFF;
                }
            }
            roundBits = (int) (sig & (long) 0xFFF);
            sig += roundIncrement & 0xffffffffL;
            if ((sig & 0xfffff00000000000L) != 0) {
                break L1;
            }
            sig32 = (int) (sig >>> 12);
            if (roundBits == 0x800 && roundingMode == Softfloat_h.softfloat_round_near_even) {
                sig32 &= ~1;
            }
            st32(uZ + Anon_S_roundToI32.ui, sign != 0 ? -sig32 : sig32);
            z = ld32(uZ + Anon_S_roundToI32.i);
            if (z != 0 && ((z < 0 ? 1 : 0) ^ sign) != 0) {
                break L1;
            }
            if (roundBits != 0) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
            leave(fp + 16);
            return z;
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return leave(fp + 16, sign != 0 ? -0x7FFFFFFF - 1 : -0x7FFFFFFF - 1);
    }
}
