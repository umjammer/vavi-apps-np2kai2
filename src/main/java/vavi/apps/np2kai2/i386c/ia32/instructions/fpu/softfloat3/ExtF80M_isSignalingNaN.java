// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_isSignalingNaN {

    private ExtF80M_isSignalingNaN() {}

    public static int extF80M_isSignalingNaN(int aPtr) {
        int aSPtr = 0;
        long uiA0 = 0;
        aSPtr = aPtr;
        if ((ldu16(aSPtr + sw_extFloat80_t.signExp) & 0x7FFF) != 0x7FFF) {
            return 0;
        }
        uiA0 = ld64(aSPtr + sw_extFloat80_t.signif);
        return (uiA0 & 0x4000000000000000L) == 0 && (uiA0 & 0x3fffffffffffffffL) != 0 ? 1 : 0;
    }
}
