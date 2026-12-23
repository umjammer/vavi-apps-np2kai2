// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_roundToInt.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_roundToInt.c
 */
@SuppressWarnings("unused")
public final class F128_roundToInt {

    private F128_roundToInt() {}

    public static int f128_roundToInt(int a, int roundingMode, int exact, int ret_) {
        final int fp = enter(96);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int exp = 0;
        final int uiZ = fp + 16;
        long lastBitMask0 = 0;
        long roundBitsMask = 0;
        int roundNearEven = 0;
        long lastBitMask64 = 0;
        final int uZ = fp + 32;
        L1: {
            copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
            uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
            uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
            exp = (int) (uiA64 >>> 48) & 0x7FFF;
            if (0x402F <= exp) {
                if (0x406F <= exp) {
                    if (exp == 0x7FFF && (uiA64 & 0xffffffffffffL | uiA0) != 0) {
                        copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, 0L, 0L, fp + 48), uint128.SIZEOF);
                        break L1;
                    }
                    copy(ret_, a, sw_float128_t.SIZEOF);
                    leave(fp + 96);
                    return ret_;
                }
                lastBitMask0 = 2L << 0x406E - exp;
                roundBitsMask = lastBitMask0 - 1L;
                st64(uiZ + uint128.v64, uiA64);
                st64(uiZ + uint128.v0, uiA0);
                roundNearEven = roundingMode == Softfloat_h.softfloat_round_near_even ? 1 : 0;
                if (roundNearEven != 0 || roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                    if (exp == 0x402F) {
                        if (Long.compareUnsigned(0x8000000000000000L, ld64(uiZ + uint128.v0)) <= 0) {
                            st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) + 1);
                            if (roundNearEven != 0 && ld64(uiZ + uint128.v0) == 0x8000000000000000L) {
                                st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) & (long) ~1);
                            }
                        }
                    } else {
                        copy(uiZ, Primitives_h.softfloat_add128(ld64(uiZ + uint128.v64), ld64(uiZ + uint128.v0), 0L, lastBitMask0 >>> 1, fp + 64), uint128.SIZEOF);
                        if (roundNearEven != 0 && (ld64(uiZ + uint128.v0) & roundBitsMask) == 0) {
                            st64(uiZ + uint128.v0, ld64(uiZ + uint128.v0) & ~lastBitMask0);
                        }
                    }
                } else if (roundingMode == (ld64(uiZ + uint128.v64) >>> 63 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                    copy(uiZ, Primitives_h.softfloat_add128(ld64(uiZ + uint128.v64), ld64(uiZ + uint128.v0), 0L, roundBitsMask, fp + 80), uint128.SIZEOF);
                }
                st64(uiZ + uint128.v0, ld64(uiZ + uint128.v0) & ~roundBitsMask);
                lastBitMask64 = (long) (lastBitMask0 == 0 ? 1 : 0);
            } else {
                if (exp < 0x3FFF) {
                    if ((uiA64 & 0x7fffffffffffffffL | uiA0) == 0) {
                        copy(ret_, a, sw_float128_t.SIZEOF);
                        leave(fp + 96);
                        return ret_;
                    }
                    if (exact != 0) {
                        Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                    }
                    st64(uiZ + uint128.v64, uiA64 & (1L << 63) + (0L << 48) + 0L);
                    st64(uiZ + uint128.v0, 0L);
                    switch (roundingMode) {
                    case Softfloat_h.softfloat_round_near_even:
                        if ((uiA64 & 0xffffffffffffL | uiA0) == 0) {
                            break;
                        }
                    case Softfloat_h.softfloat_round_near_maxMag:
                        if (exp == 0x3FFE) {
                            st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) | (0L << 63) + ((long) 0x3FFF << 48) + 0L);
                        }
                        break;
                    case Softfloat_h.softfloat_round_min:
                        if (ld64(uiZ + uint128.v64) != 0) {
                            st64(uiZ + uint128.v64, (1L << 63) + ((long) 0x3FFF << 48) + 0L);
                        }
                        break;
                    case Softfloat_h.softfloat_round_max:
                        if (ld64(uiZ + uint128.v64) == 0) {
                            st64(uiZ + uint128.v64, (0L << 63) + ((long) 0x3FFF << 48) + 0L);
                        }
                        break;
                    }
                    break L1;
                }
                st64(uiZ + uint128.v64, uiA64);
                st64(uiZ + uint128.v0, 0L);
                lastBitMask64 = 1L << 0x402F - exp;
                roundBitsMask = lastBitMask64 - 1L;
                if (roundingMode == Softfloat_h.softfloat_round_near_maxMag) {
                    st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) + (lastBitMask64 >>> 1));
                } else if (roundingMode == Softfloat_h.softfloat_round_near_even) {
                    st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) + (lastBitMask64 >>> 1));
                    if ((ld64(uiZ + uint128.v64) & roundBitsMask | uiA0) == 0) {
                        st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) & ~lastBitMask64);
                    }
                } else if (roundingMode == (ld64(uiZ + uint128.v64) >>> 63 != 0 ? Softfloat_h.softfloat_round_min : Softfloat_h.softfloat_round_max)) {
                    st64(uiZ + uint128.v64, (ld64(uiZ + uint128.v64) | (long) (uiA0 != 0L ? 1 : 0)) + roundBitsMask);
                }
                st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) & ~roundBitsMask);
                lastBitMask0 = 0L;
            }
            if (ld64(uiZ + uint128.v64) != uiA64 || ld64(uiZ + uint128.v0) != uiA0) {
                if (exact != 0) {
                    Softfloat_state.softfloat_exceptionFlags |= Softfloat_h.softfloat_flag_inexact;
                }
            }
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 96);
        return ret_;
    }
}
