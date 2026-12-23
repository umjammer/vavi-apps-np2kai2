// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mulAddF32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mulAddF32.c
 */
@SuppressWarnings("unused")
public final class S_mulAddF32 {

    private S_mulAddF32() {}

    public static int softfloat_mulAddF32(int uiA, int uiB, int uiC, int op, int ret_) {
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
        long sigProd = 0;
        int signZ = 0;
        int expZ = 0;
        int sigZ = 0;
        int expDiff = 0;
        long sig64Z = 0;
        long sig64C = 0;
        int shiftDist = 0;
        final int uZ = fp + 8;
        L6: {
            L5: {
                L4: {
                    L3: {
                        L2: {
                            L1: {
                                signA = uiA >>> 31;
                                expA = uiA >>> 23 & 0xFF;
                                sigA = uiA & 0x007FFFFF;
                                signB = uiB >>> 31;
                                expB = uiB >>> 23 & 0xFF;
                                sigB = uiB & 0x007FFFFF;
                                signC = uiC >>> 31 ^ (op == Internals_h.softfloat_mulAdd_subC ? 1 : 0);
                                expC = uiC >>> 23 & 0xFF;
                                sigC = uiC & 0x007FFFFF;
                                signProd = signA ^ signB ^ (op == Internals_h.softfloat_mulAdd_subProd ? 1 : 0);
                                if (expA == 0xFF) {
                                    if (sigA != 0 || expB == 0xFF && sigB != 0) {
                                        break L2;
                                    }
                                    magBits = expB | sigB;
                                    break L3;
                                }
                                if (expB == 0xFF) {
                                    if (sigB != 0) {
                                        break L2;
                                    }
                                    magBits = expA | sigA;
                                    break L3;
                                }
                                if (expC == 0xFF) {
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
                                    copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigA, fp + 12), exp16_sig32.SIZEOF);
                                    expA = ld32(normExpSig + exp16_sig32.exp);
                                    sigA = ld32(normExpSig + exp16_sig32.sig);
                                }
                                if (expB == 0) {
                                    if (sigB == 0) {
                                        break L5;
                                    }
                                    copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigB, fp + 20), exp16_sig32.SIZEOF);
                                    expB = ld32(normExpSig + exp16_sig32.exp);
                                    sigB = ld32(normExpSig + exp16_sig32.sig);
                                }
                                expProd = expA + expB - 0x7E;
                                sigA = (sigA | 0x00800000) << 7;
                                sigB = (sigB | 0x00800000) << 7;
                                sigProd = (sigA & 0xffffffffL) * (sigB & 0xffffffffL);
                                if (Long.compareUnsigned(sigProd, 0x2000000000000000L) < 0) {
                                    expProd--;
                                    sigProd <<= 1;
                                }
                                signZ = signProd;
                                if (expC == 0) {
                                    if (sigC == 0) {
                                        expZ = expProd - 1;
                                        sigZ = (int) Primitives_h.softfloat_shortShiftRightJam64(sigProd, 31);
                                        break L1;
                                    }
                                    copy(normExpSig, S_normSubnormalF32Sig.softfloat_normSubnormalF32Sig(sigC, fp + 28), exp16_sig32.SIZEOF);
                                    expC = ld32(normExpSig + exp16_sig32.exp);
                                    sigC = ld32(normExpSig + exp16_sig32.sig);
                                }
                                sigC = (sigC | 0x00800000) << 6;
                                expDiff = expProd - expC;
                                if (signProd == signC) {
                                    if (expDiff <= 0) {
                                        expZ = expC;
                                        sigZ = (int) ((sigC & 0xffffffffL) + Primitives_h.softfloat_shiftRightJam64(sigProd, 32 - expDiff));
                                    } else {
                                        expZ = expProd;
                                        sig64Z = sigProd + Primitives_h.softfloat_shiftRightJam64((sigC & 0xffffffffL) << 32, expDiff);
                                        sigZ = (int) Primitives_h.softfloat_shortShiftRightJam64(sig64Z, 32);
                                    }
                                    if (Integer.compareUnsigned(sigZ, 0x40000000) < 0) {
                                        expZ--;
                                        sigZ <<= 1;
                                    }
                                } else {
                                    sig64C = (sigC & 0xffffffffL) << 32;
                                    if (expDiff < 0) {
                                        signZ = signC;
                                        expZ = expC;
                                        sig64Z = sig64C - Primitives_h.softfloat_shiftRightJam64(sigProd, -expDiff);
                                    } else if (expDiff == 0) {
                                        expZ = expProd;
                                        sig64Z = sigProd - sig64C;
                                        if (sig64Z == 0) {
                                            uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 31) + (0 << 23) + 0;
                                            break L6;
                                        }
                                        if ((sig64Z & 0x8000000000000000L) != 0) {
                                            signZ = signZ == 0 ? 1 : 0;
                                            sig64Z = -sig64Z;
                                        }
                                    } else {
                                        expZ = expProd;
                                        sig64Z = sigProd - Primitives_h.softfloat_shiftRightJam64(sig64C, expDiff);
                                    }
                                    shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig64Z) - 1;
                                    expZ -= shiftDist;
                                    shiftDist -= 32;
                                    if (shiftDist < 0) {
                                        sigZ = (int) Primitives_h.softfloat_shortShiftRightJam64(sig64Z, -shiftDist);
                                    } else {
                                        sigZ = (int) sig64Z << shiftDist;
                                    }
                                }
                            }
                            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(signZ, expZ, sigZ, fp + 36), sw_float32_t.SIZEOF);
                            leave(fp + 48);
                            return ret_;
                        }
                        uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, uiB);
                        break L4;
                    }
                    if (magBits != 0) {
                        uiZ = (signProd << 31) + (0xFF << 23) + 0;
                        if (expC != 0xFF) {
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
                    uiZ = 0xFFC00000;
                }
                uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiZ, uiC);
                break L6;
            }
            uiZ = uiC;
            if ((expC | sigC) == 0 && signProd != signC) {
                uiZ = ((Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 31) + (0 << 23) + 0;
            }
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
