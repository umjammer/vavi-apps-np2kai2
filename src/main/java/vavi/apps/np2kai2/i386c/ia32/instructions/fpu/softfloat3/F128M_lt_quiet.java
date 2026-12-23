// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_lt_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_lt_quiet.c
 */
@SuppressWarnings("unused")
public final class F128M_lt_quiet {

    private F128M_lt_quiet() {}

    public static int f128M_lt_quiet(int aPtr, int bPtr) {
        return F128_lt_quiet.f128_lt_quiet(aPtr, bPtr);
    }
}
