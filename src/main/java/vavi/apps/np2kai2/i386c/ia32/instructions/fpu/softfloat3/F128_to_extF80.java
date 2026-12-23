// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_F128_to_extF80;
import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_to_extF80.c
 */
@SuppressWarnings("unused")
public final class F128_to_extF80 {

    private F128_to_extF80() {}

    public static int f128_to_extF80(int a, int ret_) {
        final int fp = enter(192);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long frac64 = 0;
        long frac0 = 0;
        final int commonNaN = fp + 16;
        final int uiZ = fp + 40;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int normExpSig = fp + 56;
        final int sig128 = fp + 80;
        final int uZ = fp + 96;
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
                    copy(uiZ, S_commonNaNToExtF80UI.softfloat_commonNaNToExtF80UI(commonNaN, fp + 112), uint128.SIZEOF);
                    uiZ64 = (int) ld64(uiZ + uint128.v64);
                    uiZ0 = ld64(uiZ + uint128.v0);
                } else {
                    uiZ64 = sign << 15 | 0x7FFF;
                    uiZ0 = 0x8000000000000000L;
                }
                break L1;
            }
            if (exp == 0) {
                if ((frac64 | frac0) == 0) {
                    uiZ64 = sign << 15 | 0;
                    uiZ0 = 0L;
                    break L1;
                }
                copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(frac64, frac0, fp + 128), exp32_sig128.SIZEOF);
                exp = ld32(normExpSig + exp32_sig128.exp);
                frac64 = ld64(normExpSig + exp32_sig128.sig + uint128.v64);
                frac0 = ld64(normExpSig + exp32_sig128.sig + uint128.v0);
            }
            copy(sig128, Primitives_h.softfloat_shortShiftLeft128(frac64 | 0x1000000000000L, frac0, 15, fp + 152), uint128.SIZEOF);
            copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(sign, exp, ld64(sig128 + uint128.v64), ld64(sig128 + uint128.v0), 80, fp + 168), sw_extFloat80_t.SIZEOF);
            leave(fp + 192);
            return ret_;
        }
        st16(uZ + Anon_F128_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_F128_to_extF80.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_F128_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 192);
        return ret_;
    }
}
