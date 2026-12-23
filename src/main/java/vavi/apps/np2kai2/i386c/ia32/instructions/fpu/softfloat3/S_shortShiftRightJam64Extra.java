// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shortShiftRightJam64Extra.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shortShiftRightJam64Extra.c
 */
@SuppressWarnings("unused")
public final class S_shortShiftRightJam64Extra {

    private S_shortShiftRightJam64Extra() {}

    public static int softfloat_shortShiftRightJam64Extra(long a, long extra, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint64_extra.v, a >>> dist);
        st64(z + uint64_extra.extra, a << (-dist & 63) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint64_extra.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
