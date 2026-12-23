// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_f16;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_f16.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_f16 {

    private ExtF80_to_f16() {}

    public static int extF80_to_f16(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        final int commonNaN = fp + 16;
        int uiZ = 0;
        int sig16 = 0;
        final int uZ = fp + 40;
        L1: {
            copy(uA + Anon_ExtF80_to_f16.f, a, sw_extFloat80_t.SIZEOF);
            uiA64 = ldu16(uA + Anon_ExtF80_to_f16.s + sw_extFloat80_t.signExp);
            uiA0 = ld64(uA + Anon_ExtF80_to_f16.s + sw_extFloat80_t.signif);
            sign = (uiA64 & 0xffff) >> 15;
            exp = uiA64 & 0x7FFF;
            sig = uiA0;
            if (exp == 0x7FFF) {
                if ((sig & 0x7fffffffffffffffL) != 0) {
                    S_extF80UIToCommonNaN.softfloat_extF80UIToCommonNaN(uiA64, uiA0, commonNaN);
                    uiZ = S_commonNaNToF16UI.softfloat_commonNaNToF16UI(commonNaN);
                } else {
                    uiZ = (sign << 15) + (0x1F << 10) + 0;
                }
                break L1;
            }
            sig16 = (int) Primitives_h.softfloat_shortShiftRightJam64(sig, 49);
            if ((exp | sig16) == 0) {
                uiZ = (sign << 15) + (0 << 10) + 0;
                break L1;
            }
            exp -= 0x3FF1;
            if (4 < 4) {
                if (exp < -0x40) {
                    exp = -0x40;
                }
            }
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, exp, sig16, fp + 44), sw_float16_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
