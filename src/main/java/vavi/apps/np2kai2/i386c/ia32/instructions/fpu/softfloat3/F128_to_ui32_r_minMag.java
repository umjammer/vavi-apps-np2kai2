// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_ui32_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_ui32_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F128_to_ui32_r_minMag {

    private F128_to_ui32_r_minMag() {}

    public static int f128_to_ui32_r_minMag(int a, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int exp = 0;
        long sig64 = 0;
        int shiftDist = 0;
        int sign = 0;
        int z = 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        exp = (int) (uiA64 >>> 48) & 0x7FFF;
        sig64 = uiA64 & 0xffffffffffffL | (long) (uiA0 != 0L ? 1 : 0);
        shiftDist = 0x402F - exp;
        if (49 <= shiftDist) {
            if (exact != 0 && ((long) exp | sig64) != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            leave(fp + 16);
            return 0;
        }
        sign = uiA64 >>> 63 != 0 ? 1 : 0;
        if (sign != 0 || shiftDist < 17) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            return leave(fp + 16, exp == 0x7FFF && sig64 != 0 ? 0xFFFFFFFF : sign != 0 ? 0xFFFFFFFF : 0xFFFFFFFF);
        }
        sig64 |= 0x1000000000000L;
        z = (int) (sig64 >>> shiftDist);
        if (exact != 0 && (z & 0xffffffffL) << shiftDist != sig64) {
            Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
        }
        leave(fp + 16);
        return z;
    }
}
