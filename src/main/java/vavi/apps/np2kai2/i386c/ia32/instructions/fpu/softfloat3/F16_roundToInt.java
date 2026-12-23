// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_roundToInt.c
 */
@SuppressWarnings("unused")
public final class F16_roundToInt {

    private F16_roundToInt() {}

    public static int f16_roundToInt(int a, int roundingMode, int exact, int ret_) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        int exp = 0;
        int uiZ = 0;
        int lastBitMask = 0;
        int roundBitsMask = 0;
        final int uZ = fp + 4;
        L1: {
            copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
            uiA = ldu16(uA + ui16_f16.ui);
            exp = uiA >>> 10 & 0x1F;
            if (exp <= 0xE) {
                if ((uiA << 1 & 0xffff) == 0) {
                    copy(ret_, a, sw_float16_t.SIZEOF);
                    leave(fp + 16);
                    return ret_;
                }
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
                uiZ = uiA & (1 << 15) + (0 << 10) + 0;
                switch (roundingMode) {
                case Softfloat_h.softfloat_round_near_even:
                    if ((uiA & 0x03FF) == 0) {
                        break;
                    }
                case Softfloat_h.softfloat_round_near_maxMag:
                    if (exp == 0xE) {
                        uiZ |= (0 << 15) + (0xF << 10) + 0;
                    }
                    break;
                case Softfloat_h.softfloat_round_min:
                    if (uiZ != 0) {
                        uiZ = (1 << 15) + (0xF << 10) + 0;
                    }
                    break;
                case Softfloat_h.softfloat_round_max:
                    if (uiZ == 0) {
                        uiZ = (0 << 15) + (0xF << 10) + 0;
                    }
                    break;
                }
                break L1;
            }
            if (0x19 <= exp) {
                if (exp == 0x1F && (uiA & 0x03FF) != 0) {
                    uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, 0);
                    break L1;
                }
                copy(ret_, a, sw_float16_t.SIZEOF);
                leave(fp + 16);
                return ret_;
            }
            uiZ = uiA;
            lastBitMask = 1 << 0x19 - exp;
            roundBitsMask = lastBitMask - 1;
            if (roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                uiZ += lastBitMask >>> 1;
            } else if (roundingMode == Softfloat_h.softfloat_round_near_even) {
                uiZ += lastBitMask >>> 1;
                if ((uiZ & roundBitsMask) == 0) {
                    uiZ &= ~lastBitMask;
                }
            } else if (roundingMode == ((uiZ & 0xffff) >> 15 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                uiZ += roundBitsMask;
            }
            uiZ &= ~roundBitsMask;
            if (uiZ != uiA) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
