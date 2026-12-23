// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_mul.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_mul.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_mul {

    private ExtF80M_mul() {}

    public static void extF80M_mul(int aPtr, int bPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, ExtF80_mul.extF80_mul(aPtr, bPtr, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
