// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui32_f32;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_f32.c
 */
@SuppressWarnings("unused")
public final class F64_to_f32 {

    private F64_to_f32() {}

    public static int f64_to_f32(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long frac = 0;
        final int commonNaN = fp + 8;
        int uiZ = 0;
        int frac32 = 0;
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
                    uiZ = S_commonNaNToF32UI.softfloat_commonNaNToF32UI(commonNaN);
                } else {
                    uiZ = (sign << 31) + (0xFF << 23) + 0;
                }
                break L1;
            }
            frac32 = (int) Primitives_h.softfloat_shortShiftRightJam64(frac, 22);
            if ((exp | frac32) == 0) {
                uiZ = (sign << 31) + (0 << 23) + 0;
                break L1;
            }
            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(sign, exp - 0x381, frac32 | 0x40000000, fp + 36), sw_float32_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
