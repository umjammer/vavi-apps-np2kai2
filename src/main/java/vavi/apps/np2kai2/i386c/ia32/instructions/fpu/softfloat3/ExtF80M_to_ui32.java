// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_to_ui32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_to_ui32.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_to_ui32 {

    private ExtF80M_to_ui32() {}

    public static int extF80M_to_ui32(int aPtr, int roundingMode, int exact) {
        return ExtF80_to_ui32.extF80_to_ui32(aPtr, roundingMode, exact);
    }
}
