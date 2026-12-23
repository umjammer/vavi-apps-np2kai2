// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_sub128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_sub128.c
 */
@SuppressWarnings("unused")
public final class S_sub128 {

    private S_sub128() {}

    public static int softfloat_sub128(long a64, long a0, long b64, long b0, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v0, a0 - b0);
        st64(z + uint128.v64, a64 - b64 - (long) (Long.compareUnsigned(a0, b0) < 0 ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
