// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_to_ui32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_to_ui32.c
 */
@SuppressWarnings("unused")
public final class F128M_to_ui32 {

    private F128M_to_ui32() {}

    public static int f128M_to_ui32(int aPtr, int roundingMode, int exact) {
        return F128_to_ui32.f128_to_ui32(aPtr, roundingMode, exact);
    }
}
