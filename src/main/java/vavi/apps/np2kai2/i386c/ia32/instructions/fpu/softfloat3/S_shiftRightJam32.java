// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam32.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam32 {

    private S_shiftRightJam32() {}

    public static int softfloat_shiftRightJam32(int a, int dist) {
        return Integer.compareUnsigned(dist, 31) < 0 ? a >>> dist | (a << (-dist & 31) != 0 ? 1 : 0) : a != 0 ? 1 : 0;
    }
}
