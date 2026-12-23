// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_ui64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_ui64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F64_to_ui64_r_minMag {

    private F64_to_ui64_r_minMag() {}

    public static long f64_to_ui64_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        int sign = 0;
        long z = 0;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            exp = (int) (uiA >>> 52) & 0x7FF;
            sig = uiA & 0xfffffffffffffL;
            shiftDist = 0x433 - exp;
            if (53 <= shiftDist) {
                if (exact != 0 && ((long) exp | sig) != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                leave(fp + 16);
                return 0L;
            }
            sign = uiA >>> 63 != 0 ? 1 : 0;
            if (sign != 0) {
                break L1;
            }
            if (shiftDist <= 0) {
                if (shiftDist < -11) {
                    break L1;
                }
                z = (sig | 0x10000000000000L) << -shiftDist;
            } else {
                sig |= 0x10000000000000L;
                z = sig >>> shiftDist;
                if (exact != 0 && sig << (-shiftDist & 63) != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
            leave(fp + 16);
            return z;
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return leave(fp + 16, exp == 0x7FF && sig != 0 ? -1L : sign != 0 ? -1L : -1L);
    }
}
