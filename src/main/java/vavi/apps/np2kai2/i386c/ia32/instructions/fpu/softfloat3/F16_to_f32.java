// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui16_f16;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_to_f32.c
 */
@SuppressWarnings("unused")
public final class F16_to_f32 {

    private F16_to_f32() {}

    public static int f16_to_f32(int a, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        final int commonNaN = fp + 8;
        int uiZ = 0;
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
                    uiZ = S_commonNaNToF32UI.softfloat_commonNaNToF32UI(commonNaN);
                } else {
                    uiZ = (sign << 31) + (0xFF << 23) + 0;
                }
                break L1;
            }
            if (exp == 0) {
                if (frac == 0) {
                    uiZ = (sign << 31) + (0 << 23) + 0;
                    break L1;
                }
                copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(frac, fp + 44), exp8_sig16.SIZEOF);
                exp = ld32(normExpSig + exp8_sig16.exp) - 1;
                frac = ld32(normExpSig + exp8_sig16.sig);
            }
            uiZ = (sign << 31) + (exp + 0x70 << 23) + (frac << 13);
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
