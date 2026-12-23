// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_extF80M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_extF80M.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_extF80M {

    private Ui64_to_extF80M() {}

    public static void ui64_to_extF80M(long a, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, Ui64_to_extF80.ui64_to_extF80(a, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
