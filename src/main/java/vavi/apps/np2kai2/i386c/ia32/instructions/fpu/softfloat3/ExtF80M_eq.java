// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_eq.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_eq.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_eq {

    private ExtF80M_eq() {}

    public static int extF80M_eq(int aPtr, int bPtr) {
        return ExtF80_eq.extF80_eq(aPtr, bPtr);
    }
}
