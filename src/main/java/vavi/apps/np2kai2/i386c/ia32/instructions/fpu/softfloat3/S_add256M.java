// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_add256M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_add256M.c
 */
@SuppressWarnings("unused")
public final class S_add256M {

    private S_add256M() {}

    public static void softfloat_add256M(int aPtr, int bPtr, int zPtr) {
        int index = 0;
        int carry = 0;
        long wordA = 0;
        long wordZ = 0;
        index = 0;
        carry = 0;
        for (; ; ) {
            wordA = ld64(aPtr + index * 8);
            wordZ = wordA + ld64(bPtr + index * 8) + (carry & 0xffffffffL);
            st64(zPtr + index * 8, wordZ);
            if (index == 4 - 1) {
                break;
            }
            if (wordZ != wordA) {
                carry = Long.compareUnsigned(wordZ, wordA) < 0 ? 1 : 0;
            }
            index += 1;
        }
    }
}
