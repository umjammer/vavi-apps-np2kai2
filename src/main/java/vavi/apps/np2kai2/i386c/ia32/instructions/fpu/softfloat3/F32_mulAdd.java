// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_mulAdd.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_mulAdd.c
 */
@SuppressWarnings("unused")
public final class F32_mulAdd {

    private F32_mulAdd() {}

    public static int f32_mulAdd(int a, int b, int c, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        final int uC = fp + 8;
        int uiC = 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        copy(uB + ui32_f32.f, b, sw_float32_t.SIZEOF);
        uiB = ld32(uB + ui32_f32.ui);
        copy(uC + ui32_f32.f, c, sw_float32_t.SIZEOF);
        uiC = ld32(uC + ui32_f32.ui);
        copy(ret_, S_mulAddF32.softfloat_mulAddF32(uiA, uiB, uiC, 0, fp + 12), sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
