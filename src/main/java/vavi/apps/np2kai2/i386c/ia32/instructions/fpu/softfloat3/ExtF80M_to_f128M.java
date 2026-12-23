// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_to_f128M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_to_f128M.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_to_f128M {

    private ExtF80M_to_f128M() {}

    public static void extF80M_to_f128M(int aPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, ExtF80_to_f128.extF80_to_f128(aPtr, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
