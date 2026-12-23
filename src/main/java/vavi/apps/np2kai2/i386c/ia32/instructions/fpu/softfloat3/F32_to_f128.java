// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.ui32_f32;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_f128.c
 */
@SuppressWarnings("unused")
public final class F32_to_f128 {

    private F32_to_f128() {}

    public static int f32_to_f128(int a, int ret_) {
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
            copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
            uiA = ld32(uA + ui32_f32.ui);
            sign = uiA >>> 31;
            exp = uiA >>> 23 & 0xFF;
            frac = uiA & 0x007FFFFF;
            if (exp == 0xFF) {
                if (frac != 0) {
                    S_f32UIToCommonNaN.softfloat_f32UIToCommonNaN(uiA, commonNaN);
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
                copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(frac, fp + 88), exp16_sig32.SIZEOF);
                exp = ld32(normExpSig + exp16_sig32.exp) - 1;
                frac = ld32(normExpSig + exp16_sig32.sig);
            }
            st64(uiZ + uint128.v64, ((long) sign << 63) + ((long) (exp + 0x3F80) << 48) + ((frac & 0xffffffffL) << 25));
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
