// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_f32.c
 */
@SuppressWarnings("unused")
public final class I32_to_f32 {

    private I32_to_f32() {}

    public static int i32_to_f32(int a, int ret_) {
        final int fp = enter(16);
        int sign = 0;
        final int uZ = fp + 0;
        int absA = 0;
        sign = a < 0 ? 1 : 0;
        if ((a & 0x7FFFFFFF) == 0) {
            st32(uZ + ui32_f32.ui, sign != 0 ? (1 << 31) + (0x9E << 23) + 0 : 0);
            copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
        absA = sign != 0 ? -a : a;
        copy(ret_, S_normRoundPackToF32.softfloat_normRoundPackToF32(sign, 0x9C, absA, fp + 4), sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
