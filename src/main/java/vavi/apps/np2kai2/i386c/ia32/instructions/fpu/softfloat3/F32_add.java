// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_add.c
 */
@SuppressWarnings("unused")
public final class F32_add {

    private F32_add() {}

    public static int f32_add(int a, int b, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        copy(uB + ui32_f32.f, b, sw_float32_t.SIZEOF);
        uiB = ld32(uB + ui32_f32.ui);
        if ((uiA ^ uiB) >>> 31 != 0) {
            copy(ret_, S_subMagsF32.softfloat_subMagsF32(uiA, uiB, fp + 8), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_addMagsF32.softfloat_addMagsF32(uiA, uiB, fp + 12), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
