// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_mulAdd.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_mulAdd.c
 */
@SuppressWarnings("unused")
public final class F16_mulAdd {

    private F16_mulAdd() {}

    public static int f16_mulAdd(int a, int b, int c, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        final int uC = fp + 8;
        int uiC = 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        uiA = ldu16(uA + ui16_f16.ui);
        copy(uB + ui16_f16.f, b, sw_float16_t.SIZEOF);
        uiB = ldu16(uB + ui16_f16.ui);
        copy(uC + ui16_f16.f, c, sw_float16_t.SIZEOF);
        uiC = ldu16(uC + ui16_f16.ui);
        copy(ret_, S_mulAddF16.softfloat_mulAddF16(uiA, uiB, uiC, 0, fp + 12), sw_float16_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
