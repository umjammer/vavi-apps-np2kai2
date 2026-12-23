// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_le.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_le.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_le {

    private ExtF80M_le() {}

    public static int extF80M_le(int aPtr, int bPtr) {
        return ExtF80_le.extF80_le(aPtr, bPtr);
    }
}
