// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_commonNaNToF64UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_commonNaNToF64UI.c
 */
@SuppressWarnings("unused")
public final class S_commonNaNToF64UI {

    private S_commonNaNToF64UI() {}

    /**
     * | Converts the common NaN pointed to by `aPtr' into a 64-bit floating-point
     * | NaN, and returns the bit pattern of this value as an unsigned integer.
     */
    public static long softfloat_commonNaNToF64UI(int aPtr) {
        return (long) ldu8(aPtr + commonNaN.sign) << 63 | 0x7ff8000000000000L | ld64(aPtr + commonNaN.v64) >>> 12;
    }
}
