// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shortShiftRightJam64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shortShiftRightJam64.c
 */
@SuppressWarnings("unused")
public final class S_shortShiftRightJam64 {

    private S_shortShiftRightJam64() {}

    public static long softfloat_shortShiftRightJam64(long a, int dist) {
        return a >>> dist | (long) ((a & (1L << dist) - 1L) != 0L ? 1 : 0);
    }
}
