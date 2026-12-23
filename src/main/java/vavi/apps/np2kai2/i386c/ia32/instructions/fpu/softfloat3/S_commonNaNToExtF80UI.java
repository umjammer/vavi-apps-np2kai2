// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_commonNaNToExtF80UI.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.commonNaN;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_commonNaNToExtF80UI.c
 */
@SuppressWarnings("unused")
public final class S_commonNaNToExtF80UI {

    private S_commonNaNToExtF80UI() {}

    /**
     * | Converts the common NaN pointed to by `aPtr' into an 80-bit extended
     * | floating-point NaN, and returns the bit pattern of this value as an unsigned
     * | integer.
     */
    public static int softfloat_commonNaNToExtF80UI(int aPtr, int ret_) {
        final int fp = enter(16);
        final int uiZ = fp + 0;
        st64(uiZ + uint128.v64, (long) (ldu8(aPtr + commonNaN.sign) << 15 | 0x7FFF));
        st64(uiZ + uint128.v0, 0xc000000000000000L | ld64(aPtr + commonNaN.v64) >>> 1);
        copy(ret_, uiZ, uint128.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
