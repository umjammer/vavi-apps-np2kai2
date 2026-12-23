// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f64_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f64_roundToInt.c
 */
@SuppressWarnings("unused")
public final class F64_roundToInt {

    private F64_roundToInt() {}

    public static int f64_roundToInt(int a, int roundingMode, int exact, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        long uiA = 0;
        int exp = 0;
        long uiZ = 0;
        long lastBitMask = 0;
        long roundBitsMask = 0;
        final int uZ = fp + 8;
        L1: {
            copy(uA + ui64_f64.f, a, sw_float64_t.SIZEOF);
            uiA = ld64(uA + ui64_f64.ui);
            exp = (int) (uiA >>> 52) & 0x7FF;
            if (exp <= 0x3FE) {
                if ((uiA & 0x7fffffffffffffffL) == 0) {
                    copy(ret_, a, sw_float64_t.SIZEOF);
                    leave(fp + 16);
                    return ret_;
                }
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                uiZ = uiA & (1L << 63) + (0L << 52) + 0L;
                switch (roundingMode) {
                case Softfloat_h.softfloat_round_near_even:
                    if ((uiA & 0xfffffffffffffL) == 0) {
                        break;
                    }
                case Softfloat_h.softfloat_round_near_maxMag:
                    if (exp == 0x3FE) {
                        uiZ |= (0L << 63) + ((long) 0x3FF << 52) + 0L;
                    }
                    break;
                case Softfloat_h.softfloat_round_min:
                    if (uiZ != 0) {
                        uiZ = (1L << 63) + ((long) 0x3FF << 52) + 0L;
                    }
                    break;
                case Softfloat_h.softfloat_round_max:
                    if (uiZ == 0) {
                        uiZ = (0L << 63) + ((long) 0x3FF << 52) + 0L;
                    }
                    break;
                }
                break L1;
            }
            if (0x433 <= exp) {
                if (exp == 0x7FF && (uiA & 0xfffffffffffffL) != 0) {
                    uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, 0L);
                    break L1;
                }
                copy(ret_, a, sw_float64_t.SIZEOF);
                leave(fp + 16);
                return ret_;
            }
            uiZ = uiA;
            lastBitMask = 1L << 0x433 - exp;
            roundBitsMask = lastBitMask - 1L;
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                uiZ += lastBitMask >>> 1;
            } else if (roundingMode == Softfloat_h.softfloat_round_near_even) {
                uiZ += lastBitMask >>> 1;
                if ((uiZ & roundBitsMask) == 0) {
                    uiZ &= ~lastBitMask;
                }
            } else if (roundingMode == (uiZ >>> 63 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                uiZ += roundBitsMask;
            }
            uiZ &= ~roundBitsMask;
            if (uiZ != uiA) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
