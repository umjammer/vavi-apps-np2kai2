// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_f128UIToCommonNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_f128UIToCommonNaN.c
 */
@SuppressWarnings("unused")
public final class S_f128UIToCommonNaN {

    private S_f128UIToCommonNaN() {}

    /**
     * | Assuming the unsigned integer formed from concatenating `uiA64' and `uiA0'
     * | has the bit pattern of a 128-bit floating-point NaN, converts this NaN to
     * | the common NaN form, and stores the resulting common NaN at the location
     * | pointed to by `zPtr'.  If the NaN is a signaling NaN, the invalid exception
     * | is raised.
     */
    public static void softfloat_f128UIToCommonNaN(long uiA64, long uiA0, int zPtr) {
        final int fp = enter(32);
        final int NaNSig = fp + 0;
        if ((uiA64 & 0x7fff800000000000L) == 0x7fff000000000000L && (uiA0 != 0 || (uiA64 & 0x7fffffffffffL) != 0)) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
        }
        copy(NaNSig, Primitives_h.softfloat_shortShiftLeft128(uiA64, uiA0, 16, fp + 16), uint128.SIZEOF);
        st8(zPtr + commonNaN.sign, uiA64 >>> 63 != 0 ? 1 : 0);
        st64(zPtr + commonNaN.v64, ld64(NaNSig + uint128.v64));
        st64(zPtr + commonNaN.v0, ld64(NaNSig + uint128.v0));
        leave(fp + 32);
    }
}
