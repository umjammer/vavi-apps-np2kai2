// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_le_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_le_quiet.c
 */
@SuppressWarnings("unused")
public final class F128M_le_quiet {

    private F128M_le_quiet() {}

    public static int f128M_le_quiet(int aPtr, int bPtr) {
        return F128_le_quiet.f128_le_quiet(aPtr, bPtr);
    }
}
