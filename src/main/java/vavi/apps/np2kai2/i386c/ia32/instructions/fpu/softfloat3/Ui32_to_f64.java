// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui32_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui32_to_f64.c
 */
@SuppressWarnings("unused")
public final class Ui32_to_f64 {

    private Ui32_to_f64() {}

    public static int ui32_to_f64(int a, int ret_) {
        final int fp = enter(16);
        long uiZ = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        if (a == 0) {
            uiZ = 0L;
        } else {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(a) + 21;
            uiZ = (0L << 63) + ((long) (0x432 - shiftDist) << 52) + ((a & 0xffffffffL) << shiftDist);
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
