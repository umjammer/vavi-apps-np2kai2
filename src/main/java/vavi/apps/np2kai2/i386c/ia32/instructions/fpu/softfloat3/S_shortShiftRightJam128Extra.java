// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shortShiftRightJam128Extra.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shortShiftRightJam128Extra.c
 */
@SuppressWarnings("unused")
public final class S_shortShiftRightJam128Extra {

    private S_shortShiftRightJam128Extra() {}

    public static int softfloat_shortShiftRightJam128Extra(long a64, long a0, long extra, int dist, int ret_) {
        final int fp = enter(32);
        int uNegDist = 0;
        final int z = fp + 0;
        uNegDist = -dist;
        st64(z + uint128_extra.v + uint128.v64, a64 >>> dist);
        st64(z + uint128_extra.v + uint128.v0, a64 << (uNegDist & 63) | a0 >>> dist);
        st64(z + uint128_extra.extra, a0 << (uNegDist & 63) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint128_extra.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
