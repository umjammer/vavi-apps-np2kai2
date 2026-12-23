// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_ui32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_ui32.c
 */
@SuppressWarnings("unused")
public final class F32_to_ui32 {

    private F32_to_ui32() {}

    public static int f32_to_ui32(int a, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int sig = 0;
        long sig64 = 0;
        int shiftDist = 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        sign = uiA >>> 31;
        exp = uiA >>> 23 & 0xFF;
        sig = uiA & 0x007FFFFF;
        if (exp != 0) {
            sig |= 0x00800000;
        }
        sig64 = (sig & 0xffffffffL) << 32;
        shiftDist = 0xAA - exp;
        if (0 < shiftDist) {
            sig64 = Primitives_h.softfloat_shiftRightJam64(sig64, shiftDist);
        }
        return leave(fp + 16, S_roundToUI32.softfloat_roundToUI32(sign, sig64, roundingMode, exact));
    }
}
