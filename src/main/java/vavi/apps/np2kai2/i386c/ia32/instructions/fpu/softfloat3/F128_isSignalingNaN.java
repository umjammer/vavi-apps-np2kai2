// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class F128_isSignalingNaN {

    private F128_isSignalingNaN() {}

    public static int f128_isSignalingNaN(int a) {
        final int fp = enter(16);
        final int uA = fp + 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        return leave(fp + 16, (ld64(uA + ui128_f128.ui + uint128.v64) & 0x7fff800000000000L) == 0x7fff000000000000L && (ld64(uA + ui128_f128.ui + uint128.v0) != 0 || (ld64(uA + ui128_f128.ui + uint128.v64) & 0x7fffffffffffL) != 0) ? 1 : 0);
    }
}
