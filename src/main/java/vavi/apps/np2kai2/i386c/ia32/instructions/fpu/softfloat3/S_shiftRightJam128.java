// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam128.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam128 {

    private S_shiftRightJam128() {}

    public static int softfloat_shiftRightJam128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        int u8NegDist = 0;
        final int z = fp + 0;
        if (Integer.compareUnsigned(dist, 64) < 0) {
            u8NegDist = -dist;
            st64(z + uint128.v64, a64 >>> dist);
            st64(z + uint128.v0, a64 << (u8NegDist & 63) | a0 >>> dist | (long) (a0 << (u8NegDist & 63) != 0L ? 1 : 0));
        } else {
            st64(z + uint128.v64, 0L);
            st64(z + uint128.v0, Integer.compareUnsigned(dist, 127) < 0 ? a64 >>> (dist & 63) | (long) ((a64 & (1L << (dist & 63)) - 1L | a0) != 0L ? 1 : 0) : (long) ((a64 | a0) != 0L ? 1 : 0));
        }
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
