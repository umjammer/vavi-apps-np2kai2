// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_ui32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_ui32;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_ui32.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_ui32 {

    private ExtF80_to_ui32() {}

    public static int extF80_to_ui32(int a, int roundingMode, int exact) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA64 = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        int shiftDist = 0;
        copy(uA + Anon_ExtF80_to_ui32.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_to_ui32.s + sw_extFloat80_t.signExp);
        sign = (uiA64 & 0xffff) >> 15;
        exp = uiA64 & 0x7FFF;
        sig = ld64(uA + Anon_ExtF80_to_ui32.s + sw_extFloat80_t.signif);
        shiftDist = 0x4032 - exp;
        if (shiftDist <= 0) {
            shiftDist = 1;
        }
        sig = Primitives_h.softfloat_shiftRightJam64(sig, shiftDist);
        return leave(fp + 16, S_roundToUI32.softfloat_roundToUI32(sign, sig, roundingMode, exact));
    }
}
