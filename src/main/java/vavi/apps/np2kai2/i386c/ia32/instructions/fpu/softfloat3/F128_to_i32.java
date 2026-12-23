// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_i32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_i32.c
 */
@SuppressWarnings("unused")
public final class F128_to_i32 {

    private F128_to_i32() {}

    public static int f128_to_i32(int a, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long sig64 = 0;
        long sig0 = 0;
        int shiftDist = 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        sign = uiA64 >>> 63 != 0 ? 1 : 0;
        exp = (int) (uiA64 >>> 48) & 0x7FFF;
        sig64 = uiA64 & 0xffffffffffffL;
        sig0 = uiA0;
        if (exp != 0) {
            sig64 |= 0x1000000000000L;
        }
        sig64 |= (long) (sig0 != 0L ? 1 : 0);
        shiftDist = 0x4023 - exp;
        if (0 < shiftDist) {
            sig64 = Primitives_h.softfloat_shiftRightJam64(sig64, shiftDist);
        }
        return leave(fp + 16, S_roundToI32.softfloat_roundToI32(sign, sig64, roundingMode, exact));
    }
}
