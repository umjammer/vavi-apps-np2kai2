// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_lt_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_lt_quiet.c
 */
@SuppressWarnings("unused")
public final class F64_lt_quiet {

    private F64_lt_quiet() {}

    public static int f64_lt_quiet(int a, int b) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        final int uB = fp + 8;
        long uiB = 0;
        int signA = 0;
        int signB = 0;
        copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
        uiA = ld64(uA + ui64_f64.ui);
        copy(uB + ui64_f64.f, b, sw_float64_t.SIZEOF);
        uiB = ld64(uB + ui64_f64.ui);
        if ((~uiA & 0x7ff0000000000000L) == 0L && (uiA & 0xfffffffffffffL) != 0 || (~uiB & 0x7ff0000000000000L) == 0L && (uiB & 0xfffffffffffffL) != 0) {
            if ((uiA & 0x7ff8000000000000L) == 0x7ff0000000000000L && (uiA & 0x7ffffffffffffL) != 0 || (uiB & 0x7ff8000000000000L) == 0x7ff0000000000000L && (uiB & 0x7ffffffffffffL) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            }
            leave(fp + 16);
            return 0;
        }
        signA = uiA >>> 63 != 0 ? 1 : 0;
        signB = uiB >>> 63 != 0 ? 1 : 0;
        return leave(fp + 16, signA != signB ? (signA != 0 && ((uiA | uiB) & 0x7fffffffffffffffL) != 0 ? 1 : 0) : uiA != uiB && (signA ^ (Long.compareUnsigned(uiA, uiB) < 0 ? 1 : 0)) != 0 ? 1 : 0);
    }
}
