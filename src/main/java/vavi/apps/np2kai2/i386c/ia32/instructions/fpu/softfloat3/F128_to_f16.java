// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_f16.c
 */
@SuppressWarnings("unused")
public final class F128_to_f16 {

    private F128_to_f16() {}

    public static int f128_to_f16(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long frac64 = 0;
        final int commonNaN = fp + 16;
        int uiZ = 0;
        int frac16 = 0;
        final int uZ = fp + 40;
        L1: {
            copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
            uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
            uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
            sign = uiA64 >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA64 >>> 48) & 0x7FFF;
            frac64 = uiA64 & 0xffffffffffffL | (long) (uiA0 != 0L ? 1 : 0);
            if (exp == 0x7FFF) {
                if (frac64 != 0) {
                    S_f128UIToCommonNaN.softfloat_f128UIToCommonNaN(uiA64, uiA0, commonNaN);
                    uiZ = S_commonNaNToF16UI.softfloat_commonNaNToF16UI(commonNaN);
                } else {
                    uiZ = (sign << 15) + (0x1F << 10) + 0;
                }
                break L1;
            }
            frac16 = (int) Primitives_h.softfloat_shortShiftRightJam64(frac64, 34);
            if ((exp | frac16) == 0) {
                uiZ = (sign << 15) + (0 << 10) + 0;
                break L1;
            }
            exp -= 0x3FF1;
            if (4 < 4) {
                if (exp < -0x40) {
                    exp = -0x40;
                }
            }
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, exp, frac16 | 0x4000, fp + 44), sw_float16_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
