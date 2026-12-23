// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_to_f32;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_to_f32.c
 */
@SuppressWarnings("unused")
public final class ExtF80_to_f32 {

    private ExtF80_to_f32() {}

    public static int extF80_to_f32(int a, int ret_) {
        final int fp = enter(48);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int sign = 0;
        int exp = 0;
        long sig = 0;
        final int commonNaN = fp + 16;
        int uiZ = 0;
        int sig32 = 0;
        final int uZ = fp + 40;
        L1: {
            copy(uA + Anon_ExtF80_to_f32.f, a, sw_extFloat80_t.SIZEOF);
            uiA64 = ldu16(uA + Anon_ExtF80_to_f32.s + sw_extFloat80_t.signExp);
            uiA0 = ld64(uA + Anon_ExtF80_to_f32.s + sw_extFloat80_t.signif);
            sign = (uiA64 & 0xffff) >> 15;
            exp = uiA64 & 0x7FFF;
            sig = uiA0;
            if (exp == 0x7FFF) {
                if ((sig & 0x7fffffffffffffffL) != 0) {
                    S_extF80UIToCommonNaN.softfloat_extF80UIToCommonNaN(uiA64, uiA0, commonNaN);
                    uiZ = S_commonNaNToF32UI.softfloat_commonNaNToF32UI(commonNaN);
                } else {
                    uiZ = (sign << 31) + (0xFF << 23) + 0;
                }
                break L1;
            }
            sig32 = (int) Primitives_h.softfloat_shortShiftRightJam64(sig, 33);
            if ((exp | sig32) == 0) {
                uiZ = (sign << 31) + (0 << 23) + 0;
                break L1;
            }
            exp -= 0x3F81;
            if (4 < 4) {
                if (exp < -0x1000) {
                    exp = -0x1000;
                }
            }
            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(sign, exp, sig32, fp + 44), sw_float32_t.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
