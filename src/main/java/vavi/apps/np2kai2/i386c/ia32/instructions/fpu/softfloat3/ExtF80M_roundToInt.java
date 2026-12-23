// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_roundToInt.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_roundToInt {

    private ExtF80M_roundToInt() {}

    public static void extF80M_roundToInt(int aPtr, int roundingMode, int exact, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, ExtF80_roundToInt.extF80_roundToInt(aPtr, roundingMode, exact, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
