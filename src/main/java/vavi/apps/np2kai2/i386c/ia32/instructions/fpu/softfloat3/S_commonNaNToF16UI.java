// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_commonNaNToF16UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_commonNaNToF16UI.c
 */
@SuppressWarnings("unused")
public final class S_commonNaNToF16UI {

    private S_commonNaNToF16UI() {}

    /**
     * | Converts the common NaN pointed to by `aPtr' into a 16-bit floating-point
     * | NaN, and returns the bit pattern of this value as an unsigned integer.
     */
    public static int softfloat_commonNaNToF16UI(int aPtr) {
        return (int) ((long) (ldu8(aPtr + commonNaN.sign) << 15 | 0x7E00) | ld64(aPtr + commonNaN.v64) >>> 54);
    }
}
