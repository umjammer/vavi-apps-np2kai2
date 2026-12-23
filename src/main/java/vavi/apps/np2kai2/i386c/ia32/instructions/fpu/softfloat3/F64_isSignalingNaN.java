// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class F64_isSignalingNaN {

    private F64_isSignalingNaN() {}

    public static int f64_isSignalingNaN(int a) {
        final int fp = enter(16);
        final int uA = fp + 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        return leave(fp + 16, (ld64(uA + ui64_f64.ui) & 0x7ff8000000000000L) == 0x7ff0000000000000L && (ld64(uA + ui64_f64.ui) & 0x7ffffffffffffL) != 0 ? 1 : 0);
    }
}
