// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_lt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_lt.c
 */
@SuppressWarnings("unused")
public final class F128M_lt {

    private F128M_lt() {}

    public static int f128M_lt(int aPtr, int bPtr) {
        return F128_lt.f128_lt(aPtr, bPtr);
    }
}
