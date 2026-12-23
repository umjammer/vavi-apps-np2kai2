// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_roundToInt.c
 */
@SuppressWarnings("unused")
public final class F32_roundToInt {

    private F32_roundToInt() {}

    public static int f32_roundToInt(int a, int roundingMode, int exact, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int exp = 0;
        int uiZ = 0;
        int lastBitMask = 0;
        int roundBitsMask = 0;
        final int uZ = fp + 4;
        L1: {
            copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
            uiA = ld32(uA + ui32_f32.ui);
            exp = uiA >>> 23 & 0xFF;
            if (exp <= 0x7E) {
                if (uiA << 1 == 0) {
                    copy(ret_, a, sw_float32_t.SIZEOF);
                    leave(fp + 16);
                    return ret_;
                }
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                uiZ = uiA & (1 << 31) + (0 << 23) + 0;
                switch (roundingMode) {
                case Softfloat_h.softfloat_round_near_even:
                    if ((uiA & 0x007FFFFF) == 0) {
                        break;
                    }
                case Softfloat_h.softfloat_round_near_maxMag:
                    if (exp == 0x7E) {
                        uiZ |= (0 << 31) + (0x7F << 23) + 0;
                    }
                    break;
                case Softfloat_h.softfloat_round_min:
                    if (uiZ != 0) {
                        uiZ = (1 << 31) + (0x7F << 23) + 0;
                    }
                    break;
                case Softfloat_h.softfloat_round_max:
                    if (uiZ == 0) {
                        uiZ = (0 << 31) + (0x7F << 23) + 0;
                    }
                    break;
                }
                break L1;
            }
            if (0x96 <= exp) {
                if (exp == 0xFF && (uiA & 0x007FFFFF) != 0) {
                    uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, 0);
                    break L1;
                }
                copy(ret_, a, sw_float32_t.SIZEOF);
                leave(fp + 16);
                return ret_;
            }
            uiZ = uiA;
            lastBitMask = 1 << 0x96 - exp;
            roundBitsMask = lastBitMask - 1;
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                uiZ += lastBitMask >>> 1;
            } else if (roundingMode == Softfloat_h.softfloat_round_near_even) {
                uiZ += lastBitMask >>> 1;
                if ((uiZ & roundBitsMask) == 0) {
                    uiZ &= ~lastBitMask;
                }
            } else if (roundingMode == (uiZ >>> 31 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                uiZ += roundBitsMask;
            }
            uiZ &= ~roundBitsMask;
            if (uiZ != uiA) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
