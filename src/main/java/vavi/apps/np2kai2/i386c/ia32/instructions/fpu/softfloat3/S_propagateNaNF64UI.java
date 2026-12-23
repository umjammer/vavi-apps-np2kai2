// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_propagateNaNF64UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_propagateNaNF64UI.c
 */
@SuppressWarnings("unused")
public final class S_propagateNaNF64UI {

    private S_propagateNaNF64UI() {}

    /**
     * | Interpreting 'uiA' and 'uiB' as the bit patterns of two 64-bit floating-
     * | point values, at least one of which is a NaN, returns the bit pattern of
     * | the combined NaN result.  If either 'uiA' or 'uiB' has the pattern of a
     * | signaling NaN, the invalid exception is raised.
     */
    public static long softfloat_propagateNaNF64UI(long uiA, long uiB) {
        int isSigNaNA = 0;
        int isSigNaNB = 0;
        long uiNonsigA = 0;
        long uiNonsigB = 0;
        long uiMagA = 0;
        long uiMagB = 0;
        L1: {
            isSigNaNA = (uiA & 0x7ff8000000000000L) == 0x7ff0000000000000L && (uiA & 0x7ffffffffffffL) != 0 ? 1 : 0;
            isSigNaNB = (uiB & 0x7ff8000000000000L) == 0x7ff0000000000000L && (uiB & 0x7ffffffffffffL) != 0 ? 1 : 0;
            // | Make NaNs non-signaling.
            uiNonsigA = uiA | 0x8000000000000L;
            uiNonsigB = uiB | 0x8000000000000L;
            if ((isSigNaNA | isSigNaNB) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                if (isSigNaNA != 0) {
                    if (isSigNaNB != 0) {
                        break L1;
                    }
                    return (~uiB & 0x7ff0000000000000L) == 0L && (uiB & 0xfffffffffffffL) != 0 ? uiNonsigB : uiNonsigA;
                } else {
                    return (~uiA & 0x7ff0000000000000L) == 0L && (uiA & 0xfffffffffffffL) != 0 ? uiNonsigA : uiNonsigB;
                }
            }
        }
        uiMagA = uiA & 0x7fffffffffffffffL;
        uiMagB = uiB & 0x7fffffffffffffffL;
        if (Long.compareUnsigned(uiMagA, uiMagB) < 0) {
            return uiNonsigB;
        }
        if (Long.compareUnsigned(uiMagB, uiMagA) < 0) {
            return uiNonsigA;
        }
        return Long.compareUnsigned(uiNonsigA, uiNonsigB) < 0 ? uiNonsigA : uiNonsigB;
    }
}
