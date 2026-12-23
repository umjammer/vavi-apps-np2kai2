// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_addMagsF32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_addMagsF32.c
 */
@SuppressWarnings("unused")
public final class S_addMagsF32 {

    private S_addMagsF32() {}

    public static int softfloat_addMagsF32(int uiA, int uiB, int ret_) {
        final int fp = enter(16);
        int expA = 0;
        int sigA = 0;
        int expB = 0;
        int sigB = 0;
        int expDiff = 0;
        int uiZ = 0;
        int signZ = 0;
        int expZ = 0;
        int sigZ = 0;
        final int uZ = fp + 0;
        L2: {
            L1: {
                expA = uiA >>> 23 & 0xFF;
                sigA = uiA & 0x007FFFFF;
                expB = uiB >>> 23 & 0xFF;
                sigB = uiB & 0x007FFFFF;
                expDiff = expA - expB;
                if (expDiff == 0) {
                    if (expA == 0) {
                        uiZ = uiA + sigB;
                        break L2;
                    }
                    if (expA == 0xFF) {
                        if ((sigA | sigB) != 0) {
                            break L1;
                        }
                        uiZ = uiA;
                        break L2;
                    }
                    signZ = uiA >>> 31;
                    expZ = expA;
                    sigZ = 0x01000000 + sigA + sigB;
                    if ((sigZ & 1) == 0 && expZ < 0xFE) {
                        uiZ = (signZ << 31) + (expZ << 23) + (sigZ >>> 1);
                        break L2;
                    }
                    sigZ <<= 6;
                } else {
                    signZ = uiA >>> 31;
                    sigA <<= 6;
                    sigB <<= 6;
                    if (expDiff < 0) {
                        if (expB == 0xFF) {
                            if (sigB != 0) {
                                break L1;
                            }
                            uiZ = (signZ << 31) + (0xFF << 23) + 0;
                            break L2;
                        }
                        expZ = expB;
                        sigA += expA != 0 ? 0x20000000 : sigA;
                        sigA = Primitives_h.softfloat_shiftRightJam32(sigA, -expDiff);
                    } else {
                        if (expA == 0xFF) {
                            if (sigA != 0) {
                                break L1;
                            }
                            uiZ = uiA;
                            break L2;
                        }
                        expZ = expA;
                        sigB += expB != 0 ? 0x20000000 : sigB;
                        sigB = Primitives_h.softfloat_shiftRightJam32(sigB, expDiff);
                    }
                    sigZ = 0x20000000 + sigA + sigB;
                    if (Integer.compareUnsigned(sigZ, 0x40000000) < 0) {
                        expZ--;
                        sigZ <<= 1;
                    }
                }
                copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(signZ, expZ, sigZ, fp + 4), sw_float32_t.SIZEOF);
                leave(fp + 16);
                return ret_;
            }
            uiZ = S_propagateNaNF32UI.softfloat_propagateNaNF32UI(uiA, uiB);
        }
        st32(uZ + ui32_f32.ui, uiZ);
        copy(ret_, uZ + ui32_f32.f, sw_float32_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
