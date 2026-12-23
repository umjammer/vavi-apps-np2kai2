// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_f64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_f64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_f64.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_f64 {

    private ExtF80_to_f64() {}

    public static int extF80_to_f64(int a, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        final int commonNaN = fp + 16;
        long uiZ = 0;
        final int uZ = fp + 40;
        L1: {
            copy(uA + Anon_ExtF80_to_f64.f, a, sw_extFloat80_t.SIZEOF);
            uiA64 = ldu16(uA + Anon_ExtF80_to_f64.s + sw_extFloat80_t.signExp);
            uiA0 = ld64(uA + Anon_ExtF80_to_f64.s + sw_extFloat80_t.signif);
            sign = (uiA64 & 0xffff) >> 15;
            exp = uiA64 & 0x7FFF;
            sig = uiA0;
            if (((long) exp | sig) == 0) {
                uiZ = ((long) sign << 63) + (0L << 52) + 0L;
                break L1;
            }
            if (exp == 0x7FFF) {
                if ((sig & 0x7fffffffffffffffL) != 0) {
                    S_extF80UIToCommonNaN.softfloat_extF80UIToCommonNaN(uiA64, uiA0, commonNaN);
                    uiZ = S_commonNaNToF64UI.softfloat_commonNaNToF64UI(commonNaN);
                } else {
                    uiZ = ((long) sign << 63) + ((long) 0x7FF << 52) + 0L;
                }
                break L1;
            }
            sig = Primitives_h.softfloat_shortShiftRightJam64(sig, 1);
            exp -= 0x3C01;
            if (4 < 4) {
                if (exp < -0x1000) {
                    exp = -0x1000;
                }
            }
            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(sign, exp, sig, fp + 48), sw_float64_t.SIZEOF);
            leave(fp + 64);
            return ret_;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
