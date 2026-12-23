// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_i64.c
 */
@SuppressWarnings("unused")
public final class F32_to_i64 {

    private F32_to_i64() {}

    public static long f32_to_i64(int a, int roundingMode, int exact) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int sig = 0;
        int shiftDist = 0;
        long sig64 = 0;
        long extra = 0;
        final int sig64Extra = fp + 8;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        sign = uiA >>> 31;
        exp = uiA >>> 23 & 0xFF;
        sig = uiA & 0x007FFFFF;
        shiftDist = 0xBE - exp;
        if (shiftDist < 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 48, exp == 0xFF && sig != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
        }
        if (exp != 0) {
            sig |= 0x00800000;
        }
        sig64 = (sig & 0xffffffffL) << 40;
        extra = 0L;
        if (shiftDist != 0) {
            copy(sig64Extra, Primitives_h.softfloat_shiftRightJam64Extra(sig64, 0L, shiftDist, fp + 24), uint64_extra.SIZEOF);
            sig64 = ld64(sig64Extra + uint64_extra.v);
            extra = ld64(sig64Extra + uint64_extra.extra);
        }
        return leave(fp + 48, S_roundToI64.softfloat_roundToI64(sign, sig64, extra, roundingMode, exact));
    }
}
