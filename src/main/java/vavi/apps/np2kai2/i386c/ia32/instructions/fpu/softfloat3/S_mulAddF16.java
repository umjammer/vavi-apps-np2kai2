// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mulAddF16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;
import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mulAddF16.c
 */
@SuppressWarnings("unused")
public final class S_mulAddF16 {

    private S_mulAddF16() {}

    public static int softfloat_mulAddF16(int uiA, int uiB, int uiC, int op, int ret_) {
        final int fp = enter(48);
        int signA = 0;
        int expA = 0;
        int sigA = 0;
        int signB = 0;
        int expB = 0;
        int sigB = 0;
        int signC = 0;
        int expC = 0;
        int sigC = 0;
        int signProd = 0;
        int magBits = 0;
        int uiZ = 0;
        final int normExpSig = fp + 0;
        int expProd = 0;
        int sigProd = 0;
        int signZ = 0;
        int expZ = 0;
        int sigZ = 0;
        int expDiff = 0;
        int sig32Z = 0;
        int sig32C = 0;
        int shiftDist = 0;
        final int uZ = fp + 8;
        L6: {
            L5: {
                L4: {
                    L3: {
                        L2: {
                            L1: {
                                signA = (uiA & 0xffff) >> 15;
                                expA = uiA >>> 10 & 0x1F;
                                sigA = uiA & 0x03FF;
                                signB = (uiB & 0xffff) >> 15;
                                expB = uiB >>> 10 & 0x1F;
                                sigB = uiB & 0x03FF;
                                signC = (uiC & 0xffff) >> 15 ^ (op == Internals_h.softfloat_mulAdd_subC ? 1 : 0);
                                expC = uiC >>> 10 & 0x1F;
                                sigC = uiC & 0x03FF;
                                signProd = signA ^ signB ^ (op == Internals_h.softfloat_mulAdd_subProd ? 1 : 0);
                                if (expA == 0x1F) {
                                    if (sigA != 0 || expB == 0x1F && sigB != 0) {
                                        break L2;
                                    }
                                    magBits = expB | sigB;
                                    break L3;
                                }
                                if (expB == 0x1F) {
                                    if (sigB != 0) {
                                        break L2;
                                    }
                                    magBits = expA | sigA;
                                    break L3;
                                }
                                if (expC == 0x1F) {
                                    if (sigC != 0) {
                                        uiZ = 0;
                                        break L4;
                                    }
                                    uiZ = uiC;
                                    break L6;
                                }
                                if (expA == 0) {
                                    if (sigA == 0) {
                                        break L5;
                                    }
                                    copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigA, fp + 12), exp8_sig16.SIZEOF);
                                    expA = ld32(normExpSig + exp8_sig16.exp);
                                    sigA = ld32(normExpSig + exp8_sig16.sig);
                                }
                                if (expB == 0) {
                                    if (sigB == 0) {
                                        break L5;
                                    }
                                    copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigB, fp + 20), exp8_sig16.SIZEOF);
                                    expB = ld32(normExpSig + exp8_sig16.exp);
                                    sigB = ld32(normExpSig + exp8_sig16.sig);
                                }
                                expProd = expA + expB - 0xE;
                                sigA = (sigA | 0x0400) << 4;
                                sigB = (sigB | 0x0400) << 4;
                                sigProd = sigA * sigB;
                                if (Integer.compareUnsigned(sigProd, 0x20000000) < 0) {
                                    expProd--;
                                    sigProd <<= 1;
                                }
                                signZ = signProd;
                                if (expC == 0) {
                                    if (sigC == 0) {
                                        expZ = expProd - 1;
                                        sigZ = sigProd >>> 15 | ((sigProd & 0x7FFF) != 0 ? 1 : 0);
                                        break L1;
                                    }
                                    copy(normExpSig, S_normSubnormalF16Sig.softfloat_normSubnormalF16Sig(sigC, fp + 28), exp8_sig16.SIZEOF);
                                    expC = ld32(normExpSig + exp8_sig16.exp);
                                    sigC = ld32(normExpSig + exp8_sig16.sig);
                                }
                                sigC = (sigC | 0x0400) << 3;
                                expDiff = expProd - expC;
                                if (signProd == signC) {
                                    if (expDiff <= 0) {
                                        expZ = expC;
                                        sigZ = sigC + Primitives_h.softfloat_shiftRightJam32(sigProd, 16 - expDiff);
                                    } else {
                                        expZ = expProd;
                                        sig32Z = sigProd + Primitives_h.softfloat_shiftRightJam32(sigC << 16, expDiff);
                                        sigZ = sig32Z >>> 16 | ((sig32Z & 0xFFFF) != 0 ? 1 : 0);
                                    }
                                    if (Integer.compareUnsigned(sigZ, 0x4000) < 0) {
                                        expZ--;
                                        sigZ <<= 1;
                                    }
                                } else {
                                    sig32C = sigC << 16;
                                    if (expDiff < 0) {
                                        signZ = signC;
                                        expZ = expC;
                                        sig32Z = sig32C - Primitives_h.softfloat_shiftRightJam32(sigProd, -expDiff);
                                    } else if (expDiff == 0) {
                                        expZ = expProd;
                                        sig32Z = sigProd - sig32C;
                                        if (sig32Z == 0) {
                                            uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 15) + (0 << 10) + 0;
                                            break L6;
                                        }
                                        if ((sig32Z & 0x80000000) != 0) {
                                            signZ = signZ == 0 ? 1 : 0;
                                            sig32Z = -sig32Z;
                                        }
                                    } else {
                                        expZ = expProd;
                                        sig32Z = sigProd - Primitives_h.softfloat_shiftRightJam32(sig32C, expDiff);
                                    }
                                    shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(sig32Z) - 1;
                                    expZ -= shiftDist;
                                    shiftDist -= 16;
                                    if (shiftDist < 0) {
                                        sigZ = sig32Z >>> -shiftDist | (sig32Z << (shiftDist & 31) != 0 ? 1 : 0);
                                    } else {
                                        sigZ = sig32Z << shiftDist;
                                    }
                                }
                            }
                            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(signZ, expZ, sigZ, fp + 36), sw_float16_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiA, uiB);
                        break L4;
                    }
                    if (magBits != 0) {
                        uiZ = (signProd << 15) + (0x1F << 10) + 0;
                        if (expC != 0x1F) {
                            break L6;
                        }
                        if (sigC != 0) {
                            break L4;
                        }
                        if (signProd == signC) {
                            break L6;
                        }
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ = 0xFE00;
                }
                uiZ = S_propagateNaNF16UI.softfloat_propagateNaNF16UI(uiZ, uiC);
                break L6;
            }
            uiZ = uiC;
            if ((expC | sigC) == 0 && signProd != signC) {
                uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 15) + (0 << 10) + 0;
            }
        }
        st16(uZ + ui16_f16.ui, uiZ & 0xffff);
        copy(ret_, uZ + ui16_f16.f, sw_float16_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
