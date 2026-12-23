// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class F32_isSignalingNaN {

    private F32_isSignalingNaN() {}

    public static int f32_isSignalingNaN(int a) {
        final int fp = enter(16);
        final int uA = fp + 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        return leave(fp + 16, (ld32(uA + ui32_f32.ui) & 0x7FC00000) == 0x7F800000 && (ld32(uA + ui32_f32.ui) & 0x003FFFFF) != 0 ? 1 : 0);
    }
}
