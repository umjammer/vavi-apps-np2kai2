// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_f16UIToCommonNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_f16UIToCommonNaN.c
 */
@SuppressWarnings("unused")
public final class S_f16UIToCommonNaN {

    private S_f16UIToCommonNaN() {}

    /**
     * | Assuming `uiA' has the bit pattern of a 16-bit floating-point NaN, converts
     * | this NaN to the common NaN form, and stores the resulting common NaN at the
     * | location pointed to by `zPtr'.  If the NaN is a signaling NaN, the invalid
     * | exception is raised.
     */
    public static void softfloat_f16UIToCommonNaN(int uiA, int zPtr) {
        if ((uiA & 0x7E00) == 0x7C00 && (uiA & 0x01FF) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        }
        st8(zPtr + commonNaN.sign, uiA >>> 15 != 0 ? 1 : 0);
        st64(zPtr + commonNaN.v64, (uiA & 0xffffffffL) << 54);
        st64(zPtr + commonNaN.v0, 0L);
    }
}
