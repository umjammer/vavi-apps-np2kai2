// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_commonNaNToF128UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_commonNaNToF128UI.c
 */
@SuppressWarnings("unused")
public final class S_commonNaNToF128UI {

    private S_commonNaNToF128UI() {}

    /**
     * | Converts the common NaN pointed to by `aPtr' into a 128-bit floating-point
     * | NaN, and returns the bit pattern of this value as an unsigned integer.
     */
    public static int softfloat_commonNaNToF128UI(int aPtr, int ret_) {
        final int fp = enter(32);
        final int uiZ = fp + 0;
        copy(uiZ, Primitives_h.softfloat_shortShiftRight128(ld64(aPtr + commonNaN.v64), ld64(aPtr + commonNaN.v0), 16, fp + 16), uint128.SIZEOF);
        st64(uiZ + uint128.v64, ld64(uiZ + uint128.v64) | ((long) ldu8(aPtr + commonNaN.sign) << 63 | 0x7fff800000000000L));
        copy(ret_, uiZ, uint128.SIZEOF);
        leave(fp + 32);
        return ret_;
    }
}
