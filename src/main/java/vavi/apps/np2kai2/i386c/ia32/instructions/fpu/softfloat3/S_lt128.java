// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_lt128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_lt128.c
 */
@SuppressWarnings("unused")
public final class S_lt128 {

    private S_lt128() {}

    public static int softfloat_lt128(long a64, long a0, long b64, long b0) {
        return Long.compareUnsigned(a64, b64) < 0 || a64 == b64 && Long.compareUnsigned(a0, b0) < 0 ? 1 : 0;
    }
}
