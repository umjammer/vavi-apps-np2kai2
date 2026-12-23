// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_mulAdd.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_mulAdd.c
 */
@SuppressWarnings("unused")
public final class F64_mulAdd {

    private F64_mulAdd() {}

    public static int f64_mulAdd(int a, int b, int c, int ret_) {
        final int fp = enter(32);
        final int uA = fp + 0;
        long uiA = 0;
        final int uB = fp + 8;
        long uiB = 0;
        final int uC = fp + 16;
        long uiC = 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        uiA = ld64(uA + ui64_f64.ui);
        copy(uB + ui64_f64.f, b, sw_float64_t.SIZEOF);
        uiB = ld64(uB + ui64_f64.ui);
        copy(uC + ui64_f64.f, c, sw_float64_t.SIZEOF);
        uiC = ld64(uC + ui64_f64.ui);
        copy(ret_, S_mulAddF64.softfloat_mulAddF64(uiA, uiB, uiC, 0, fp + 24), sw_float64_t.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
