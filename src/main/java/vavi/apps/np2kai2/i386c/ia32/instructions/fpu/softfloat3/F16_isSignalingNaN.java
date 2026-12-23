// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class F16_isSignalingNaN {

    private F16_isSignalingNaN() {}

    public static int f16_isSignalingNaN(int a) {
        final int fp = enter(16);
        final int uA = fp + 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        return leave(fp + 16, (ldu16(uA + ui16_f16.ui) & 0x7E00) == 0x7C00 && (ldu16(uA + ui16_f16.ui) & 0x01FF) != 0 ? 1 : 0);
    }
}
