// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_to_ui64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_to_ui64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_to_ui64_r_minMag {

    private ExtF80M_to_ui64_r_minMag() {}

    public static long extF80M_to_ui64_r_minMag(int aPtr, int exact) {
        return ExtF80_to_ui64_r_minMag.extF80_to_ui64_r_minMag(aPtr, exact);
    }
}
