// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/primitives.h

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * primitives.h
 */
@SuppressWarnings("unused")
public final class Primitives_h {

    private Primitives_h() {}

    public static long softfloat_shortShiftRightJam64(long a, int dist) {
        return a >>> dist | (long) ((a & (1L << dist) - 1L) != 0L ? 1 : 0);
    }

    public static int softfloat_shiftRightJam32(int a, int dist) {
        return Integer.compareUnsigned(dist, 31) < 0 ? a >>> dist | (a << (-dist & 31) != 0 ? 1 : 0) : a != 0 ? 1 : 0;
    }

    public static long softfloat_shiftRightJam64(long a, int dist) {
        return Integer.compareUnsigned(dist, 63) < 0 ? a >>> dist | (long) (a << (-dist & 63) != 0L ? 1 : 0) : (long) (a != 0L ? 1 : 0);
    }

    public static int softfloat_eq128(long a64, long a0, long b64, long b0) {
        return a64 == b64 && a0 == b0 ? 1 : 0;
    }

    public static int softfloat_le128(long a64, long a0, long b64, long b0) {
        return Long.compareUnsigned(a64, b64) < 0 || a64 == b64 && Long.compareUnsigned(a0, b0) <= 0 ? 1 : 0;
    }

    public static int softfloat_lt128(long a64, long a0, long b64, long b0) {
        return Long.compareUnsigned(a64, b64) < 0 || a64 == b64 && Long.compareUnsigned(a0, b0) < 0 ? 1 : 0;
    }

    public static int softfloat_shortShiftLeft128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v64, a64 << dist | a0 >>> (-dist & 63));
        st64(z + uint128.v0, a0 << dist);
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int softfloat_shortShiftRight128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v64, a64 >>> dist);
        st64(z + uint128.v0, a64 << (-dist & 63) | a0 >>> dist);
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int softfloat_shortShiftRightJam64Extra(long a, long extra, int dist, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint64_extra.v, a >>> dist);
        st64(z + uint64_extra.extra, a << (-dist & 63) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint64_extra.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int softfloat_shortShiftRightJam128(long a64, long a0, int dist, int ret_) {
        final int fp = enter(16);
        int negDist = -dist;
        final int z = fp + 0;
        st64(z + uint128.v64, a64 >>> dist);
        st64(z + uint128.v0, a64 << (negDist & 63) | a0 >>> dist | (long) (a0 << (negDist & 63) != 0L ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int softfloat_shortShiftRightJam128Extra(long a64, long a0, long extra, int dist, int ret_) {
        final int fp = enter(32);
        int negDist = -dist;
        final int z = fp + 0;
        st64(z + uint128_extra.v + uint128.v64, a64 >>> dist);
        st64(z + uint128_extra.v + uint128.v0, a64 << (negDist & 63) | a0 >>> dist);
        st64(z + uint128_extra.extra, a0 << (negDist & 63) | (long) (extra != 0L ? 1 : 0));
        copy(ret_, z, uint128_extra.SIZEOF);
        leave(fp + 32);
        return ret_;
    }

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

    public static int softfloat_add128(long a64, long a0, long b64, long b0, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v0, a0 + b0);
        st64(z + uint128.v64, a64 + b64 + (long) (Long.compareUnsigned(ld64(z + uint128.v0), a0) < 0 ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int softfloat_sub128(long a64, long a0, long b64, long b0, int ret_) {
        final int fp = enter(16);
        final int z = fp + 0;
        st64(z + uint128.v0, a0 - b0);
        st64(z + uint128.v64, a64 - b64);
        st64(z + uint128.v64, ld64(z + uint128.v64) - (long) (Long.compareUnsigned(a0, b0) < 0 ? 1 : 0));
        copy(ret_, z, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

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
