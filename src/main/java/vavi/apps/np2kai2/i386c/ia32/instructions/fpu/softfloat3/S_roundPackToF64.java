// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_roundPackToF64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_roundPackToF64.c
 */
@SuppressWarnings("unused")
public final class S_roundPackToF64 {

    private S_roundPackToF64() {}

    public static int softfloat_roundPackToF64(int sign, int exp, long sig, int ret_) {
        final int fp = enter(16);
        int roundingMode = 0;
        int roundNearEven = 0;
        int roundIncrement = 0;
        int roundBits = 0;
        int isTiny = 0;
        long uiZ = 0;
        final int uZ = fp + 0;
        L1: {
            roundingMode = Softfloat_state.softfloat_roundingMode;
            roundNearEven = roundingMode == Softfloat_h.softfloat_round_near_even ? 1 : 0;
            roundIncrement = 0x200;
            if (roundNearEven == 0 && roundingMode != Softfloat_h.softfloat_round_near_maxMag) {
                roundIncrement = roundingMode == (sign != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max) ? 0x3FF : 0;
            }
            roundBits = (int) (sig & (long) 0x3FF);
            if (0x7FD <= (exp & 0xffff)) {
                if (exp < 0) {
                    isTiny = Softfloat_state.softfloat_detectTininess == Softfloat_h.softfloat_tininess_beforeRounding || exp < -1 || Long.compareUnsigned(sig + (roundIncrement & 0xffffffffL), 0x8000000000000000L) < 0 ? 1 : 0;
                    sig = Primitives_h.softfloat_shiftRightJam64(sig, -exp);
                    exp = 0;
                    roundBits = (int) (sig & (long) 0x3FF);
                    if (isTiny != 0 && roundBits != 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_underflow);
                    }
                } else if (0x7FD < exp || Long.compareUnsigned(0x8000000000000000L, sig + (roundIncrement & 0xffffffffL)) <= 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_overflow | Softfloat_h.softfloat_flag_inexact);
                    uiZ = ((long) sign << 63) + ((long) 0x7FF << 52) + 0L - (long) (roundIncrement == 0 ? 1 : 0);
                    break L1;
                }
            }
            sig = sig + (roundIncrement & 0xffffffffL) >>> 10;
            if (roundBits != 0) {
                Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
            }
            sig &= ~((long) (((roundBits ^ 0x200) == 0 ? 1 : 0) & roundNearEven));
            if (sig == 0) {
                exp = 0;
            }
            uiZ = ((long) sign << 63) + ((long) exp << 52) + sig;
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
