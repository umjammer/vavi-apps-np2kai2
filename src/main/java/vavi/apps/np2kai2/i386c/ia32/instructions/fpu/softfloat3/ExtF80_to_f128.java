// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_f128;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_f128.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_f128 {

    private ExtF80_to_f128() {}

    public static int extF80_to_f128(int a, int ret_) {
        final int fp = enter(128);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int exp = 0;
        long frac = 0;
        final int commonNaN = fp + 16;
        final int uiZ = fp + 40;
        int sign = 0;
        final int frac128 = fp + 56;
        final int uZ = fp + 72;
        copy(uA + Anon_ExtF80_to_f128.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_to_f128.s + sw_extFloat80_t.signExp);
        uiA0 = ld64(uA + Anon_ExtF80_to_f128.s + sw_extFloat80_t.signif);
        exp = uiA64 & 0x7FFF;
        frac = uiA0 & 0x7fffffffffffffffL;
        if (exp == 0x7FFF && frac != 0) {
            S_extF80UIToCommonNaN.softfloat_extF80UIToCommonNaN(uiA64, uiA0, commonNaN);
            copy(uiZ, S_commonNaNToF128UI.softfloat_commonNaNToF128UI(commonNaN, fp + 88), uint128.SIZEOF);
        } else {
            sign = (uiA64 & 0xffff) >> 15;
            copy(frac128, Primitives_h.softfloat_shortShiftLeft128(0L, frac, 49, fp + 104), uint128.SIZEOF);
            st64(uiZ + uint128.v64, ((long) sign << 63) + ((exp & 0xffffffffL) << 48) + ld64(frac128 + uint128.v64));
            st64(uiZ + uint128.v0, ld64(frac128 + uint128.v0));
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 128);
        return ret_;
    }
}
