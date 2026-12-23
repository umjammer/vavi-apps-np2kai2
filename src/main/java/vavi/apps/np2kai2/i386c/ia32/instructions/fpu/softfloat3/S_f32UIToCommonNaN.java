// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_f32UIToCommonNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_f32UIToCommonNaN.c
 */
@SuppressWarnings("unused")
public final class S_f32UIToCommonNaN {

    private S_f32UIToCommonNaN() {}

    /**
     * | Assuming `uiA' has the bit pattern of a 32-bit floating-point NaN, converts
     * | this NaN to the common NaN form, and stores the resulting common NaN at the
     * | location pointed to by `zPtr'.  If the NaN is a signaling NaN, the invalid
     * | exception is raised.
     */
    public static void softfloat_f32UIToCommonNaN(int uiA, int zPtr) {
        if ((uiA & 0x7FC00000) == 0x7F800000 && (uiA & 0x003FFFFF) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        }
        st8(zPtr + commonNaN.sign, uiA >>> 31);
        st64(zPtr + commonNaN.v64, (uiA & 0xffffffffL) << 41);
        st64(zPtr + commonNaN.v0, 0L);
    }
}
