// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_div.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_div.c
 */
@SuppressWarnings("unused")
public final class F128M_div {

    private F128M_div() {}

    public static void f128M_div(int aPtr, int bPtr, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, F128_div.f128_div(aPtr, bPtr, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
