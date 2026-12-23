// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_addMagsExtF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_S_addMagsExtF80;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint64_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_addMagsExtF80.c
 */
@SuppressWarnings("unused")
public final class S_addMagsExtF80 {

    private S_addMagsExtF80() {}

    public static int softfloat_addMagsExtF80(int uiA64, long uiA0, int uiB64, long uiB0, int signZ, int ret_) {
        final int fp = enter(160);
        int expA = 0;
        long sigA = 0;
        int expB = 0;
        long sigB = 0;
        int expDiff = 0;
        int uiZ64 = 0;
        long uiZ0 = 0;
        long sigZ = 0;
        long sigZExtra = 0;
        final int normExpSig = fp + 0;
        int expZ = 0;
        final int sig64Extra = fp + 16;
        final int uiZ = fp + 32;
        final int uZ = fp + 48;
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
                            if (expDiff == 0) {
                                if (expA == 0x7FFF) {
                                    if (((sigA | sigB) & 0x7fffffffffffffffL) != 0) {
                                        break L4;
                                    }
                                    uiZ64 = uiA64;
                                    uiZ0 = uiA0;
                                    break L5;
                                }
                                sigZ = sigA + sigB;
                                sigZExtra = 0L;
                                if (expA == 0) {
                                    copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigZ, fp + 64), exp32_sig64.SIZEOF);
                                    expZ = ld32(normExpSig + exp32_sig64.exp) + 1;
                                    sigZ = ld64(normExpSig + exp32_sig64.sig);
                                    break L3;
                                }
                                expZ = expA;
                                break L2;
                            }
                            if (expDiff < 0) {
                                if (expB == 0x7FFF) {
                                    if ((sigB & 0x7fffffffffffffffL) != 0) {
                                        break L4;
                                    }
                                    uiZ64 = signZ << 15 | 0x7FFF;
                                    uiZ0 = uiB0;
                                    break L5;
                                }
                                expZ = expB;
                                if (expA == 0) {
                                    expDiff++;
                                    sigZExtra = 0L;
                                    if (expDiff == 0) {
                                        break L1;
                                    }
                                }
                                copy(sig64Extra, Primitives_h.softfloat_shiftRightJam64Extra(sigA, 0L, -expDiff, fp + 80), uint64_extra.SIZEOF);
                                sigA = ld64(sig64Extra + uint64_extra.v);
                                sigZExtra = ld64(sig64Extra + uint64_extra.extra);
                            } else {
                                if (expA == 0x7FFF) {
                                    if ((sigA & 0x7fffffffffffffffL) != 0) {
                                        break L4;
                                    }
                                    uiZ64 = uiA64;
                                    uiZ0 = uiA0;
                                    break L5;
                                }
                                expZ = expA;
                                if (expB == 0) {
                                    expDiff--;
                                    sigZExtra = 0L;
                                    if (expDiff == 0) {
                                        break L1;
                                    }
                                }
                                copy(sig64Extra, Primitives_h.softfloat_shiftRightJam64Extra(sigB, 0L, expDiff, fp + 96), uint64_extra.SIZEOF);
                                sigB = ld64(sig64Extra + uint64_extra.v);
                                sigZExtra = ld64(sig64Extra + uint64_extra.extra);
                            }
                        }
                        sigZ = sigA + sigB;
                        if ((sigZ & 0x8000000000000000L) != 0) {
                            break L3;
                        }
                    }
                    copy(sig64Extra, Primitives_h.softfloat_shortShiftRightJam64Extra(sigZ, sigZExtra, 1, fp + 112), uint64_extra.SIZEOF);
                    sigZ = ld64(sig64Extra + uint64_extra.v) | 0x8000000000000000L;
                    sigZExtra = ld64(sig64Extra + uint64_extra.extra);
                    expZ++;
                }
                copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(signZ, expZ, sigZ, sigZExtra, Softfloat_state.extF80_roundingPrecision, fp + 128), sw_extFloat80_t.SIZEOF);
                leave(fp + 160);
                return ret_;
            }
            copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, uiB64, uiB0, fp + 144), uint128.SIZEOF);
            uiZ64 = (int) ld64(uiZ + uint128.v64);
            uiZ0 = ld64(uiZ + uint128.v0);
        }
        st16(uZ + Anon_S_addMagsExtF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_S_addMagsExtF80.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_S_addMagsExtF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 160);
        return ret_;
    }
}
