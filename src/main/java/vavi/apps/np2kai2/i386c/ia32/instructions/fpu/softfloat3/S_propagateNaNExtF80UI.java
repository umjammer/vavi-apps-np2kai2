// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_propagateNaNExtF80UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_propagateNaNExtF80UI.c
 */
@SuppressWarnings("unused")
public final class S_propagateNaNExtF80UI {

    private S_propagateNaNExtF80UI() {}

    /**
     * | Interpreting the unsigned integer formed from concatenating 'uiA64' and
     * | 'uiA0' as an 80-bit extended floating-point value, and likewise interpreting
     * | the unsigned integer formed from concatenating 'uiB64' and 'uiB0' as another
     * | 80-bit extended floating-point value, and assuming at least on of these
     * | floating-point values is a NaN, returns the bit pattern of the combined NaN
     * | result.  If either original floating-point value is a signaling NaN, the
     * | invalid exception is raised.
     */
    public static int softfloat_propagateNaNExtF80UI(int uiA64, long uiA0, int uiB64, long uiB0, int ret_) {
        final int fp = enter(16);
        int isSigNaNA = 0;
        int isSigNaNB = 0;
        long uiNonsigA0 = 0;
        long uiNonsigB0 = 0;
        int uiMagA64 = 0;
        int uiMagB64 = 0;
        final int uiZ = fp + 0;
        L3: {
            L2: {
                L1: {
                    isSigNaNA = (uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x4000000000000000L) == 0 && (uiA0 & 0x3fffffffffffffffL) != 0 ? 1 : 0;
                    isSigNaNB = (uiB64 & 0x7FFF) == 0x7FFF && (uiB0 & 0x4000000000000000L) == 0 && (uiB0 & 0x3fffffffffffffffL) != 0 ? 1 : 0;
                    // | Make NaNs non-signaling.
                    uiNonsigA0 = uiA0 | 0xc000000000000000L;
                    uiNonsigB0 = uiB0 | 0xc000000000000000L;
                    if ((isSigNaNA | isSigNaNB) != 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        if (isSigNaNA != 0) {
                            if (isSigNaNB != 0) {
                                break L1;
                            }
                            if ((uiB64 & 0x7FFF) == 0x7FFF && (uiB0 & 0x7fffffffffffffffL) != 0) {
                                break L2;
                            }
                            break L3;
                        } else {
                            if ((uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x7fffffffffffffffL) != 0) {
                                break L3;
                            }
                            break L2;
                        }
                    }
                }
                uiMagA64 = uiA64 & 0x7FFF;
                uiMagB64 = uiB64 & 0x7FFF;
                if (Integer.compareUnsigned(uiMagA64, uiMagB64) < 0) {
                    break L2;
                }
                if (Integer.compareUnsigned(uiMagB64, uiMagA64) < 0) {
                    break L3;
                }
                if (Long.compareUnsigned(uiA0, uiB0) < 0) {
                    break L2;
                }
                if (Long.compareUnsigned(uiB0, uiA0) < 0) {
                    break L3;
                }
                if (Integer.compareUnsigned(uiA64, uiB64) < 0) {
                    break L3;
                }
            }
            st64(uiZ + uint128.v64, uiB64 & 0xffffffffL);
            st64(uiZ + uint128.v0, uiNonsigB0);
            copy(ret_, uiZ, uint128.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
        st64(uiZ + uint128.v64, uiA64 & 0xffffffffL);
        st64(uiZ + uint128.v0, uiNonsigA0);
        copy(ret_, uiZ, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
