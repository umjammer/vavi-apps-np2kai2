// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_to_extF80M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_to_extF80M.c
 */
@SuppressWarnings("unused")
public final class F128M_to_extF80M {

    private F128M_to_extF80M() {}

    public static void f128M_to_extF80M(int aPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, F128_to_extF80.f128_to_extF80(aPtr, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }
}
