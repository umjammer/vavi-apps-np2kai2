// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_i64.c
 */
@SuppressWarnings("unused")
public final class F64_to_i64 {

    private F64_to_i64() {}

    public static long f64_to_i64(int a, int roundingMode, int exact) {
        final int fp = enter(48);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        final int sigExtra = fp + 8;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            sign = uiA >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA >>> 52) & 0x7FF;
            sig = uiA & 0xfffffffffffffL;
            if (exp != 0) {
                sig |= 0x10000000000000L;
            }
            shiftDist = 0x433 - exp;
            if (shiftDist <= 0) {
                if (shiftDist < -11) {
                    break L1;
                }
                st64(sigExtra + uint64_extra.v, sig << -shiftDist);
                st64(sigExtra + uint64_extra.extra, 0L);
            } else {
                copy(sigExtra, Primitives_h.softfloat_shiftRightJam64Extra(sig, 0L, shiftDist, fp + 24), uint64_extra.SIZEOF);
            }
            return leave(fp + 48, S_roundToI64.softfloat_roundToI64(sign, ld64(sigExtra + uint64_extra.v), ld64(sigExtra + uint64_extra.extra), roundingMode, exact));
        }
        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        return leave(fp + 48, exp == 0x7FF && (uiA & 0xfffffffffffffL) != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
    }
}
