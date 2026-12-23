// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_to_f128.c
 */
@SuppressWarnings("unused")
public final class F16_to_f128 {

    private F16_to_f128() {}

    public static int f16_to_f128(int a, int ret_) {
        final int fp = enter(96);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        final int commonNaN = fp + 8;
        final int uiZ = fp + 32;
        final int normExpSig = fp + 48;
        final int uZ = fp + 56;
        L1: {
            copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
            uiA = ldu16(uA + ui16_f16.ui);
            sign = (uiA & 0xffff) >> 15;
            exp = uiA >>> 10 & 0x1F;
            frac = uiA & 0x03FF;
            if (exp == 0x1F) {
                if (frac != 0) {
                    S_f16UIToCommonNaN.softfloat_f16UIToCommonNaN(uiA, commonNaN);
                    copy(uiZ, S_commonNaNToF128UI.softfloat_commonNaNToF128UI(commonNaN, fp + 72), uint128.SIZEOF);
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
                copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(frac, fp + 88), exp8_sig16.SIZEOF);
                exp = ld32(normExpSig + exp8_sig16.exp) - 1;
                frac = ld32(normExpSig + exp8_sig16.sig);
            }
            st64(uiZ + uint128.v64, ((long) sign << 63) + ((long) (exp + 0x3FF0) << 48) + ((frac & 0xffffffffL) << 38));
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
