// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_f64.c
 */
@SuppressWarnings("unused")
public final class I32_to_f64 {

    private I32_to_f64() {}

    public static int i32_to_f64(int a, int ret_) {
        final int fp = enter(16);
        long uiZ = 0;
        int sign = 0;
        int absA = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        if (a == 0) {
            uiZ = 0L;
        } else {
            sign = a < 0 ? 1 : 0;
            absA = sign != 0 ? -a : a;
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(absA) + 21;
            uiZ = ((long) sign << 63) + ((long) (0x432 - shiftDist) << 52) + ((absA & 0xffffffffL) << shiftDist);
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
