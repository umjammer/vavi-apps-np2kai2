// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_mul.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_mul;
import vavi.apps.np2kai2.struct.exp32_sig64;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_mul.c
 */
@SuppressWarnings("unused")
public final class ExtF80_mul {

    private ExtF80_mul() {}

    public static int extF80_mul(int a, int b, int ret_) {
        final int fp = enter(192);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        long sigA = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        int expB = 0;
        long sigB = 0;
        int signZ = 0;
        long magBits = 0;
        final int normExpSig = fp + 32;
        int expZ = 0;
        final int sig128Z = fp + 48;
        final int uiZ = fp + 64;
        int uiZ64 = 0;
        long uiZ0 = 0;
        final int uZ = fp + 80;
        L4: {
            L3: {
                L2: {
                    L1: {
                        copy(uA + Anon_ExtF80_mul.f, a, sw_extFloat80_t.SIZEOF);
                        uiA64 = ldu16(uA + Anon_ExtF80_mul.s + sw_extFloat80_t.signExp);
                        uiA0 = ld64(uA + Anon_ExtF80_mul.s + sw_extFloat80_t.signif);
                        signA = (uiA64 & 0xffff) >> 15;
                        expA = uiA64 & 0x7FFF;
                        sigA = uiA0;
                        copy(uB + Anon_ExtF80_mul.f, b, sw_extFloat80_t.SIZEOF);
                        uiB64 = ldu16(uB + Anon_ExtF80_mul.s + sw_extFloat80_t.signExp);
                        uiB0 = ld64(uB + Anon_ExtF80_mul.s + sw_extFloat80_t.signif);
                        signB = (uiB64 & 0xffff) >> 15;
                        expB = uiB64 & 0x7FFF;
                        sigB = uiB0;
                        signZ = signA ^ signB;
                        if (expA == 0x7FFF) {
                            if ((sigA & 0x7fffffffffffffffL) != 0 || expB == 0x7FFF && (sigB & 0x7fffffffffffffffL) != 0) {
                                break L1;
                            }
                            magBits = (long) expB | sigB;
                            break L2;
                        }
                        if (expB == 0x7FFF) {
                            if ((sigB & 0x7fffffffffffffffL) != 0) {
                                break L1;
                            }
                            magBits = (long) expA | sigA;
                            break L2;
                        }
                        if (expA == 0) {
                            expA = 1;
                        }
                        if ((sigA & 0x8000000000000000L) == 0) {
                            if (sigA == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigA, fp + 96), exp32_sig64.SIZEOF);
                            expA += ld32(normExpSig + exp32_sig64.exp);
                            sigA = ld64(normExpSig + exp32_sig64.sig);
                        }
                        if (expB == 0) {
                            expB = 1;
                        }
                        if ((sigB & 0x8000000000000000L) == 0) {
                            if (sigB == 0) {
                                break L3;
                            }
                            copy(normExpSig, S_normSubnormalExtF80Sig.softfloat_normSubnormalExtF80Sig(sigB, fp + 112), exp32_sig64.SIZEOF);
                            expB += ld32(normExpSig + exp32_sig64.exp);
                            sigB = ld64(normExpSig + exp32_sig64.sig);
                        }
                        expZ = expA + expB - 0x3FFE;
                        copy(sig128Z, S_mul64To128.softfloat_mul64To128(sigA, sigB, fp + 128), uint128.SIZEOF);
                        if (Long.compareUnsigned(ld64(sig128Z + uint128.v64), 0x8000000000000000L) < 0) {
                            expZ--;
                            copy(sig128Z, Primitives_h.softfloat_add128(ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), fp + 144), uint128.SIZEOF);
                        }
                        copy(ret_, S_roundPackToExtF80.softfloat_roundPackToExtF80(signZ, expZ, ld64(sig128Z + uint128.v64), ld64(sig128Z + uint128.v0), Softfloat_state.extF80_roundingPrecision, fp + 160), sw_extFloat80_t.SIZEOF);
                        leave(fp + 192);
                        return ret_;
                    }
                    copy(uiZ, S_propagateNaNExtF80UI.softfloat_propagateNaNExtF80UI(uiA64, uiA0, uiB64, uiB0, fp + 176), uint128.SIZEOF);
                    uiZ64 = (int) ld64(uiZ + uint128.v64);
                    uiZ0 = ld64(uiZ + uint128.v0);
                    break L4;
                }
                if (magBits == 0) {
                    Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                    uiZ64 = 0xFFFF;
                    uiZ0 = 0xc000000000000000L;
                } else {
                    uiZ64 = signZ << 15 | 0x7FFF;
                    uiZ0 = 0x8000000000000000L;
                }
                break L4;
            }
            uiZ64 = signZ << 15 | 0;
            uiZ0 = 0L;
        }
        st16(uZ + Anon_ExtF80_mul.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_ExtF80_mul.s + sw_extFloat80_t.signif, uiZ0);
        copy(ret_, uZ + Anon_ExtF80_mul.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 192);
        return ret_;
    }
}
