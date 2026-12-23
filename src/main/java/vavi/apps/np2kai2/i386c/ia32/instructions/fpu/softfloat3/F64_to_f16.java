// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_f16.c
 */
@SuppressWarnings("unused")
public final class F64_to_f16 {

    private F64_to_f16() {}

    public static int f64_to_f16(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long frac = 0;
        final int commonNaN = fp + 8;
        int uiZ = 0;
        int frac16 = 0;
        final int uZ = fp + 32;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            sign = uiA >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA >>> 52) & 0x7FF;
            frac = uiA & 0xfffffffffffffL;
            if (exp == 0x7FF) {
                if (frac != 0) {
                    S_f64UIToCommonNaN.softfloat_f64UIToCommonNaN(uiA, commonNaN);
                    uiZ = S_commonNaNToF16UI.softfloat_commonNaNToF16UI(commonNaN);
                } else {
                    uiZ = (sign << 15) + (0x1F << 10) + 0;
                }
                break L1;
            }
            frac16 = (int) Primitives_h.softfloat_shortShiftRightJam64(frac, 38);
            if ((exp | frac16) == 0) {
                uiZ = (sign << 15) + (0 << 10) + 0;
                break L1;
            }
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, exp - 0x3F1, frac16 | 0x4000, fp + 36), sw_float16_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
