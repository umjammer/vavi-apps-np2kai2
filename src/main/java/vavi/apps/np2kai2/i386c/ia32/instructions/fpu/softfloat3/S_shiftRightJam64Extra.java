// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam64Extra.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam64Extra.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam64Extra {

    private S_shiftRightJam64Extra() {}

    public static int softfloat_shiftRightJam64Extra(long a, long extra, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        if (Integer.compareUnsigned(dist, 64) < 0) {
            st64(z + uint64_extra.v, a >>> dist);
            st64(z + uint64_extra.extra, a << (-dist & 63));
        } else {
            st64(z + uint64_extra.v, 0L);
            st64(z + uint64_extra.extra, dist == 64 ? a : (long) (a != 0L ? 1 : 0));
        }
        st64(z + uint64_extra.extra, ld64(z + uint64_extra.extra) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint64_extra.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
