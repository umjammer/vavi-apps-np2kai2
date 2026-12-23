// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_F64_to_extF80;
import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_to_extF80.c
 */
@SuppressWarnings("unused")
public final class F64_to_extF80 {

    private F64_to_extF80() {}

    public static int f64_to_extF80(int a, int ret_) {
        final int fp = enter(112);
        final int uA = fp + 0;
        long uiA = 0;
        int sign = 0;
        int exp = 0;
        long frac = 0;
        final int commonNaN = fp + 8;
        final int uiZ = fp + 32;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int normExpSig = fp + 48;
        final int uZ = fp + 64;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            sign = uiA >>> 63 != 0 ? 1 : 0;
            exp = (int) (uiA >>> 52) & 0x7FF;
            frac = uiA & 0xfffffffffffffL;
            if (exp == 0x7FF) {
                if (frac != 0) {
                    S_f64UIToCommonNaN.softfloat_f64UIToCommonNaN(uiA, commonNaN);
                    copy(uiZ, S_commonNaNToExtF80UI.softfloat_commonNaNToExtF80UI(commonNaN, fp + 80), uint128.SIZEOF);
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
                copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(frac, fp + 96), exp16_sig64.SIZEOF);
                exp = ld32(normExpSig + exp16_sig64.exp);
                frac = ld64(normExpSig + exp16_sig64.sig);
            }
            uiZ64 = sign << 15 | exp + 0x3C00;
            uiZ0 = (frac | 0x10000000000000L) << 11;
        }
        st16(uZ + Anon_F64_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_F64_to_extF80.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_F64_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 112);
        return ret_;
    }
}
