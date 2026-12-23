// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_propagateNaNF128UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_propagateNaNF128UI.c
 */
@SuppressWarnings("unused")
public final class S_propagateNaNF128UI {

    private S_propagateNaNF128UI() {}

    /**
     * | Interpreting the unsigned integer formed from concatenating 'uiA64' and
     * | 'uiA0' as a 128-bit floating-point value, and likewise interpreting the
     * | unsigned integer formed from concatenating 'uiB64' and 'uiB0' as another
     * | 128-bit floating-point value, and assuming at least on of these floating-
     * | point values is a NaN, returns the bit pattern of the combined NaN result.
     * | If either original floating-point value is a signaling NaN, the invalid
     * | exception is raised.
     */
    public static int softfloat_propagateNaNF128UI(long uiA64, long uiA0, long uiB64, long uiB0, int ret_) {
        final int fp = enter(16);
        int isSigNaNA = 0;
        int isSigNaNB = 0;
        long uiNonsigA64 = 0;
        long uiNonsigB64 = 0;
        long uiMagA64 = 0;
        long uiMagB64 = 0;
        final int uiZ = fp + 0;
        L3: {
            L2: {
                L1: {
                    isSigNaNA = (uiA64 & 0x7fff800000000000L) == 0x7fff000000000000L && (uiA0 != 0 || (uiA64 & 0x7fffffffffffL) != 0) ? 1 : 0;
                    isSigNaNB = (uiB64 & 0x7fff800000000000L) == 0x7fff000000000000L && (uiB0 != 0 || (uiB64 & 0x7fffffffffffL) != 0) ? 1 : 0;
                    // | Make NaNs non-signaling.
                    uiNonsigA64 = uiA64 | 0x800000000000L;
                    uiNonsigB64 = uiB64 | 0x800000000000L;
                    if ((isSigNaNA | isSigNaNB) != 0) {
                        Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
                        if (isSigNaNA != 0) {
                            if (isSigNaNB != 0) {
                                break L1;
                            }
                            if ((~uiB64 & 0x7fff000000000000L) == 0L && (uiB0 != 0 || (uiB64 & 0xffffffffffffL) != 0)) {
                                break L2;
                            }
                            break L3;
                        } else {
                            if ((~uiA64 & 0x7fff000000000000L) == 0L && (uiA0 != 0 || (uiA64 & 0xffffffffffffL) != 0)) {
                                break L3;
                            }
                            break L2;
                        }
                    }
                }
                uiMagA64 = uiA64 & 0x7fffffffffffffffL;
                uiMagB64 = uiB64 & 0x7fffffffffffffffL;
                if (Long.compareUnsigned(uiMagA64, uiMagB64) < 0) {
                    break L2;
                }
                if (Long.compareUnsigned(uiMagB64, uiMagA64) < 0) {
                    break L3;
                }
                if (Long.compareUnsigned(uiA0, uiB0) < 0) {
                    break L2;
                }
                if (Long.compareUnsigned(uiB0, uiA0) < 0) {
                    break L3;
                }
                if (Long.compareUnsigned(uiNonsigA64, uiNonsigB64) < 0) {
                    break L3;
                }
            }
            st64(uiZ + uint128.v64, uiNonsigB64);
            st64(uiZ + uint128.v0, uiB0);
            copy(ret_, uiZ, uint128.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
        st64(uiZ + uint128.v64, uiNonsigA64);
        st64(uiZ + uint128.v0, uiA0);
        copy(ret_, uiZ, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
