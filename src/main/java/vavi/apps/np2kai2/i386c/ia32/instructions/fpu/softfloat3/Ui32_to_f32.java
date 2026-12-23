// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui32_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui32_to_f32.c
 */
@SuppressWarnings("unused")
public final class Ui32_to_f32 {

    private Ui32_to_f32() {}

    public static int ui32_to_f32(int a, int ret_) {
        final int fp = enter(16);
        final int uZ = fp + 0;
        if (a == 0) {
            st32(uZ + ui32_f32.ui, 0);
            copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
        if ((a & 0x80000000) != 0) {
            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(0, 0x9D, a >>> 1 | a & 1, fp + 4), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_normRoundPackToF32.softfloat_normRoundPackToF32(0, 0x9C, a, fp + 8), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
