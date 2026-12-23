// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_ui64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_ui64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F32_to_ui64_r_minMag {

    private F32_to_ui64_r_minMag() {}

    public static long f32_to_ui64_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int exp = 0;
        int sig = 0;
        int shiftDist = 0;
        int sign = 0;
        long sig64 = 0;
        long z = 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        exp = uiA >>> 23 & 0xFF;
        sig = uiA & 0x007FFFFF;
        shiftDist = 0xBE - exp;
        if (64 <= shiftDist) {
            if (exact != 0 && (exp | sig) != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            leave(fp + 16);
            return 0L;
        }
        sign = uiA >>> 31;
        if (sign != 0 || shiftDist < 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, exp == 0xFF && sig != 0 ? -1L : sign != 0 ? -1L : -1L);
        }
        sig |= 0x00800000;
        sig64 = (sig & 0xffffffffL) << 40;
        z = sig64 >>> shiftDist;
        shiftDist = 40 - shiftDist;
        if (exact != 0 && shiftDist < 0 && sig << (shiftDist & 31) != 0) {
            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
        }
        leave(fp + 16);
        return z;
    }
}
