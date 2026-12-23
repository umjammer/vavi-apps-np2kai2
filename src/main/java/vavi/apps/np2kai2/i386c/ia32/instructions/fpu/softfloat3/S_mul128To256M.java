// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mul128To256M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mul128To256M.c
 */
@SuppressWarnings("unused")
public final class S_mul128To256M {

    private S_mul128To256M() {}

    public static void softfloat_mul128To256M(long a64, long a0, long b64, long b0, int zPtr) {
        final int fp = enter(112);
        final int p0 = fp + 0;
        final int p64 = fp + 16;
        final int p128 = fp + 32;
        long z64 = 0;
        long z128 = 0;
        long z192 = 0;
        copy(p0, S_mul64To128.softfloat_mul64To128(a0, b0, fp + 48), uint128.SIZEOF);
        st64(zPtr, ld64(p0 + uint128.v0));
        copy(p64, S_mul64To128.softfloat_mul64To128(a64, b0, fp + 64), uint128.SIZEOF);
        z64 = ld64(p64 + uint128.v0) + ld64(p0 + uint128.v64);
        z128 = ld64(p64 + uint128.v64) + (long) (Long.compareUnsigned(z64, ld64(p64 + uint128.v0)) < 0 ? 1 : 0);
        copy(p128, S_mul64To128.softfloat_mul64To128(a64, b64, fp + 80), uint128.SIZEOF);
        z128 += ld64(p128 + uint128.v0);
        z192 = ld64(p128 + uint128.v64) + (long) (Long.compareUnsigned(z128, ld64(p128 + uint128.v0)) < 0 ? 1 : 0);
        copy(p64, S_mul64To128.softfloat_mul64To128(a0, b64, fp + 96), uint128.SIZEOF);
        z64 += ld64(p64 + uint128.v0);
        st64(zPtr + 8, z64);
        st64(p64 + uint128.v64, ld64(p64 + uint128.v64) + (long) (Long.compareUnsigned(z64, ld64(p64 + uint128.v0)) < 0 ? 1 : 0));
        z128 += ld64(p64 + uint128.v64);
        st64(zPtr + 16, z128);
        st64(zPtr + 24, z192 + (long) (Long.compareUnsigned(z128, ld64(p64 + uint128.v64)) < 0 ? 1 : 0));
        leave(fp + 112);
    }
}
