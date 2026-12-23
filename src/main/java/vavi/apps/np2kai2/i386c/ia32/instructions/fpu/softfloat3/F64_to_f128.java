// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_f128.c
 */
@SuppressWarnings("unused")
public final class F64_to_f128 {

    private F64_to_f128() {}

    public static int f64_to_f128(int a, int ret_) {
        final int fp = enter(144);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long frac = 0;
        final int commonNaN = fp + 8;
        final int uiZ = fp + 32;
        final int normExpSig = fp + 48;
        final int frac128 = fp + 64;
        final int uZ = fp + 80;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            sign = uiA >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA >>> 52) & 0x7FF;
            frac = uiA & 0xfffffffffffffL;
            if (exp == 0x7FF) {
                if (frac != 0) {
                    S_f64UIToCommonNaN.softfloat_f64UIToCommonNaN(uiA, commonNaN);
                    copy(uiZ, S_commonNaNToF128UI.softfloat_commonNaNToF128UI(commonNaN, fp + 96), uint128.SIZEOF);
                } else {
                    st64(uiZ + uint128.v64, ((long) sign << 63) + ((long) 0x7FFF << 48) + 0L);
                    st64(uiZ + uint128.v0, 0L);
                }
                break L1;
            }
            if (exp == 0) {
                if (frac == 0) {
                    st64(uiZ + uint128.v64, ((long) sign << 63) + (0L << 48) + 0L);
                    st64(uiZ + uint128.v0, 0L);
                    break L1;
                }
                copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(frac, fp + 112), exp16_sig64.SIZEOF);
                exp = ld32(normExpSig + exp16_sig64.exp) - 1;
                frac = ld64(normExpSig + exp16_sig64.sig);
            }
            copy(frac128, Primitives_h.softfloat_shortShiftLeft128(0L, frac, 60, fp + 128), uint128.SIZEOF);
            st64(uiZ + uint128.v64, ((long) sign << 63) + ((long) (exp + 0x3C00) << 48) + ld64(frac128 + uint128.v64));
            st64(uiZ + uint128.v0, ld64(frac128 + uint128.v0));
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 144);
        return ret_;
    }
}
