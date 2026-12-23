// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_to_i64.c
 */
@SuppressWarnings("unused")
public final class F16_to_i64 {

    private F16_to_i64() {}

    public static long f16_to_i64(int a, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        int sig32 = 0;
        int shiftDist = 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        uiA = ldu16(uA + ui16_f16.ui);
        sign = (uiA & 0xffff) >> 15;
        exp = uiA >>> 10 & 0x1F;
        frac = uiA & 0x03FF;
        if (exp == 0x1F) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, frac != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
        }
        sig32 = frac;
        if (exp != 0) {
            sig32 |= 0x0400;
            shiftDist = exp - 0x19;
            if (0 <= shiftDist) {
                sig32 <<= shiftDist;
                return leave(fp + 16, (long) (sign != 0 ? -sig32 : sig32));
            }
            shiftDist = exp - 0x0D;
            if (0 < shiftDist) {
                sig32 <<= shiftDist;
            }
        }
        return leave(fp + 16, (long) S_roundToI32.softfloat_roundToI32(sign, sig32 & 0xffffffffL, roundingMode, exact));
    }
}
