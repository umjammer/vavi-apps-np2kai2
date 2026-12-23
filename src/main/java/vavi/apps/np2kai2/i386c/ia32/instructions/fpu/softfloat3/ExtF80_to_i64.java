// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_i64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_i64.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_i64 {

    private ExtF80_to_i64() {}

    public static long extF80_to_i64(int a, int roundingMode, int exact) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA64 = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        long sigExtra = 0;
        final int sig64Extra = fp + 16;
        copy(uA + Anon_ExtF80_to_i64.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_to_i64.s + sw_extFloat80_t.signExp);
        sign = (uiA64 & 0xffff) >> 15;
        exp = uiA64 & 0x7FFF;
        sig = ld64(uA + Anon_ExtF80_to_i64.s + sw_extFloat80_t.signif);
        shiftDist = 0x403E - exp;
        if (shiftDist <= 0) {
            if (shiftDist != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                return leave(fp + 48, exp == 0x7FFF && (sig & 0x7fffffffffffffffL) != 0 ? -0x7fffffffffffffffL - 1L : sign != 0 ? -0x7fffffffffffffffL - 1L : -0x7fffffffffffffffL - 1L);
            }
            sigExtra = 0L;
        } else {
            copy(sig64Extra, Primitives_h.softfloat_shiftRightJam64Extra(sig, 0L, shiftDist, fp + 32), uint64_extra.SIZEOF);
            sig = ld64(sig64Extra + uint64_extra.v);
            sigExtra = ld64(sig64Extra + uint64_extra.extra);
        }
        return leave(fp + 48, S_roundToI64.softfloat_roundToI64(sign, sig, sigExtra, roundingMode, exact));
    }
}
