// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mulAddF64.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig64;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.struct.ui64_f64;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mulAddF64.c
 */
@SuppressWarnings("unused")
public final class S_mulAddF64 {

    private S_mulAddF64() {}

    public static int softfloat_mulAddF64(long uiA, long uiB, long uiC, int op, int ret_) {
        final int fp = enter(256);
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        int signB = 0;
        int expB = 0;
        long sigB = 0;
        int signC = 0;
        int expC = 0;
        long sigC = 0;
        int signZ = 0;
        long magBits = 0;
        long uiZ = 0;
        final int normExpSig = fp + 0;
        int expZ = 0;
        final int sig128Z = fp + 16;
        long sigZ = 0;
        int expDiff = 0;
        final int sig128C = fp + 32;
        int shiftDist = 0;
        final int uZ = fp + 48;
        L6: {
            L5: {
                L4: {
                    L3: {
                        L2: {
                            L1: {
                                signA = uiA >>> 63 != 0 ? 1 : 0;
                                expA = (int) (uiA >>> 52) & 0x7FF;
                                sigA = uiA & 0xfffffffffffffL;
                                signB = uiB >>> 63 != 0 ? 1 : 0;
                                expB = (int) (uiB >>> 52) & 0x7FF;
                                sigB = uiB & 0xfffffffffffffL;
                                signC = (uiC >>> 63 != 0 ? 1 : 0) ^ (op == Internals_h.softfloat_mulAdd_subC ? 1 : 0);
                                expC = (int) (uiC >>> 52) & 0x7FF;
                                sigC = uiC & 0xfffffffffffffL;
                                signZ = signA ^ signB ^ (op == Internals_h.softfloat_mulAdd_subProd ? 1 : 0);
                                if (expA == 0x7FF) {
                                    if (sigA != 0 || expB == 0x7FF && sigB != 0) {
                                        break L2;
                                    }
                                    magBits = (long) expB | sigB;
                                    break L3;
                                }
                                if (expB == 0x7FF) {
                                    if (sigB != 0) {
                                        break L2;
                                    }
                                    magBits = (long) expA | sigA;
                                    break L3;
                                }
                                if (expC == 0x7FF) {
                                    if (sigC != 0) {
                                        uiZ = 0L;
                                        break L4;
                                    }
                                    uiZ = uiC;
                                    break L6;
                                }
                                if (expA == 0) {
                                    if (sigA == 0) {
                                        break L5;
                                    }
                                    copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigA, fp + 56), exp16_sig64.SIZEOF);
                                    expA = ld32(normExpSig + exp16_sig64.exp);
                                    sigA = ld64(normExpSig + exp16_sig64.sig);
                                }
                                if (expB == 0) {
                                    if (sigB == 0) {
                                        break L5;
                                    }
                                    copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigB, fp + 72), exp16_sig64.SIZEOF);
                                    expB = ld32(normExpSig + exp16_sig64.exp);
                                    sigB = ld64(normExpSig + exp16_sig64.sig);
                                }
                                expZ = expA + expB - 0x3FE;
                                sigA = (sigA | 0x10000000000000L) << 10;
                                sigB = (sigB | 0x10000000000000L) << 10;
                                copy(sig128Z, S_mul64To128.softfloat_mul64To128(sigA, sigB, fp + 88), uint128.SIZEOF);
                                if (Long.compareUnsigned(ld64(sig128Z + uint128.v64), 0x2000000000000000L) < 0) {
                                    expZ--;
                                    copy(sig128Z, Primitives_h.softfloat_add128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), fp + 104), uint128.SIZEOF);
                                }
                                if (expC == 0) {
                                    if (sigC == 0) {
                                        expZ--;
                                        sigZ = ld64(sig128Z + uint128.v64) << 1 | (long) (ld64(sig128Z + uint128.v0) != 0L ? 1 : 0);
                                        break L1;
                                    }
                                    copy(normExpSig, S_normSubnormalF64Sig.softfloat_normSubnormalF64Sig(sigC, fp + 120), exp16_sig64.SIZEOF);
                                    expC = ld32(normExpSig + exp16_sig64.exp);
                                    sigC = ld64(normExpSig + exp16_sig64.sig);
                                }
                                sigC = (sigC | 0x10000000000000L) << 9;
                                expDiff = expZ - expC;
                                if (expDiff < 0) {
                                    expZ = expC;
                                    if (signZ == signC || expDiff < -1) {
                                        st64(sig128Z + uint128.v64, Primitives_h.softfloat_shiftRightJam64(ld64(sig128Z + uint128.v64), -expDiff));
                                    } else {
                                        copy(sig128Z, Primitives_h.softfloat_shortShiftRightJam128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), 1, fp + 136), uint128.SIZEOF);
                                    }
                                } else if (expDiff != 0) {
                                    copy(sig128C, S_shiftRightJam128.softfloat_shiftRightJam128(sigC, 0L, expDiff, fp + 152), uint128.SIZEOF);
                                }
                                if (signZ == signC) {
                                    if (expDiff <= 0) {
                                        sigZ = sigC + ld64(sig128Z + uint128.v64) | (long) (ld64(sig128Z + uint128.v0) != 0L ? 1 : 0);
                                    } else {
                                        copy(sig128Z, Primitives_h.softfloat_add128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), ld64(sig128C + uint128.v64), ld64(sig128C + uint128.v0), fp + 168), uint128.SIZEOF);
                                        sigZ = ld64(sig128Z + uint128.v64) | (long) (ld64(sig128Z + uint128.v0) != 0L ? 1 : 0);
                                    }
                                    if (Long.compareUnsigned(sigZ, 0x4000000000000000L) < 0) {
                                        expZ--;
                                        sigZ <<= 1;
                                    }
                                } else {
                                    if (expDiff < 0) {
                                        signZ = signC;
                                        copy(sig128Z, Primitives_h.softfloat_sub128(sigC, 0L, ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), fp + 184), uint128.SIZEOF);
                                    } else if (expDiff == 0) {
                                        st64(sig128Z + uint128.v64, ld64(sig128Z + uint128.v64) - sigC);
                                        if ((ld64(sig128Z + uint128.v64) | ld64(sig128Z + uint128.v0)) == 0) {
                                            uiZ = ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 52) + 0L;
                                            break L6;
                                        }
                                        if ((ld64(sig128Z + uint128.v64) & 0x8000000000000000L) != 0) {
                                            signZ = signZ == 0 ? 1 : 0;
                                            copy(sig128Z, Primitives_h.softfloat_sub128(0L, 0L, ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), fp + 200), uint128.SIZEOF);
                                        }
                                    } else {
                                        copy(sig128Z, Primitives_h.softfloat_sub128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), ld64(sig128C + uint128.v64), ld64(sig128C + uint128.v0), fp + 216), uint128.SIZEOF);
                                    }
                                    if (ld64(sig128Z + uint128.v64) == 0) {
                                        expZ -= 64;
                                        st64(sig128Z + uint128.v64, ld64(sig128Z + uint128.v0));
                                        st64(sig128Z + uint128.v0, 0L);
                                    }
                                    shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(ld64(sig128Z + uint128.v64)) - 1;
                                    expZ -= shiftDist;
                                    if (shiftDist < 0) {
                                        sigZ = Primitives_h.softfloat_shortShiftRightJam64(ld64(sig128Z + uint128.v64), -shiftDist);
                                    } else {
                                        copy(sig128Z, Primitives_h.softfloat_shortShiftLeft128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), shiftDist, fp + 232), uint128.SIZEOF);
                                        sigZ = ld64(sig128Z + uint128.v64);
                                    }
                                    sigZ |= (long) (ld64(sig128Z + uint128.v0) != 0L ? 1 : 0);
                                }
                            }
                            copy(ret_, S_roundPackToF64.softfloat_roundPackToF64(signZ, expZ, sigZ, fp + 248), sw_float64_t.SIZEOF);
                            leave(fp + 256);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiA, uiB);
                        break L4;
                    }
                    if (magBits != 0) {
                        uiZ = ((long) signZ << 63) + ((long) 0x7FF << 52) + 0L;
                        if (expC != 0x7FF) {
                            break L6;
                        }
                        if (sigC != 0) {
                            break L4;
                        }
                        if (signZ == signC) {
                            break L6;
                        }
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xfff8000000000000L;
                }
                uiZ = S_propagateNaNF64UI.softfloat_propagateNaNF64UI(uiZ, uiC);
                break L6;
            }
            uiZ = uiC;
            if (((long) expC | sigC) == 0 && signZ != signC) {
                uiZ = ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 52) + 0L;
            }
        }
        st64(uZ + ui64_f64.ui, uiZ);
        copy(ret_, uZ + ui64_f64.f, sw_float64_t.SIZEOF);
        leave(fp + 256);
        return ret_;
    }
}
