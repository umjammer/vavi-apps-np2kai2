// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_f16.c
 */
@SuppressWarnings("unused")
public final class F32_to_f16 {

    private F32_to_f16() {}

    public static int f32_to_f16(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        final int commonNaN = fp + 8;
        int uiZ = 0;
        int frac16 = 0;
        final int uZ = fp + 32;
        L1: {
            copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
            uiA = ld32(uA + ui32_f32.ui);
            sign = uiA >>> 31;
            exp = uiA >>> 23 & 0xFF;
            frac = uiA & 0x007FFFFF;
            if (exp == 0xFF) {
                if (frac != 0) {
                    S_f32UIToCommonNaN.softfloat_f32UIToCommonNaN(uiA, commonNaN);
                    uiZ = S_commonNaNToF16UI.softfloat_commonNaNToF16UI(commonNaN);
                } else {
                    uiZ = (sign << 15) + (0x1F << 10) + 0;
                }
                break L1;
            }
            frac16 = frac >>> 9 | ((frac & 0x1FF) != 0 ? 1 : 0);
            if ((exp | frac16) == 0) {
                uiZ = (sign << 15) + (0 << 10) + 0;
                break L1;
            }
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, exp - 0x71, frac16 | 0x4000, fp + 36), sw_float16_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
