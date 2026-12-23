// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_addMagsF128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_addMagsF128.c
 */
@SuppressWarnings("unused")
public final class S_addMagsF128 {

    private S_addMagsF128() {}

    public static int softfloat_addMagsF128(long uiA64, long uiA0, long uiB64, long uiB0, int signZ, int ret_) {
        final int fp = enter(240);
        int expA = 0;
        final int sigA = fp + 0;
        int expB = 0;
        final int sigB = fp + 16;
        int expDiff = 0;
        final int uiZ = fp + 32;
        final int sigZ = fp + 48;
        int expZ = 0;
        long sigZExtra = 0;
        final int sig128Extra = fp + 64;
        final int uZ = fp + 88;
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
                            expDiff = expA - expB;
                            if (expDiff == 0) {
                                if (expA == 0x7FFF) {
                                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0) | ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                        break L4;
                                    }
                                    st64(uiZ + uint128.v64, uiA64);
                                    st64(uiZ + uint128.v0, uiA0);
                                    break L5;
                                }
                                copy(sigZ, Primitives_h.softfloat_add128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 104), uint128.SIZEOF);
                                if (expA == 0) {
                                    st64(uiZ + uint128.v64, ((long) signZ << 63) + (0L << 48) + ld64(sigZ + uint128.v64));
                                    st64(uiZ + uint128.v0, ld64(sigZ + uint128.v0));
                                    break L5;
                                }
                                expZ = expA;
                                st64(sigZ + uint128.v64, ld64(sigZ + uint128.v64) | 0x2000000000000L);
                                sigZExtra = 0L;
                                break L2;
                            }
                            if (expDiff < 0) {
                                if (expB == 0x7FFF) {
                                    if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                        break L4;
                                    }
                                    st64(uiZ + uint128.v64, ((long) signZ << 63) + ((long) 0x7FFF << 48) + 0L);
                                    st64(uiZ + uint128.v0, 0L);
                                    break L5;
                                }
                                expZ = expB;
                                if (expA != 0) {
                                    st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                                } else {
                                    expDiff++;
                                    sigZExtra = 0L;
                                    if (expDiff == 0) {
                                        break L1;
                                    }
                                }
                                copy(sig128Extra, S_shiftRightJam128Extra.softfloat_shiftRightJam128Extra(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), 0L, -expDiff, fp + 120), uint128_extra.SIZEOF);
                                copy(sigA, sig128Extra + uint128_extra.v, uint128.SIZEOF);
                                sigZExtra = ld64(sig128Extra + uint128_extra.extra);
                            } else {
                                if (expA == 0x7FFF) {
                                    if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0) {
                                        break L4;
                                    }
                                    st64(uiZ + uint128.v64, uiA64);
                                    st64(uiZ + uint128.v0, uiA0);
                                    break L5;
                                }
                                expZ = expA;
                                if (expB != 0) {
                                    st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x1000000000000L);
                                } else {
                                    expDiff--;
                                    sigZExtra = 0L;
                                    if (expDiff == 0) {
                                        break L1;
                                    }
                                }
                                copy(sig128Extra, S_shiftRightJam128Extra.softfloat_shiftRightJam128Extra(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), 0L, expDiff, fp + 144), uint128_extra.SIZEOF);
                                copy(sigB, sig128Extra + uint128_extra.v, uint128.SIZEOF);
                                sigZExtra = ld64(sig128Extra + uint128_extra.extra);
                            }
                        }
                        copy(sigZ, Primitives_h.softfloat_add128(ld64(sigA + uint128.v64) | 0x1000000000000L, ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 168), uint128.SIZEOF);
                        expZ--;
                        if (Long.compareUnsigned(ld64(sigZ + uint128.v64), 0x2000000000000L) < 0) {
                            break L3;
                        }
                        expZ++;
                    }
                    copy(sig128Extra, Primitives_h.softfloat_shortShiftRightJam128Extra(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, 1, fp + 184), uint128_extra.SIZEOF);
                    copy(sigZ, sig128Extra + uint128_extra.v, uint128.SIZEOF);
                    sigZExtra = ld64(sig128Extra + uint128_extra.extra);
                }
                copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(signZ, expZ, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, fp + 208), sw_float128_t.SIZEOF);
                leave(fp + 240);
                return ret_;
            }
            copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 224), uint128.SIZEOF);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 240);
        return ret_;
    }
}
