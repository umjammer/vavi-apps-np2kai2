// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class F128M_isSignalingNaN {

    private F128M_isSignalingNaN() {}

    public static int f128M_isSignalingNaN(int aPtr) {
        int aWPtr = 0;
        int uiA96 = 0;
        aWPtr = aPtr;
        uiA96 = ld32(aWPtr + 12);
        if ((uiA96 & 0x7FFF8000) != 0x7FFF0000) {
            return 0;
        }
        return (uiA96 & 0x00007FFF) != 0 || (ld32(aWPtr + 8) | ld32(aWPtr + 4) | ld32(aWPtr)) != 0 ? 1 : 0;
    }
}
