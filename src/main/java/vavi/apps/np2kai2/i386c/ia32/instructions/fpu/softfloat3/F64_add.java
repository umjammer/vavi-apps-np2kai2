// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_add.c
 */
@SuppressWarnings("unused")
public final class F64_add {

    private F64_add() {}

    public static int f64_add(int a, int b, int ret_) {
        final int fp = enter(32);
        final int uA = fp + 0;
        long uiA = 0;
        int signA = 0;
        final int uB = fp + 8;
        long uiB = 0;
        int signB = 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        uiA = ld64(uA + ui64_f64.ui);
        signA = uiA >>> 63 != 0 ? 1 : 0;
        copy(uB + ui64_f64.f, b, sw_float64_t.SIZEOF);
        uiB = ld64(uB + ui64_f64.ui);
        signB = uiB >>> 63 != 0 ? 1 : 0;
        if (signA == signB) {
            copy(ret_, S_addMagsF64.softfloat_addMagsF64(uiA, uiB, signA, fp + 16), sw_float64_t.SIZEOF);
            leave(fp + 32);
            return ret_;
        } else {
            copy(ret_, S_subMagsF64.softfloat_subMagsF64(uiA, uiB, signA, fp + 24), sw_float64_t.SIZEOF);
            leave(fp + 32);
            return ret_;
        }
    }
}
