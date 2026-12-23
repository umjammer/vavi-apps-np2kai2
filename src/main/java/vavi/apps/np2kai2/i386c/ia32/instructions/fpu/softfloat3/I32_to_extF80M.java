// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_extF80M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_extF80M.c
 */
@SuppressWarnings("unused")
public final class I32_to_extF80M {

    private I32_to_extF80M() {}

    public static void i32_to_extF80M(int a, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, I32_to_extF80.i32_to_extF80(a, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
