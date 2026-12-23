// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_eq_signaling.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_eq_signaling.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_eq_signaling {

    private ExtF80M_eq_signaling() {}

    public static int extF80M_eq_signaling(int aPtr, int bPtr) {
        return ExtF80_eq_signaling.extF80_eq_signaling(aPtr, bPtr);
    }
}
