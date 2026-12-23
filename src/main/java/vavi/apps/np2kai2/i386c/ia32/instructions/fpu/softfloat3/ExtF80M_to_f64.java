// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_to_f64.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_to_f64 {

    private ExtF80M_to_f64() {}

    public static int extF80M_to_f64(int aPtr, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_to_f64.extF80_to_f64(aPtr, fp + 0), sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
