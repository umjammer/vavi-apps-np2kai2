// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_F32_to_extF80;
import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_to_extF80.c
 */
@SuppressWarnings("unused")
public final class F32_to_extF80 {

    private F32_to_extF80() {}

    public static int f32_to_extF80(int a, int ret_) {
        final int fp = enter(96);
        final int uA = fp + 0;
        int uiA = 0;
        int sign = 0;
        int exp = 0;
        int frac = 0;
        final int commonNaN = fp + 8;
        final int uiZ = fp + 32;
        int uiZ64 = 0;
        long uiZ0 = 0;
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
                    copy(uiZ, S_commonNaNToExtF80UI.softfloat_commonNaNToExtF80UI(commonNaN, fp + 72), uint128.SIZEOF);
                    uiZ64 = (int) ld64(uiZ + uint128.v64);
                    uiZ0 = ld64(uiZ + uint128.v0);
                } else {
                    uiZ64 = sign << 15 | 0x7FFF;
                    uiZ0 = 0x8000000000000000L;
                }
                break L1;
            }
            if (exp == 0) {
                if (frac == 0) {
                    uiZ64 = sign << 15 | 0;
                    uiZ0 = 0L;
                    break L1;
                }
                copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(frac, fp + 88), exp16_sig32.SIZEOF);
                exp = ld32(normExpSig + exp16_sig32.exp);
                frac = ld32(normExpSig + exp16_sig32.sig);
            }
            uiZ64 = sign << 15 | exp + 0x3F80;
            uiZ0 = ((frac | 0x00800000) & 0xffffffffL) << 40;
        }
        st16(uZ + Anon_F32_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_F32_to_extF80.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_F32_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
