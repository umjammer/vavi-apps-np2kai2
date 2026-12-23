// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_eq_signaling.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_eq_signaling.c
 */
@SuppressWarnings("unused")
public final class F128M_eq_signaling {

    private F128M_eq_signaling() {}

    public static int f128M_eq_signaling(int aPtr, int bPtr) {
        return F128_eq_signaling.f128_eq_signaling(aPtr, bPtr);
    }
}
