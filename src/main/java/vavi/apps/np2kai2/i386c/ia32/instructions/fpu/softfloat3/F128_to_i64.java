// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_i64.c
 */
@SuppressWarnings("unused")
public final class F128_to_i64 {

    private F128_to_i64() {}

    public static long f128_to_i64(int a, int roundingMode, int exact) {
        final int fp = enter(80);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long sig64 = 0;
        long sig0 = 0;
        int shiftDist = 0;
        final int sig128 = fp + 16;
        final int sigExtra = fp + 32;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        sign = uiA64 >>> 63 != 0 ? 1 : 0;
        exp = (int) (uiA64 >>> 48) & 0x7FFF;
        sig64 = uiA64 & 0xffffffffffffL;
        sig0 = uiA0;
        shiftDist = 0x402F - exp;
        if (shiftDist <= 0) {
            if (shiftDist < -15) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                return leave(fp + 80, exp == 0x7FFF && (sig64 | sig0) != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
            }
            sig64 |= 0x1000000000000L;
            if (shiftDist != 0) {
                copy(sig128, Primitives_h.softfloat_shortShiftLeft128(sig64, sig0, -shiftDist, fp + 48), uint128.SIZEOF);
                sig64 = ld64(sig128 + uint128.v64);
                sig0 = ld64(sig128 + uint128.v0);
            }
        } else {
            if (exp != 0) {
                sig64 |= 0x1000000000000L;
            }
            copy(sigExtra, Primitives_h.softfloat_shiftRightJam64Extra(sig64, sig0, shiftDist, fp + 64), uint64_extra.SIZEOF);
            sig64 = ld64(sigExtra + uint64_extra.v);
            sig0 = ld64(sigExtra + uint64_extra.extra);
        }
        return leave(fp + 80, S_roundToI64.softfloat_roundToI64(sign, sig64, sig0, roundingMode, exact));
    }
}
