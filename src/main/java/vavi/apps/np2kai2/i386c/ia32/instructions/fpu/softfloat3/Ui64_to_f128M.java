// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_f128M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_f128M.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_f128M {

    private Ui64_to_f128M() {}

    public static void ui64_to_f128M(long a, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, Ui64_to_f128.ui64_to_f128(a, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
