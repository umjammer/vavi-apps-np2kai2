// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_to_f64.c
 */
@SuppressWarnings("unused")
public final class F16_to_f64 {

    private F16_to_f64() {}

    public static int f16_to_f64(int a, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        final int commonNaN = fp + 8;
        long uiZ = 0;
        final int normExpSig = fp + 32;
        final int uZ = fp + 40;
        L1: {
            copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
            uiA = ldu16(uA + ui16_f16.ui);
            sign = (uiA & 0xffff) >> 15;
            exp = uiA >>> 10 & 0x1F;
            frac = uiA & 0x03FF;
            if (exp == 0x1F) {
                if (frac != 0) {
                    S_f16UIToCommonNaN.softfloat_f16UIToCommonNaN(uiA, commonNaN);
                    uiZ = S_commonNaNToF64UI.softfloat_commonNaNToF64UI(commonNaN);
                } else {
                    uiZ = ((long) sign << 63) + ((long) 0x7FF << 52) + 0L;
                }
                break L1;
            }
            if (exp == 0) {
                if (frac == 0) {
                    uiZ = ((long) sign << 63) + (0L << 52) + 0L;
                    break L1;
                }
                copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(frac, fp + 48), exp8_sig16.SIZEOF);
                exp = ld32(normExpSig + exp8_sig16.exp) - 1;
                frac = ld32(normExpSig + exp8_sig16.sig);
            }
            uiZ = ((long) sign << 63) + ((long) (exp + 0x3F0) << 52) + ((frac & 0xffffffffL) << 42);
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
