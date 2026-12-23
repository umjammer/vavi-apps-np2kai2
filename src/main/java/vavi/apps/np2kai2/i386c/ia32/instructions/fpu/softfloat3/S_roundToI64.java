// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundToI64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_S_roundToI64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundToI64.c
 */
@SuppressWarnings("unused")
public final class S_roundToI64 {

    private S_roundToI64() {}

    public static long softfloat_roundToI64(int sign, long sig, long sigExtra, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uZ = fp + 0;
        long z = 0;
        int increment = 0;
        L1: {
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag || roundingMode == Softfloat_h.softfloat_round_near_even) {
                increment = Long.compareUnsigned(0x8000000000000000L, sigExtra) <= 0 ? 1 : 0;
            } else {
                increment = sigExtra != 0 && (sign != 0 ? roundingMode == Softfloat_h.softfloat_round_min : roundingMode == Softfloat_h.softfloat_round_max) ? 1 : 0;
            }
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
            st64(uZ + Anon_S_roundToI64.ui, sign != 0 ? -sig : sig);
            z = ld64(uZ + Anon_S_roundToI64.i);
            if (z != 0 && ((z < 0L ? 1 : 0) ^ sign) != 0) {
                break L1;
            }
            if (sigExtra != 0) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
            leave(fp + 16);
            return z;
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return leave(fp + 16, sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
    }
}
