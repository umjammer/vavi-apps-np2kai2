// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_extF80UIToCommonNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_extF80UIToCommonNaN.c
 */
@SuppressWarnings("unused")
public final class S_extF80UIToCommonNaN {

    private S_extF80UIToCommonNaN() {}

    /**
     * | Assuming the unsigned integer formed from concatenating `uiA64' and `uiA0'
     * | has the bit pattern of an 80-bit extended floating-point NaN, converts
     * | this NaN to the common NaN form, and stores the resulting common NaN at the
     * | location pointed to by `zPtr'.  If the NaN is a signaling NaN, the invalid
     * | exception is raised.
     */
    public static void softfloat_extF80UIToCommonNaN(int uiA64, long uiA0, int zPtr) {
        if ((uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x4000000000000000L) == 0 && (uiA0 & 0x3fffffffffffffffL) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        }
        st8(zPtr + commonNaN.sign, uiA64 >>> 15 != 0 ? 1 : 0);
        st64(zPtr + commonNaN.v64, uiA0 << 1);
        st64(zPtr + commonNaN.v0, 0L);
    }
}
