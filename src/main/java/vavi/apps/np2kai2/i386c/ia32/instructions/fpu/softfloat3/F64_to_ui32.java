// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_ui32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_ui32.c
 */
@SuppressWarnings("unused")
public final class F64_to_ui32 {

    private F64_to_ui32() {}

    public static int f64_to_ui32(int a, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        uiA = ld64(uA + ui64_f64.ui);
        sign = uiA >>> 63 != 0 ? 1 : 0;
        exp = (int) (uiA >>> 52) & 0x7FF;
        sig = uiA & 0xfffffffffffffL;
        if (exp != 0) {
            sig |= 0x10000000000000L;
        }
        shiftDist = 0x427 - exp;
        if (0 < shiftDist) {
            sig = Primitives_h.softfloat_shiftRightJam64(sig, shiftDist);
        }
        return leave(fp + 16, S_roundToUI32.softfloat_roundToUI32(sign, sig, roundingMode, exact));
    }
}
