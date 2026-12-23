// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_to_i64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_to_i64.c
 */
@SuppressWarnings("unused")
public final class F128M_to_i64 {

    private F128M_to_i64() {}

    public static long f128M_to_i64(int aPtr, int roundingMode, int exact) {
        return F128_to_i64.f128_to_i64(aPtr, roundingMode, exact);
    }
}
