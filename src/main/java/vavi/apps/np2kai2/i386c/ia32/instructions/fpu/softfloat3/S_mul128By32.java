// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mul128By32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mul128By32.c
 */
@SuppressWarnings("unused")
public final class S_mul128By32 {

    private S_mul128By32() {}

    public static int softfloat_mul128By32(long a64, long a0, int b, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        long mid = 0;
        int carry = 0;
        st64(z + uint128.v0, a0 * (b & 0xffffffffL));
        mid = ((int) (a0 >>> 32) & 0xffffffffL) * (b & 0xffffffffL);
        carry = (int) (ld64(z + uint128.v0) >>> 32) - (int) mid;
        st64(z + uint128.v64, a64 * (b & 0xffffffffL) + ((int) (mid + (carry & 0xffffffffL) >>> 32) & 0xffffffffL));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
