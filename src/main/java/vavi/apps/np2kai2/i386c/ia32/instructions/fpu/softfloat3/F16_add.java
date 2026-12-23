// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_add.c
 */
@SuppressWarnings("unused")
public final class F16_add {

    private F16_add() {}

    public static int f16_add(int a, int b, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        uiA = ldu16(uA + ui16_f16.ui);
        copy(uB + ui16_f16.f, b, sw_float16_t.SIZEOF);
        uiB = ldu16(uB + ui16_f16.ui);
        if (((uiA ^ uiB) & 0xffff) >> 15 != 0) {
            copy(ret_, S_subMagsF16.softfloat_subMagsF16(uiA, uiB, fp + 8), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            copy(ret_, S_addMagsF16.softfloat_addMagsF16(uiA, uiB, fp + 12), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
