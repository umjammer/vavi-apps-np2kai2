// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam64.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam64 {

    private S_shiftRightJam64() {}

    public static long softfloat_shiftRightJam64(long a, int dist) {
        return Integer.compareUnsigned(dist, 63) < 0 ? a >>> dist | (long) (a << (-dist & 63) != 0L ? 1 : 0) : (long) (a != 0L ? 1 : 0);
    }
}
