// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_to_f32.c
 */
@SuppressWarnings("unused")
public final class F128M_to_f32 {

    private F128M_to_f32() {}

    public static int f128M_to_f32(int aPtr, int ret_) {
        final int fp = enter(16);
        copy(ret_, F128_to_f32.f128_to_f32(aPtr, fp + 0), sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
