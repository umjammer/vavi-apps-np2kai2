// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i64_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i64_to_f64.c
 */
@SuppressWarnings("unused")
public final class I64_to_f64 {

    private I64_to_f64() {}

    public static int i64_to_f64(long a, int ret_) {
        final int fp = enter(16);
        int sign = 0;
        final int uZ = fp + 0;
        long absA = 0;
        sign = a < 0L ? 1 : 0;
        if ((a & 0x7fffffffffffffffL) == 0) {
            st64(uZ + ui64_f64.ui, sign != 0 ? (1L << 63) + ((long) 0x43E << 52) + 0L : 0L);
            copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
        absA = sign != 0 ? -a : a;
        copy(ret_, S_normRoundPackToF64.softfloat_normRoundPackToF64(sign, 0x43C, absA, fp + 8), sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
