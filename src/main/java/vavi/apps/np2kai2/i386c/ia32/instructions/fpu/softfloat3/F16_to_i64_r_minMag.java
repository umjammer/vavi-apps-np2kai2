// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_to_i64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_to_i64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F16_to_i64_r_minMag {

    private F16_to_i64_r_minMag() {}

    public static long f16_to_i64_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int exp = 0;
        int frac = 0;
        int shiftDist = 0;
        int sign = 0;
        int alignedSig = 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        uiA = ldu16(uA + ui16_f16.ui);
        exp = uiA >>> 10 & 0x1F;
        frac = uiA & 0x03FF;
        shiftDist = exp - 0x0F;
        if (shiftDist < 0) {
            if (exact != 0 && (exp | frac) != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            leave(fp + 16);
            return 0L;
        }
        sign = (uiA & 0xffff) >> 15;
        if (exp == 0x1F) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, exp == 0x1F && frac != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
        }
        alignedSig = (frac | 0x0400) << shiftDist;
        if (exact != 0 && (alignedSig & 0x3FF) != 0) {
            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
        }
        alignedSig >>= 10;
        return leave(fp + 16, (long) (sign != 0 ? -alignedSig : alignedSig));
    }
}
