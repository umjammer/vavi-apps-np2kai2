// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_mulAdd.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_mulAdd.c
 */
@SuppressWarnings("unused")
public final class F128M_mulAdd {

    private F128M_mulAdd() {}

    public static void f128M_mulAdd(int aPtr, int bPtr, int cPtr, int zPtr) {
        final int fp = enter(16);
        int aWPtr = 0;
        int bWPtr = 0;
        int cWPtr = 0;
        long uiA64 = 0;
        long uiA0 = 0;
        long uiB64 = 0;
        long uiB0 = 0;
        long uiC64 = 0;
        long uiC0 = 0;
        aWPtr = aPtr;
        bWPtr = bPtr;
        cWPtr = cPtr;
        uiA64 = ld64(aWPtr + 8);
        uiA0 = ld64(aWPtr);
        uiB64 = ld64(bWPtr + 8);
        uiB0 = ld64(bWPtr);
        uiC64 = ld64(cWPtr + 8);
        uiC0 = ld64(cWPtr);
        copy(zPtr, S_mulAddF128.softfloat_mulAddF128(uiA64, uiA0, uiB64, uiB0, uiC64, uiC0, 0, fp + 0), sw_float128_t.SIZEOF);
        leave(fp + 16);
    }
}
