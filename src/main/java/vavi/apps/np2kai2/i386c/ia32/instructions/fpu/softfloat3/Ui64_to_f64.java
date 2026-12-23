// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_f64.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_f64 {

    private Ui64_to_f64() {}

    public static int ui64_to_f64(long a, int ret_) {
        final int fp = enter(32);
        final int uZ = fp + 0;
        if (a == 0) {
            st64(uZ + ui64_f64.ui, 0L);
            copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
            leave(fp + 32);
            return ret_;
        }
        if ((a & 0x8000000000000000L) != 0) {
            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(0, 0x43D, Primitives_h.softfloat_shortShiftRightJam64(a, 1), fp + 8), sw_float64_t.SIZEOF);
            leave(fp + 32);
            return ret_;
        } else {
            copy(ret_, S_normRoundPackToF64.softfloat_normRoundPackToF64(0, 0x43C, a, fp + 16), sw_float64_t.SIZEOF);
            leave(fp + 32);
            return ret_;
        }
    }
}
