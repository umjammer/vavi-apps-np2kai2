// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_lt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_lt.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_lt {

    private ExtF80M_lt() {}

    public static int extF80M_lt(int aPtr, int bPtr) {
        return ExtF80_lt.extF80_lt(aPtr, bPtr);
    }
}
