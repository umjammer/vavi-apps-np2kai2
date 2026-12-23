// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_subMagsExtF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_S_subMagsExtF80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_subMagsExtF80.c
 */
@SuppressWarnings("unused")
public final class S_subMagsExtF80 {

    private S_subMagsExtF80() {}

    public static int softfloat_subMagsExtF80(int uiA64, long uiA0, int uiB64, long uiB0, int signZ, int ret_) {
        final int fp = enter(144);
        int expA = 0;
        long sigA = 0;
        int expB = 0;
        long sigB = 0;
        int expDiff = 0;
        int uiZ64 = 0;
        long uiZ0 = 0;
        int expZ = 0;
        long sigExtra = 0;
        final int sig128 = fp + 0;
        final int uiZ = fp + 16;
        final int uZ = fp + 32;
        L9: {
            L8: {
                L7: {
                    L6: {
                        L5: {
                            L4: {
                                L3: {
                                    L2: {
                                        L1: {
                                            expA = uiA64 & 0x7FFF;
                                            sigA = uiA0;
                                            expB = uiB64 & 0x7FFF;
                                            sigB = uiB0;
                                            expDiff = expA - expB;
                                            if (0 < expDiff) {
                                                break L4;
                                            }
                                            if (expDiff < 0) {
                                                break L1;
                                            }
                                            if (expA == 0x7FFF) {
                                                if (((sigA | sigB) & 0x7fffffffffffffffL) != 0) {
                                                    break L8;
                                                }
                                                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                                                uiZ64 = 0xFFFF;
                                                uiZ0 = 0xc000000000000000L;
                                                break L9;
                                            }
                                            expZ = expA;
                                            if (expZ == 0) {
                                                expZ = 1;
                                            }
                                            sigExtra = 0L;
                                            if (Long.compareUnsigned(sigB, sigA) < 0) {
                                                break L6;
                                            }
                                            if (Long.compareUnsigned(sigA, sigB) < 0) {
                                                break L3;
                                            }
                                            uiZ64 = (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 15 | 0;
                                            uiZ0 = 0L;
                                            break L9;
                                        }
                                        if (expB == 0x7FFF) {
                                            if ((sigB & 0x7fffffffffffffffL) != 0) {
                                                break L8;
                                            }
                                            uiZ64 = (signZ ^ 1) << 15 | 0x7FFF;
                                            uiZ0 = 0x8000000000000000L;
                                            break L9;
                                        }
                                        if (expA == 0) {
                                            expDiff++;
                                            sigExtra = 0L;
                                            if (expDiff == 0) {
                                                break L2;
                                            }
                                        }
                                        copy(sig128, S_shiftRightJam128.softfloat_shiftRightJam128(sigA, 0L, -expDiff, fp + 48), uint128.SIZEOF);
                                        sigA = ld64(sig128 + uint128.v64);
                                        sigExtra = ld64(sig128 + uint128.v0);
                                    }
                                    expZ = expB;
                                }
                                signZ = signZ == 0 ? 1 : 0;
                                copy(sig128, Primitives_h.softfloat_sub128(sigB, 0L, sigA, sigExtra, fp + 64), uint128.SIZEOF);
                                break L7;
                            }
                            if (expA == 0x7FFF) {
                                if ((sigA & 0x7fffffffffffffffL) != 0) {
                                    break L8;
                                }
                                uiZ64 = uiA64;
                                uiZ0 = uiA0;
                                break L9;
                            }
                            if (expB == 0) {
                                expDiff--;
                                sigExtra = 0L;
                                if (expDiff == 0) {
                                    break L5;
                                }
                            }
                            copy(sig128, S_shiftRightJam128.softfloat_shiftRightJam128(sigB, 0L, expDiff, fp + 80), uint128.SIZEOF);
                            sigB = ld64(sig128 + uint128.v64);
                            sigExtra = ld64(sig128 + uint128.v0);
                        }
                        expZ = expA;
                    }
                    copy(sig128, Primitives_h.softfloat_sub128(sigA, 0L, sigB, sigExtra, fp + 96), uint128.SIZEOF);
                }
                copy(ret_, S_normRoundPackToExtF80.softfloat_normRoundPackToExtF80(signZ, expZ, ld64(sig128 + uint128.v64), ld64(sig128 + uint128.v0), Softfloat_state.extF80_roundingPrecision, fp + 112), sw_extFloat80_t.SIZEOF);
                leave(fp + 144);
                return ret_;
            }
            copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, uiB64, uiB0, fp + 128), uint128.SIZEOF);
            uiZ64 = (int) ld64(uiZ + uint128.v64);
            uiZ0 = ld64(uiZ + uint128.v0);
        }
        st16(uZ + Anon_S_subMagsExtF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_S_subMagsExtF80.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_S_subMagsExtF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 144);
        return ret_;
    }
}
