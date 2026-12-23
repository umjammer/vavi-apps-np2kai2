// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_commonNaNToF32UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_commonNaNToF32UI.c
 */
@SuppressWarnings("unused")
public final class S_commonNaNToF32UI {

    private S_commonNaNToF32UI() {}

    /**
     * | Converts the common NaN pointed to by `aPtr' into a 32-bit floating-point
     * | NaN, and returns the bit pattern of this value as an unsigned integer.
     */
    public static int softfloat_commonNaNToF32UI(int aPtr) {
        return (int) ((ldu8(aPtr + commonNaN.sign) << 31 | 0x7FC00000) & 0xffffffffL | ld64(aPtr + commonNaN.v64) >>> 41);
    }
}
