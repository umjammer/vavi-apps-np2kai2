// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_sqrt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_sqrt.c
 */
@SuppressWarnings("unused")
public final class F128M_sqrt {

    private F128M_sqrt() {}

    public static void f128M_sqrt(int aPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, F128_sqrt.f128_sqrt(aPtr, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
