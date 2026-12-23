// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_lt_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_lt_quiet.c
 */
@SuppressWarnings("unused")
public final class F128_lt_quiet {

    private F128_lt_quiet() {}

    public static int f128_lt_quiet(int a, int b) {
        final int fp = enter(32);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        final int uB = fp + 16;
        long uiB64 = 0;
        long uiB0 = 0;
        int signA = 0;
        int signB = 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        copy(uB + ui128_f128.f, b, sw_float128_t.SIZEOF);
        uiB64 = ld64(uB + ui128_f128.ui + uint128.v64);
        uiB0 = ld64(uB + ui128_f128.ui + uint128.v0);
        if ((~uiA64 & 0x7fff000000000000L) == 0L && (uiA0 != 0 || (uiA64 & 0xffffffffffffL) != 0) || (~uiB64 & 0x7fff000000000000L) == 0L && (uiB0 != 0 || (uiB64 & 0xffffffffffffL) != 0)) {
            if ((uiA64 & 0x7fff800000000000L) == 0x7fff000000000000L && (uiA0 != 0 || (uiA64 & 0x7fffffffffffL) != 0) || (uiB64 & 0x7fff800000000000L) == 0x7fff000000000000L && (uiB0 != 0 || (uiB64 & 0x7fffffffffffL) != 0)) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            }
            leave(fp + 32);
            return 0;
        }
        signA = uiA64 >>> 63 != 0 ? 1 : 0;
        signB = uiB64 >>> 63 != 0 ? 1 : 0;
        return leave(fp + 32, signA != signB ? (signA != 0 && ((uiA64 | uiB64) & 0x7fffffffffffffffL | uiA0 | uiB0) != 0 ? 1 : 0) : (uiA64 != uiB64 || uiA0 != uiB0) && (signA ^ Primitives_h.softfloat_lt128(uiA64, uiA0, uiB64, uiB0)) != 0 ? 1 : 0);
    }
}
