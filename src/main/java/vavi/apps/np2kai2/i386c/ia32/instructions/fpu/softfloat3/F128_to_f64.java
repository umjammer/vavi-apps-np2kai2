// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_f64.c
 */
@SuppressWarnings("unused")
public final class F128_to_f64 {

    private F128_to_f64() {}

    public static int f128_to_f64(int a, int ret_) {
        final int fp = enter(96);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long frac64 = 0;
        long frac0 = 0;
        final int commonNaN = fp + 16;
        long uiZ = 0;
        final int frac128 = fp + 40;
        final int uZ = fp + 56;
        L1: {
            copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
            uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
            uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
            sign = uiA64 >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA64 >>> 48) & 0x7FFF;
            frac64 = uiA64 & 0xffffffffffffL;
            frac0 = uiA0;
            if (exp == 0x7FFF) {
                if ((frac64 | frac0) != 0) {
                    S_f128UIToCommonNaN.softfloat_f128UIToCommonNaN(uiA64, uiA0, commonNaN);
                    uiZ = S_commonNaNToF64UI.softfloat_commonNaNToF64UI(commonNaN);
                } else {
                    uiZ = ((long) sign << 63) + ((long) 0x7FF << 52) + 0L;
                }
                break L1;
            }
            copy(frac128, Primitives_h.softfloat_shortShiftLeft128(frac64, frac0, 14, fp + 64), uint128.SIZEOF);
            frac64 = ld64(frac128 + uint128.v64) | (long) (ld64(frac128 + uint128.v0) != 0L ? 1 : 0);
            if (((long) exp | frac64) == 0) {
                uiZ = ((long) sign << 63) + (0L << 52) + 0L;
                break L1;
            }
            exp -= 0x3C01;
            if (4 < 4) {
                if (exp < -0x1000) {
                    exp = -0x1000;
                }
            }
            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(sign, exp, frac64 | 0x4000000000000000L, fp + 80), sw_float64_t.SIZEOF);
            leave(fp + 96);
            return ret_;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
