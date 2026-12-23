// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_mulAddF128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_mulAddF128.c
 */
@SuppressWarnings("unused")
public final class S_mulAddF128 {

    private S_mulAddF128() {}

    public static final int softfloat_mulAddF128_zero256 = alloc(32, 8);

    public static int softfloat_mulAddF128(long uiA64, long uiA0, long uiB64, long uiB0, long uiC64, long uiC0, int op, int ret_) {
        final int fp = enter(528);
        int signA = 0;
        int expA = 0;
        final int sigA = fp + 0;
        int signB = 0;
        int expB = 0;
        final int sigB = fp + 16;
        int signC = 0;
        int expC = 0;
        final int sigC = fp + 32;
        int signZ = 0;
        long magBits = 0;
        final int uiZ = fp + 48;
        final int normExpSig = fp + 64;
        int expZ = 0;
        final int sig256Z = fp + 88;
        final int sigZ = fp + 120;
        int shiftDist = 0;
        int expDiff = 0;
        final int x128 = fp + 136;
        final int sig256C = fp + 152;
        long sigZExtra = 0;
        long sig256Z0 = 0;
        final int uZ = fp + 184;
        L8: {
            L7: {
                L6: {
                    L5: {
                        L4: {
                            L3: {
                                L2: {
                                    L1: {
                                        signA = uiA64 >>> 63 != 0 ? 1 : 0;
                                        expA = (int) (uiA64 >>> 48) & 0x7FFF;
                                        st64(sigA + uint128.v64, uiA64 & 0xffffffffffffL);
                                        st64(sigA + uint128.v0, uiA0);
                                        signB = uiB64 >>> 63 != 0 ? 1 : 0;
                                        expB = (int) (uiB64 >>> 48) & 0x7FFF;
                                        st64(sigB + uint128.v64, uiB64 & 0xffffffffffffL);
                                        st64(sigB + uint128.v0, uiB0);
                                        signC = (uiC64 >>> 63 != 0 ? 1 : 0) ^ (op == Internals_h.softfloat_mulAdd_subC ? 1 : 0);
                                        expC = (int) (uiC64 >>> 48) & 0x7FFF;
                                        st64(sigC + uint128.v64, uiC64 & 0xffffffffffffL);
                                        st64(sigC + uint128.v0, uiC0);
                                        signZ = signA ^ signB ^ (op == Internals_h.softfloat_mulAdd_subProd ? 1 : 0);
                                        if (expA == 0x7FFF) {
                                            if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0 || expB == 0x7FFF && (ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                                break L4;
                                            }
                                            magBits = (long) expB | ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0);
                                            break L5;
                                        }
                                        if (expB == 0x7FFF) {
                                            if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                                break L4;
                                            }
                                            magBits = (long) expA | ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0);
                                            break L5;
                                        }
                                        if (expC == 0x7FFF) {
                                            if ((ld64(sigC + uint128.v64) | ld64(sigC + uint128.v0)) != 0) {
                                                st64(uiZ + uint128.v64, 0L);
                                                st64(uiZ + uint128.v0, 0L);
                                                break L6;
                                            }
                                            st64(uiZ + uint128.v64, uiC64);
                                            st64(uiZ + uint128.v0, uiC0);
                                            break L8;
                                        }
                                        if (expA == 0) {
                                            if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                                                break L7;
                                            }
                                            copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 200), exp32_sig128.SIZEOF);
                                            expA = ld32(normExpSig + exp32_sig128.exp);
                                            copy(sigA, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                                        }
                                        if (expB == 0) {
                                            if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) == 0) {
                                                break L7;
                                            }
                                            copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 224), exp32_sig128.SIZEOF);
                                            expB = ld32(normExpSig + exp32_sig128.exp);
                                            copy(sigB, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                                        }
                                        expZ = expA + expB - 0x3FFE;
                                        st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                                        st64(sigB + uint128.v64, ld64(sigB + uint128.v64) | 0x1000000000000L);
                                        copy(sigA, Primitives_h.softfloat_shortShiftLeft128(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), 8, fp + 248), uint128.SIZEOF);
                                        copy(sigB, Primitives_h.softfloat_shortShiftLeft128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), 15, fp + 264), uint128.SIZEOF);
                                        S_mul128To256M.softfloat_mul128To256M(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), sig256Z);
                                        st64(sigZ + uint128.v64, ld64(sig256Z + 24));
                                        st64(sigZ + uint128.v0, ld64(sig256Z + 16));
                                        shiftDist = 0;
                                        if ((ld64(sigZ + uint128.v64) & 0x100000000000000L) == 0) {
                                            expZ--;
                                            shiftDist = -1;
                                        }
                                        if (expC == 0) {
                                            if ((ld64(sigC + uint128.v64) | ld64(sigC + uint128.v0)) == 0) {
                                                shiftDist += 8;
                                                break L1;
                                            }
                                            copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigC + uint128.v64), ld64(sigC + uint128.v0), fp + 280), exp32_sig128.SIZEOF);
                                            expC = ld32(normExpSig + exp32_sig128.exp);
                                            copy(sigC, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                                        }
                                        st64(sigC + uint128.v64, ld64(sigC + uint128.v64) | 0x1000000000000L);
                                        copy(sigC, Primitives_h.softfloat_shortShiftLeft128(ld64(sigC + uint128.v64), ld64(sigC + uint128.v0), 8, fp + 304), uint128.SIZEOF);
                                        expDiff = expZ - expC;
                                        if (expDiff < 0) {
                                            expZ = expC;
                                            if (signZ == signC || expDiff < -1) {
                                                shiftDist -= expDiff;
                                                if (shiftDist != 0) {
                                                    copy(sigZ, S_shiftRightJam128.softfloat_shiftRightJam128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), shiftDist, fp + 320), uint128.SIZEOF);
                                                }
                                            } else {
                                                if (shiftDist == 0) {
                                                    copy(x128, Primitives_h.softfloat_shortShiftRight128(ld64(sig256Z + 8), ld64(sig256Z), 1, fp + 336), uint128.SIZEOF);
                                                    st64(sig256Z + 8, ld64(sigZ + uint128.v0) << 63 | ld64(x128 + uint128.v64));
                                                    st64(sig256Z, ld64(x128 + uint128.v0));
                                                    copy(sigZ, Primitives_h.softfloat_shortShiftRight128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), 1, fp + 352), uint128.SIZEOF);
                                                    st64(sig256Z + 24, ld64(sigZ + uint128.v64));
                                                    st64(sig256Z + 16, ld64(sigZ + uint128.v0));
                                                }
                                            }
                                        } else {
                                            if (shiftDist != 0) {
                                                S_add256M.softfloat_add256M(sig256Z, sig256Z, sig256Z);
                                            }
                                            if (expDiff == 0) {
                                                st64(sigZ + uint128.v64, ld64(sig256Z + 24));
                                                st64(sigZ + uint128.v0, ld64(sig256Z + 16));
                                            } else {
                                                st64(sig256C + 24, ld64(sigC + uint128.v64));
                                                st64(sig256C + 16, ld64(sigC + uint128.v0));
                                                st64(sig256C + 8, 0L);
                                                st64(sig256C, 0L);
                                                S_shiftRightJam256M.softfloat_shiftRightJam256M(sig256C, expDiff, sig256C);
                                            }
                                        }
                                        shiftDist = 8;
                                        if (signZ == signC) {
                                            if (expDiff <= 0) {
                                                copy(sigZ, Primitives_h.softfloat_add128(ld64(sigC + uint128.v64), ld64(sigC + uint128.v0), ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), fp + 368), uint128.SIZEOF);
                                            } else {
                                                S_add256M.softfloat_add256M(sig256Z, sig256C, sig256Z);
                                                st64(sigZ + uint128.v64, ld64(sig256Z + 24));
                                                st64(sigZ + uint128.v0, ld64(sig256Z + 16));
                                            }
                                            if ((ld64(sigZ + uint128.v64) & 0x200000000000000L) != 0) {
                                                expZ++;
                                                shiftDist = 9;
                                            }
                                        } else {
                                            if (expDiff < 0) {
                                                signZ = signC;
                                                if (expDiff < -1) {
                                                    copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigC + uint128.v64), ld64(sigC + uint128.v0), ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), fp + 384), uint128.SIZEOF);
                                                    sigZExtra = ld64(sig256Z + 8) | ld64(sig256Z);
                                                    if (sigZExtra != 0) {
                                                        copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), 0L, 1L, fp + 400), uint128.SIZEOF);
                                                    }
                                                    if ((ld64(sigZ + uint128.v64) & 0x100000000000000L) == 0) {
                                                        expZ--;
                                                        shiftDist = 7;
                                                    }
                                                    break L2;
                                                } else {
                                                    st64(sig256C + 24, ld64(sigC + uint128.v64));
                                                    st64(sig256C + 16, ld64(sigC + uint128.v0));
                                                    st64(sig256C + 8, 0L);
                                                    st64(sig256C, 0L);
                                                    S_sub256M.softfloat_sub256M(sig256C, sig256Z, sig256Z);
                                                }
                                            } else if (expDiff == 0) {
                                                copy(sigZ, Primitives_h.softfloat_sub128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), ld64(sigC + uint128.v64), ld64(sigC + uint128.v0), fp + 416), uint128.SIZEOF);
                                                if ((ld64(sigZ + uint128.v64) | ld64(sigZ + uint128.v0)) == 0 && ld64(sig256Z + 8) == 0 && ld64(sig256Z) == 0) {
                                                    st64(uiZ + uint128.v64, ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 48) + 0L);
                                                    st64(uiZ + uint128.v0, 0L);
                                                    break L8;
                                                }
                                                st64(sig256Z + 24, ld64(sigZ + uint128.v64));
                                                st64(sig256Z + 16, ld64(sigZ + uint128.v0));
                                                if ((ld64(sigZ + uint128.v64) & 0x8000000000000000L) != 0) {
                                                    signZ = signZ == 0 ? 1 : 0;
                                                    S_sub256M.softfloat_sub256M(softfloat_mulAddF128_zero256, sig256Z, sig256Z);
                                                }
                                            } else {
                                                S_sub256M.softfloat_sub256M(sig256Z, sig256C, sig256Z);
                                                if (1 < expDiff) {
                                                    st64(sigZ + uint128.v64, ld64(sig256Z + 24));
                                                    st64(sigZ + uint128.v0, ld64(sig256Z + 16));
                                                    if ((ld64(sigZ + uint128.v64) & 0x100000000000000L) == 0) {
                                                        expZ--;
                                                        shiftDist = 7;
                                                    }
                                                    break L1;
                                                }
                                            }
                                            st64(sigZ + uint128.v64, ld64(sig256Z + 24));
                                            st64(sigZ + uint128.v0, ld64(sig256Z + 16));
                                            sigZExtra = ld64(sig256Z + 8);
                                            sig256Z0 = ld64(sig256Z);
                                            if (ld64(sigZ + uint128.v64) != 0) {
                                                if (sig256Z0 != 0) {
                                                    sigZExtra |= 1L;
                                                }
                                            } else {
                                                expZ -= 64;
                                                st64(sigZ + uint128.v64, ld64(sigZ + uint128.v0));
                                                st64(sigZ + uint128.v0, sigZExtra);
                                                sigZExtra = sig256Z0;
                                                if (ld64(sigZ + uint128.v64) == 0) {
                                                    expZ -= 64;
                                                    st64(sigZ + uint128.v64, ld64(sigZ + uint128.v0));
                                                    st64(sigZ + uint128.v0, sigZExtra);
                                                    sigZExtra = 0L;
                                                    if (ld64(sigZ + uint128.v64) == 0) {
                                                        expZ -= 64;
                                                        st64(sigZ + uint128.v64, ld64(sigZ + uint128.v0));
                                                        st64(sigZ + uint128.v0, 0L);
                                                    }
                                                }
                                            }
                                            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(ld64(sigZ + uint128.v64));
                                            expZ += 7 - shiftDist;
                                            shiftDist = 15 - shiftDist;
                                            if (0 < shiftDist) {
                                                break L2;
                                            }
                                            if (shiftDist != 0) {
                                                shiftDist = -shiftDist;
                                                copy(sigZ, Primitives_h.softfloat_shortShiftLeft128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), shiftDist, fp + 432), uint128.SIZEOF);
                                                copy(x128, Primitives_h.softfloat_shortShiftLeft128(0L, sigZExtra, shiftDist, fp + 448), uint128.SIZEOF);
                                                st64(sigZ + uint128.v0, ld64(sigZ + uint128.v0) | ld64(x128 + uint128.v64));
                                                sigZExtra = ld64(x128 + uint128.v0);
                                            }
                                            break L3;
                                        }
                                    }
                                    sigZExtra = ld64(sig256Z + 8) | ld64(sig256Z);
                                }
                                sigZExtra = ld64(sigZ + uint128.v0) << 64 - shiftDist | (long) (sigZExtra != 0L ? 1 : 0);
                                copy(sigZ, Primitives_h.softfloat_shortShiftRight128(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), shiftDist, fp + 464), uint128.SIZEOF);
                            }
                            copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(signZ, expZ - 1, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, fp + 480), sw_float128_t.SIZEOF);
                            leave(fp + 528);
                            return ret_;
                        }
                        copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 496), uint128.SIZEOF);
                        break L6;
                    }
                    if (magBits != 0) {
                        st64(uiZ + uint128.v64, ((long) signZ << 63) + ((long) 0x7FFF << 48) + 0L);
                        st64(uiZ + uint128.v0, 0L);
                        if (expC != 0x7FFF) {
                            break L8;
                        }
                        if ((ld64(sigC + uint128.v64) | ld64(sigC + uint128.v0)) != 0) {
                            break L6;
                        }
                        if (signZ == signC) {
                            break L8;
                        }
                    }
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    st64(uiZ + uint128.v64, 0xffff800000000000L);
                    st64(uiZ + uint128.v0, 0L);
                }
                copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(ld64(uiZ + uint128.v64), ld64(uiZ + uint128.v0), uiC64, uiC0, fp + 512), uint128.SIZEOF);
                break L8;
            }
            st64(uiZ + uint128.v64, uiC64);
            st64(uiZ + uint128.v0, uiC0);
            if (((long) expC | ld64(sigC + uint128.v64) | ld64(sigC + uint128.v0)) == 0 && signZ != signC) {
                st64(uiZ + uint128.v64, ((long) (Softfloat_state.softfloat_roundingMode == Softfloat_h.softfloat_round_min ? 1 : 0) << 63) + (0L << 48) + 0L);
                st64(uiZ + uint128.v0, 0L);
            }
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 528);
        return ret_;
    }
}
