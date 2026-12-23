// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundPackToF16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundPackToF16.c
 */
@SuppressWarnings("unused")
public final class S_roundPackToF16 {

    private S_roundPackToF16() {}

    public static int softfloat_roundPackToF16(int sign, int exp, int sig, int ret_) {
        final int fp = enter(16);
        int roundingMode = 0;
        int roundNearEven = 0;
        int roundIncrement = 0;
        int roundBits = 0;
        int isTiny = 0;
        int uiZ = 0;
        final int uZ = fp + 0;
        L1: {
            roundingMode = Softfloat_state.softfloat_roundingMode;
            roundNearEven = roundingMode == Softfloat_h.softfloat_round_near_even ? 1 : 0;
            roundIncrement = 0x8;
            if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                roundIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) ? 0xF : 0;
            }
            roundBits = sig & 0xF;
            if (Integer.compareUnsigned(0x1D, exp) <= 0) {
                if (exp < 0) {
                    isTiny = Softfloat_state.softfloat_detectTininess == Softfloat_h.softfloat_tininess_beforeRounding || exp < -1 || Integer.compareUnsigned(sig + roundIncrement, 0x8000) < 0 ? 1 : 0;
                    sig = Primitives_h.softfloat_shiftRightJam32(sig, -exp);
                    exp = 0;
                    roundBits = sig & 0xF;
                    if (isTiny != 0 && roundBits != 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_underflow);
                    }
                } else if (0x1D < exp || Integer.compareUnsigned(0x8000, sig + roundIncrement) <= 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_overflow | Softfloat_h.softfloat_flag_inexact);
                    uiZ = (sign << 15) + (0x1F << 10) + 0 - (roundIncrement == 0 ? 1 : 0);
                    break L1;
                }
            }
            sig = sig + roundIncrement >>> 4;
            if (roundBits != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            sig &= ~(((roundBits ^ 8) == 0 ? 1 : 0) & roundNearEven);
            if (sig == 0) {
                exp = 0;
            }
            uiZ = (sign << 15) + ((exp & 0xffff) << 10) + sig;
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
