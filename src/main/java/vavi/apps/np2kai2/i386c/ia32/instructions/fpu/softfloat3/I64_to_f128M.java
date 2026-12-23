// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i64_to_f128M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i64_to_f128M.c
 */
@SuppressWarnings("unused")
public final class I64_to_f128M {

    private I64_to_f128M() {}

    public static void i64_to_f128M(long a, int zPtr) {
        final int fp = enter(16);
        copy(zPtr, I64_to_f128.i64_to_f128(a, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
