// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_propagateNaNF32UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_propagateNaNF32UI.c
 */
@SuppressWarnings("unused")
public final class S_propagateNaNF32UI {

    private S_propagateNaNF32UI() {}

    /**
     * | Interpreting 'uiA' and 'uiB' as the bit patterns of two 32-bit floating-
     * | point values, at least one of which is a NaN, returns the bit pattern of
     * | the combined NaN result.  If either 'uiA' or 'uiB' has the pattern of a
     * | signaling NaN, the invalid exception is raised.
     */
    public static int softfloat_propagateNaNF32UI(int uiA, int uiB) {
        int isSigNaNA = 0;
        int isSigNaNB = 0;
        int uiNonsigA = 0;
        int uiNonsigB = 0;
        int uiMagA = 0;
        int uiMagB = 0;
        L1: {
            isSigNaNA = (uiA & 0x7FC00000) == 0x7F800000 && (uiA & 0x003FFFFF) != 0 ? 1 : 0;
            isSigNaNB = (uiB & 0x7FC00000) == 0x7F800000 && (uiB & 0x003FFFFF) != 0 ? 1 : 0;
            // | Make NaNs non-signaling.
            uiNonsigA = uiA | 0x00400000;
            uiNonsigB = uiB | 0x00400000;
            if ((isSigNaNA | isSigNaNB) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                if (isSigNaNA != 0) {
                    if (isSigNaNB != 0) {
                        break L1;
                    }
                    return (~uiB & 0x7F800000) == 0 && (uiB & 0x007FFFFF) != 0 ? uiNonsigB : uiNonsigA;
                } else {
                    return (~uiA & 0x7F800000) == 0 && (uiA & 0x007FFFFF) != 0 ? uiNonsigA : uiNonsigB;
                }
            }
        }
        uiMagA = uiA & 0x7FFFFFFF;
        uiMagB = uiB & 0x7FFFFFFF;
        if (Integer.compareUnsigned(uiMagA, uiMagB) < 0) {
            return uiNonsigB;
        }
        if (Integer.compareUnsigned(uiMagB, uiMagA) < 0) {
            return uiNonsigA;
        }
        return Integer.compareUnsigned(uiNonsigA, uiNonsigB) < 0 ? uiNonsigA : uiNonsigB;
    }
}
