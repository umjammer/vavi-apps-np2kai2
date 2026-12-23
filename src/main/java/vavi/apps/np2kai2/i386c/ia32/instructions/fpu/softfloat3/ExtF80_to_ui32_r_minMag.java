// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_ui32_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_ui32_r_minMag;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_ui32_r_minMag.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_ui32_r_minMag {

    private ExtF80_to_ui32_r_minMag() {}

    public static int extF80_to_ui32_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA64 = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        int sign = 0;
        int z = 0;
        copy(uA + Anon_ExtF80_to_ui32_r_minMag.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_to_ui32_r_minMag.s + sw_extFloat80_t.signExp);
        exp = uiA64 & 0x7FFF;
        sig = ld64(uA + Anon_ExtF80_to_ui32_r_minMag.s + sw_extFloat80_t.signif);
        shiftDist = 0x403E - exp;
        if (64 <= shiftDist) {
            if (exact != 0 && ((long) exp | sig) != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            leave(fp + 16);
            return 0;
        }
        sign = (uiA64 & 0xffff) >> 15;
        if (sign != 0 || shiftDist < 32) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, exp == 0x7FFF && (sig & 0x7fffffffffffffffL) != 0 ? 0xFFFFFFFF : sign != 0 ? 0xFFFFFFFF : 0xFFFFFFFF);
        }
        z = (int) (sig >>> shiftDist);
        if (exact != 0 && (z & 0xffffffffL) << shiftDist != sig) {
            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
        }
        leave(fp + 16);
        return z;
    }
}
