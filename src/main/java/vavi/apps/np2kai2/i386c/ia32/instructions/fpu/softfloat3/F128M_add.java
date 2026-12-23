// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128M_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128M_add.c
 */
@SuppressWarnings("unused")
public final class F128M_add {

    private F128M_add() {}

    public static void f128M_add(int aPtr, int bPtr, int zPtr) {
        final int fp = enter(32);
        int aWPtr = 0;
        int bWPtr = 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        long uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        aWPtr = aPtr;
        bWPtr = bPtr;
        uiA64 = ld64(aWPtr + 8);
        uiA0 = ld64(aWPtr);
        signA = uiA64 >>> 63 != 0 ? 1 : 0;
        uiB64 = ld64(bWPtr + 8);
        uiB0 = ld64(bWPtr);
        signB = uiB64 >>> 63 != 0 ? 1 : 0;
        if (signA == signB) {
            copy(zPtr, S_addMagsF128.softfloat_addMagsF128(uiA64, uiA0, uiB64, uiB0, signA, fp + 0), sw_float128_t.SIZEOF);
        } else {
            copy(zPtr, S_subMagsF128.softfloat_subMagsF128(uiA64, uiA0, uiB64, uiB0, signA, fp + 16), sw_float128_t.SIZEOF);
        }
        leave(fp + 32);
    }
}
