// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_eq128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_eq128.c
 */
@SuppressWarnings("unused")
public final class S_eq128 {

    private S_eq128() {}

    public static int softfloat_eq128(long a64, long a0, long b64, long b0) {
        return a64 == b64 && a0 == b0 ? 1 : 0;
    }
}
