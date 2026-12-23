// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_f64UIToCommonNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_f64UIToCommonNaN.c
 */
@SuppressWarnings("unused")
public final class S_f64UIToCommonNaN {

    private S_f64UIToCommonNaN() {}

    /**
     * | Assuming `uiA' has the bit pattern of a 64-bit floating-point NaN, converts
     * | this NaN to the common NaN form, and stores the resulting common NaN at the
     * | location pointed to by `zPtr'.  If the NaN is a signaling NaN, the invalid
     * | exception is raised.
     */
    public static void softfloat_f64UIToCommonNaN(long uiA, int zPtr) {
        if ((uiA & 0x7ff8000000000000L) == 0x7ff0000000000000L && (uiA & 0x7ffffffffffffL) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        }
        st8(zPtr + commonNaN.sign, uiA >>> 63 != 0 ? 1 : 0);
        st64(zPtr + commonNaN.v64, uiA << 12);
        st64(zPtr + commonNaN.v0, 0L);
    }
}
