// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shortShiftRightJam128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shortShiftRightJam128.c
 */
@SuppressWarnings("unused")
public final class S_shortShiftRightJam128 {

    private S_shortShiftRightJam128() {}

    public static int softfloat_shortShiftRightJam128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        int uNegDist = 0;
        final int z = fp + 0;
        uNegDist = -dist;
        st64(z + uint128.v64, a64 >>> dist);
        st64(z + uint128.v0, a64 << (uNegDist & 63) | a0 >>> dist | (long) (a0 << (uNegDist & 63) != 0L ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
