// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mul64To128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mul64To128.c
 */
@SuppressWarnings("unused")
public final class S_mul64To128 {

    private S_mul64To128() {}

    public static int softfloat_mul64To128(long a, long b, int ret_) {
        final int fp = enter(16);
        int a32 = 0;
        int a0 = 0;
        int b32 = 0;
        int b0 = 0;
        final int z = fp + 0;
        long mid1 = 0;
        long mid = 0;
        a32 = (int) (a >>> 32);
        a0 = (int) a;
        b32 = (int) (b >>> 32);
        b0 = (int) b;
        st64(z + uint128.v0, (a0 & 0xffffffffL) * (b0 & 0xffffffffL));
        mid1 = (a32 & 0xffffffffL) * (b0 & 0xffffffffL);
        mid = mid1 + (a0 & 0xffffffffL) * (b32 & 0xffffffffL);
        st64(z + uint128.v64, (a32 & 0xffffffffL) * (b32 & 0xffffffffL));
        st64(z + uint128.v64, ld64(z + uint128.v64) + ((long) (Long.compareUnsigned(mid, mid1) < 0 ? 1 : 0) << 32 | mid >>> 32));
        mid <<= 32;
        st64(z + uint128.v0, ld64(z + uint128.v0) + mid);
        st64(z + uint128.v64, ld64(z + uint128.v64) + (long) (Long.compareUnsigned(ld64(z + uint128.v0), mid) < 0 ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
