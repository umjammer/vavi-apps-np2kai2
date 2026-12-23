// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mul64ByShifted32To128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mul64ByShifted32To128.c
 */
@SuppressWarnings("unused")
public final class S_mul64ByShifted32To128 {

    private S_mul64ByShifted32To128() {}

    public static int softfloat_mul64ByShifted32To128(long a, int b, int ret_) {
        final int fp = enter(16);
        long mid = 0;
        final int z = fp + 0;
        mid = ((int) a & 0xffffffffL) * (b & 0xffffffffL);
        st64(z + uint128.v0, mid << 32);
        st64(z + uint128.v64, ((int) (a >>> 32) & 0xffffffffL) * (b & 0xffffffffL) + (mid >>> 32));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
