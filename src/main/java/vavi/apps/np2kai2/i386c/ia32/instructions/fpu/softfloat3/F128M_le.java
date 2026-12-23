// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_le.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_le.c
 */
@SuppressWarnings("unused")
public final class F128M_le {

    private F128M_le() {}

    public static int f128M_le(int aPtr, int bPtr) {
        return F128_le.f128_le(aPtr, bPtr);
    }
}
