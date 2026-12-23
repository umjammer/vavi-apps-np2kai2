// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_mul.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;
import vavi.apps.np2kai2.struct.uint128_extra;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_mul.c
 */
@SuppressWarnings("unused")
public final class F128_mul {

    private F128_mul() {}

    public static int f128_mul(int a, int b, int ret_) {
        final int fp = enter(336);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int expA = 0;
        final int sigA = fp + 16;
        final int uB = fp + 32;
        long uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        int expB = 0;
        final int sigB = fp + 48;
        int signZ = 0;
        long magBits = 0;
        final int normExpSig = fp + 64;
        int expZ = 0;
        final int sig256Z = fp + 88;
        long sigZExtra = 0;
        final int sigZ = fp + 120;
        final int sig128Extra = fp + 136;
        final int uiZ = fp + 160;
        final int uZ = fp + 176;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
                            uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
                            uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
                            signA = uiA64 >>> 63 != 0 ? 1 : 0;
                            expA = (int) (uiA64 >>> 48) & 0x7FFF;
                            st64(sigA + uint128.v64, uiA64 & 0xffffffffffffL);
                            st64(sigA + uint128.v0, uiA0);
                            copy(uB + ui128_f128.f, b, sw_float128_t.SIZEOF);
                            uiB64 = ld64(uB + ui128_f128.ui + uint128.v64);
                            uiB0 = ld64(uB + ui128_f128.ui + uint128.v0);
                            signB = uiB64 >>> 63 != 0 ? 1 : 0;
                            expB = (int) (uiB64 >>> 48) & 0x7FFF;
                            st64(sigB + uint128.v64, uiB64 & 0xffffffffffffL);
                            st64(sigB + uint128.v0, uiB0);
                            signZ = signA ^ signB;
                            if (expA == 0x7FFF) {
                                if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) != 0 || expB == 0x7FFF && (ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                    break L1;
                                }
                                magBits = (long) expB | ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0);
                                break L2;
                            }
                            if (expB == 0x7FFF) {
                                if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) != 0) {
                                    break L1;
                                }
                                magBits = (long) expA | ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0);
                                break L2;
                            }
                            if (expA == 0) {
                                if ((ld64(sigA + uint128.v64) | ld64(sigA + uint128.v0)) == 0) {
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 192), exp32_sig128.SIZEOF);
                                expA = ld32(normExpSig + exp32_sig128.exp);
                                copy(sigA, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                            }
                            if (expB == 0) {
                                if ((ld64(sigB + uint128.v64) | ld64(sigB + uint128.v0)) == 0) {
                                    break L3;
                                }
                                copy(normExpSig, S_normSubnormalF128Sig.softfloat_normSubnormalF128Sig(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), fp + 216), exp32_sig128.SIZEOF);
                                expB = ld32(normExpSig + exp32_sig128.exp);
                                copy(sigB, normExpSig + exp32_sig128.sig, uint128.SIZEOF);
                            }
                            expZ = expA + expB - 0x4000;
                            st64(sigA + uint128.v64, ld64(sigA + uint128.v64) | 0x1000000000000L);
                            copy(sigB, Primitives_h.softfloat_shortShiftLeft128(ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), 16, fp + 240), uint128.SIZEOF);
                            S_mul128To256M.softfloat_mul128To256M(ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), ld64(sigB + uint128.v64), ld64(sigB + uint128.v0), sig256Z);
                            sigZExtra = ld64(sig256Z + 8) | (long) (ld64(sig256Z) != 0L ? 1 : 0);
                            copy(sigZ, Primitives_h.softfloat_add128(ld64(sig256Z + 24), ld64(sig256Z + 16), ld64(sigA + uint128.v64), ld64(sigA + uint128.v0), fp + 256), uint128.SIZEOF);
                            if (Long.compareUnsigned(0x2000000000000L, ld64(sigZ + uint128.v64)) <= 0) {
                                expZ++;
                                copy(sig128Extra, Primitives_h.softfloat_shortShiftRightJam128Extra(ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, 1, fp + 272), uint128_extra.SIZEOF);
                                copy(sigZ, sig128Extra + uint128_extra.v, uint128.SIZEOF);
                                sigZExtra = ld64(sig128Extra + uint128_extra.extra);
                            }
                            copy(ret_, S_roundPackToF128.softfloat_roundPackToF128(signZ, expZ, ld64(sigZ + uint128.v64), ld64(sigZ + uint128.v0), sigZExtra, fp + 296), sw_float128_t.SIZEOF);
                            leave(fp + 336);
                            return ret_;
                        }
                        copy(uiZ, S_propagateNaNF128UI.softfloat_propagateNaNF128UI(uiA64, uiA0, uiB64, uiB0, fp + 312), uint128.SIZEOF);
                        break L5;
                    }
                    if (magBits == 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        st64(uiZ + uint128.v64, 0xffff800000000000L);
                        st64(uiZ + uint128.v0, 0L);
                        break L5;
                    }
                    st64(uiZ + uint128.v64, ((long) signZ << 63) + ((long) 0x7FFF << 48) + 0L);
                    break L4;
                }
                st64(uiZ + uint128.v64, ((long) signZ << 63) + (0L << 48) + 0L);
            }
            st64(uiZ + uint128.v0, 0L);
        }
        copy(uZ + ui128_f128.ui, uiZ, uint128.SIZEOF);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 336);
        return ret_;
    }
}
