// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_i64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_i64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F64_to_i64_r_minMag {

    private F64_to_i64_r_minMag() {}

    public static long f64_to_i64_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        long absZ = 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        uiA = ld64(uA + ui64_f64.ui);
        sign = uiA >>> 63 != 0 ? 1 : 0;
        exp = (int) (uiA >>> 52) & 0x7FF;
        sig = uiA & 0xfffffffffffffL;
        shiftDist = 0x433 - exp;
        if (shiftDist <= 0) {
            if (shiftDist < -10) {
                if (uiA == (1L << 63) + ((long) 0x43E << 52) + 0L) {
                    return leave(fp + 16, -0x7fffffffffffffffL - 1L);
                }
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                return leave(fp + 16, exp == 0x7FF && sig != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
            }
            sig |= 0x10000000000000L;
            absZ = sig << -shiftDist;
        } else {
            if (53 <= shiftDist) {
                if (exact != 0 && ((long) exp | sig) != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                leave(fp + 16);
                return 0L;
            }
            sig |= 0x10000000000000L;
            absZ = sig >>> shiftDist;
            if (exact != 0 && absZ << shiftDist != sig) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
        }
        return leave(fp + 16, sign != 0 ? -absZ : absZ);
    }
}
