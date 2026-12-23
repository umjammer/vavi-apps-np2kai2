// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui32_f32;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_f64.c
 */
@SuppressWarnings("unused")
public final class F32_to_f64 {

    private F32_to_f64() {}

    public static int f32_to_f64(int a, int ret_) {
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
            copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
            uiA = ld32(uA + ui32_f32.ui);
            sign = uiA >>> 31;
            exp = uiA >>> 23 & 0xFF;
            frac = uiA & 0x007FFFFF;
            if (exp == 0xFF) {
                if (frac != 0) {
                    S_f32UIToCommonNaN.softfloat_f32UIToCommonNaN(uiA, commonNaN);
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
                copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(frac, fp + 48), exp16_sig32.SIZEOF);
                exp = ld32(normExpSig + exp16_sig32.exp) - 1;
                frac = ld32(normExpSig + exp16_sig32.sig);
            }
            uiZ = ((long) sign << 63) + ((long) (exp + 0x380) << 52) + ((frac & 0xffffffffL) << 29);
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
