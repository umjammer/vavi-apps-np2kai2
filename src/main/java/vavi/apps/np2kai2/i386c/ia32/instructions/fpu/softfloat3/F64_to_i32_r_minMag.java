// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_i32_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_i32_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F64_to_i32_r_minMag {

    private F64_to_i32_r_minMag() {}

    public static int f64_to_i32_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        int sign = 0;
        int absZ = 0;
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
            return 0;
        }
        sign = uiA >>> 63 != 0 ? 1 : 0;
        if (shiftDist < 22) {
            if (sign != 0 && exp == 0x41E && Long.compareUnsigned(sig, 0x200000L) < 0) {
                if (exact != 0 && sig != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                return leave(fp + 16, -0x7FFFFFFF - 1);
            }
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, exp == 0x7FF && sig != 0 ? -0x7FFFFFFF - 1 : sign != 0 ? -0x7FFFFFFF - 1 : -0x7FFFFFFF - 1);
        }
        sig |= 0x10000000000000L;
        absZ = (int) (sig >>> shiftDist);
        if (exact != 0 && (absZ & 0xffffffffL) << shiftDist != sig) {
            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
        }
        return leave(fp + 16, sign != 0 ? -absZ : absZ);
    }
}
