// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_sqrt.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_sqrt {

    private ExtF80M_sqrt() {}

    public static void extF80M_sqrt(int aPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, ExtF80_sqrt.extF80_sqrt(aPtr, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
