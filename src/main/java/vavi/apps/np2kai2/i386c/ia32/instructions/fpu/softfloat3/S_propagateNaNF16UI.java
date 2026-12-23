// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_propagateNaNF16UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_propagateNaNF16UI.c
 */
@SuppressWarnings("unused")
public final class S_propagateNaNF16UI {

    private S_propagateNaNF16UI() {}

    /**
     * | Interpreting 'uiA' and 'uiB' as the bit patterns of two 16-bit floating-
     * | point values, at least one of which is a NaN, returns the bit pattern of
     * | the combined NaN result.  If either 'uiA' or 'uiB' has the pattern of a
     * | signaling NaN, the invalid exception is raised.
     */
    public static int softfloat_propagateNaNF16UI(int uiA, int uiB) {
        int isSigNaNA = 0;
        int isSigNaNB = 0;
        int uiNonsigA = 0;
        int uiNonsigB = 0;
        int uiMagA = 0;
        int uiMagB = 0;
        L1: {
            isSigNaNA = (uiA & 0x7E00) == 0x7C00 && (uiA & 0x01FF) != 0 ? 1 : 0;
            isSigNaNB = (uiB & 0x7E00) == 0x7C00 && (uiB & 0x01FF) != 0 ? 1 : 0;
            // | Make NaNs non-signaling.
            uiNonsigA = uiA | 0x0200;
            uiNonsigB = uiB | 0x0200;
            if ((isSigNaNA | isSigNaNB) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                if (isSigNaNA != 0) {
                    if (isSigNaNB != 0) {
                        break L1;
                    }
                    return (~uiB & 0x7C00) == 0 && (uiB & 0x03FF) != 0 ? uiNonsigB : uiNonsigA;
                } else {
                    return (~uiA & 0x7C00) == 0 && (uiA & 0x03FF) != 0 ? uiNonsigA : uiNonsigB;
                }
            }
        }
        uiMagA = uiA & 0x7FFF;
        uiMagB = uiB & 0x7FFF;
        if (Integer.compareUnsigned(uiMagA, uiMagB) < 0) {
            return uiNonsigB;
        }
        if (Integer.compareUnsigned(uiMagB, uiMagA) < 0) {
            return uiNonsigA;
        }
        return Integer.compareUnsigned(uiNonsigA, uiNonsigB) < 0 ? uiNonsigA : uiNonsigB;
    }
}
