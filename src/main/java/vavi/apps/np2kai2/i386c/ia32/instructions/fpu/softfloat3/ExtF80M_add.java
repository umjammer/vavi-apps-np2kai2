// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_add.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_add {

    private ExtF80M_add() {}

    public static void extF80M_add(int aPtr, int bPtr, int zPtr) {
        final int fp = enter(32);
        int aSPtr = 0;
        int bSPtr = 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        int uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        aSPtr = aPtr;
        bSPtr = bPtr;
        uiA64 = ldu16(aSPtr + sw_extFloat80_t.signExp);
        uiA0 = ld64(aSPtr + sw_extFloat80_t.signif);
        signA = (uiA64 & 0xffff) >> 15;
        uiB64 = ldu16(bSPtr + sw_extFloat80_t.signExp);
        uiB0 = ld64(bSPtr + sw_extFloat80_t.signif);
        signB = (uiB64 & 0xffff) >> 15;
        if (signA == signB) {
            copy(zPtr, S_addMagsExtF80.softfloat_addMagsExtF80(uiA64, uiA0, uiB64, uiB0, signA, fp + 0), sw_extFloat80_t.SIZEOF);
        } else {
            copy(zPtr, S_subMagsExtF80.softfloat_subMagsExtF80(uiA64, uiA0, uiB64, uiB0, signA, fp + 16), sw_extFloat80_t.SIZEOF);
        }
        leave(fp + 32);
    }
}
