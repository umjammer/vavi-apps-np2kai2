// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_sub256M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_sub256M.c
 */
@SuppressWarnings("unused")
public final class S_sub256M {

    private S_sub256M() {}

    public static void softfloat_sub256M(int aPtr, int bPtr, int zPtr) {
        int index = 0;
        int borrow = 0;
        long wordA = 0;
        long wordB = 0;
        index = 0;
        borrow = 0;
        for (; ; ) {
            wordA = ld64(aPtr + index * 8);
            wordB = ld64(bPtr + index * 8);
            st64(zPtr + index * 8, wordA - wordB - (borrow & 0xffffffffL));
            if (index == 4 - 1) {
                break;
            }
            borrow = borrow != 0 ? (Long.compareUnsigned(wordA, wordB) <= 0 ? 1 : 0) : Long.compareUnsigned(wordA, wordB) < 0 ? 1 : 0;
            index += 1;
        }
    }
}
