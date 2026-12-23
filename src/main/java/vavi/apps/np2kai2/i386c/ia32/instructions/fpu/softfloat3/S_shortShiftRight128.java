// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shortShiftRight128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shortShiftRight128.c
 */
@SuppressWarnings("unused")
public final class S_shortShiftRight128 {

    private S_shortShiftRight128() {}

    public static int softfloat_shortShiftRight128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v64, a64 >>> dist);
        st64(z + uint128.v0, a64 << (-dist & 63) | a0 >>> dist);
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
