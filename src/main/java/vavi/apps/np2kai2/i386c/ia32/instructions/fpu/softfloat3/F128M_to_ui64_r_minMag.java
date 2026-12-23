// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_to_ui64_r_minMag.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_to_ui64_r_minMag.c
 */
@SuppressWarnings("unused")
public final class F128M_to_ui64_r_minMag {

    private F128M_to_ui64_r_minMag() {}

    public static long f128M_to_ui64_r_minMag(int aPtr, int exact) {
        return F128_to_ui64_r_minMag.f128_to_ui64_r_minMag(aPtr, exact);
    }
}
