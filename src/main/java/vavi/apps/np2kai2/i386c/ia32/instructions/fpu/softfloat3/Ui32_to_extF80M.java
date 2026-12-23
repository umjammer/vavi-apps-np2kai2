// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui32_to_extF80M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui32_to_extF80M.c
 */
@SuppressWarnings("unused")
public final class Ui32_to_extF80M {

    private Ui32_to_extF80M() {}

    public static void ui32_to_extF80M(int a, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, Ui32_to_extF80.ui32_to_extF80(a, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
