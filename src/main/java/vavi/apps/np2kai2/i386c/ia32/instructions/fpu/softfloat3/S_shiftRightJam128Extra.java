// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam128Extra.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam128Extra.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam128Extra {

    private S_shiftRightJam128Extra() {}

    public static int softfloat_shiftRightJam128Extra(long a64, long a0, long extra, int dist, int ret_) {
        final int fp = enter(32);
        int u8NegDist = 0;
        final int z = fp + 0;
        u8NegDist = -dist;
        if (Integer.compareUnsigned(dist, 64) < 0) {
            st64(z + uint128_extra.v + uint128.v64, a64 >>> dist);
            st64(z + uint128_extra.v + uint128.v0, a64 << (u8NegDist & 63) | a0 >>> dist);
            st64(z + uint128_extra.extra, a0 << (u8NegDist & 63));
        } else {
            st64(z + uint128_extra.v + uint128.v64, 0L);
            if (dist == 64) {
                st64(z + uint128_extra.v + uint128.v0, a64);
                st64(z + uint128_extra.extra, a0);
            } else {
                extra |= a0;
                if (Integer.compareUnsigned(dist, 128) < 0) {
                    st64(z + uint128_extra.v + uint128.v0, a64 >>> (dist & 63));
                    st64(z + uint128_extra.extra, a64 << (u8NegDist & 63));
                } else {
                    st64(z + uint128_extra.v + uint128.v0, 0L);
                    st64(z + uint128_extra.extra, dist == 128 ? a64 : (long) (a64 != 0L ? 1 : 0));
                }
            }
        }
        st64(z + uint128_extra.extra, ld64(z + uint128_extra.extra) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint128_extra.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
