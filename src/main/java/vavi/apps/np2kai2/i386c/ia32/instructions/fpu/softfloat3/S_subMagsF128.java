// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_subMagsF128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_subMagsF128.c
 */
@SuppressWarnings("unused")
public final class S_subMagsF128 {

    private S_subMagsF128() {}

    public static int softfloat_subMagsF128(long uiA64, long uiA0, long uiB64, long uiB0, int signZ, int ret_) {
        final int fp = enter(208);
        int expA = 0;
        final int sigA = fp + 0;
        int expB = 0;
        final int sigB = fp + 16;
        final int sigZ = fp + 32;
        int expDiff = 0;
        int expZ = 0;
        final int uiZ = fp + 48;
        final int uZ = fp + 64;
        L9: {
            L8: {
                L7: {
                    L6: {
                        L5: {
                            L4: {
                                L3: {
                                    L2: {
                                        L1: {
                                            expA = (int) (uiA64 >>> 48) & 0x7FFF;
                                            st64(sigA + uint128.v64, uiA64 & 0xffffffffffffL);
                                            st64(sigA + uint128.v0, uiA0);
                                            expB = (int) (uiB64 >>> 48) & 0x7FFF;
                                            st64(sigB + uint128.v64, uiB64 & 0xffffffffffffL);
                                            st64(sigB + uint128.v0, uiB0);
                                            copy(sigA, Primitives_h.softfloat_shortShiftLeft128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), 4, fp + 80), uint128.SIZEOF);
                                            copy(sigB, Primitives_h.softfloat_shortShiftLeft128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), 4, fp + 96), uint128.SIZEOF);
                                            expDiff = expA - expB;
                                            if (0 < expDiff) {
                                                break L4;
                                            }
                                            if (expDiff < 0) {
                                                break L1;
                                            }
                                            if (expA == 0x7FFF) {
                                                if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0) | ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                                    break L8;
                                                }
                                                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                                                st64(uiZ + uint128.v64, 0xffff800000000000L);
                                                st64(uiZ + uint128.v0, 0L);
                                                break L9;
                                            }
                                            expZ = expA;
                                            if (expZ == 0) {
                                                expZ = 1;
                                            }
                                            if (Long.compareUnsigned(ld64(sigB + uint128.v64), ld64(sigA + uint128.v64)) < 0) {
                                                break L6;
                                            }
                                            if (Long.compareUnsigned(ld64(sigA + uint128.v64), ld64(sigB + uint128.v64)) < 0) {
                                                break L3;
                                            }
                                            if (Long.compareUnsigned(ld64(sigB + uint128.v0), ld64(sigA + uint128.v0)) < 0) {
                                                break L6;
                                            }
                                            if (Long.compareUnsigned(ld64(sigA + uint128.v0), ld64(sigB + uint128.v0)) < 0) {
                                                break L3;
                                            }
                                            st64(uiZ + uint128.v64, ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 48) + 0L);
                                            st64(uiZ + uint128.v0, 0L);
                                            break L9;
                                        }
                                        if (expB == 0x7FFF) {
                                            if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                                break L8;
                                            }
                                            st64(uiZ + uint128.v64, ((long) (signZ ^ 1) << 63) + ((long) 0x7FFF << 48) + 0L);
                                            st64(uiZ + uint128.v0, 0L);
                                            break L9;
                                        }
                                        if (expA != 0) {
                                            st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x10000000000000L);
                                        } else {
                                            expDiff++;
                                            if (expDiff == 0) {
                                                break L2;
                                            }
                                        }
                                        copy(sigA, S_shiftRightJam128.softfloat_shiftRightJam128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), -expDiff, fp + 112), uint128.SIZEOF);
                                    }
                                    expZ = expB;
                                    st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x10000000000000L);
                                }
                                signZ = signZ == 0 ? 1 : 0;
                                copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 128), uint128.SIZEOF);
                                break L7;
                            }
                            if (expA == 0x7FFF) {
                                if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0) {
                                    break L8;
                                }
                                st64(uiZ + uint128.v64, uiA64);
                                st64(uiZ + uint128.v0, uiA0);
                                break L9;
                            }
                            if (expB != 0) {
                                st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x10000000000000L);
                            } else {
                                expDiff--;
                                if (expDiff == 0) {
                                    break L5;
                                }
                            }
                            copy(sigB, S_shiftRightJam128.softfloat_shiftRightJam128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), expDiff, fp + 144), uint128.SIZEOF);
                        }
                        expZ = expA;
                        st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x10000000000000L);
                    }
                    copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 160), uint128.SIZEOF);
                }
                copy(ret_, S_normRoundPackToF128.softfloat_normRoundPackToF128(signZ, expZ - 5, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), fp + 176), sw_float128_t.SIZEOF);
                leave(fp + 208);
                return ret_;
            }
            copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 192), uint128.SIZEOF);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 208);
        return ret_;
    }
}
