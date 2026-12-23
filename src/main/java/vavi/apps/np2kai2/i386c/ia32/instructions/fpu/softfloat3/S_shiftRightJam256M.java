// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_shiftRightJam256M.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_shiftRightJam256M.c
 */
@SuppressWarnings("unused")
public final class S_shiftRightJam256M {

    private S_shiftRightJam256M() {}

    public static void softfloat_shortShiftRightJamM(int size_words, int aPtr, int dist, int zPtr) {
        int uNegDist = 0;
        int index = 0;
        int lastIndex = 0;
        long partWordZ = 0;
        long wordA = 0;
        uNegDist = -dist;
        index = 0;
        lastIndex = size_words - 1;
        wordA = ld64(aPtr + index * 8);
        partWordZ = wordA >>> dist;
        if (partWordZ << dist != wordA) {
            partWordZ |= 1L;
        }
        while (index != lastIndex) {
            wordA = ld64(aPtr + (index + 1) * 8);
            st64(zPtr + index * 8, wordA << (uNegDist & 63) | partWordZ);
            index += 1;
            partWordZ = wordA >>> dist;
        }
        st64(zPtr + index * 8, partWordZ);
    }

    public static void softfloat_shiftRightJam256M(int aPtr, int dist, int zPtr) {
        long wordJam = 0;
        int wordDist = 0;
        int ptr = 0;
        int i = 0;
        int innerDist = 0;
        L1: {
            wordJam = 0L;
            wordDist = dist >>> 6;
            if (wordDist != 0) {
                if (Integer.compareUnsigned(4, wordDist) < 0) {
                    wordDist = 4;
                }
                ptr = aPtr;
                i = wordDist;
                do {
                    wordJam = ld64((ptr += 8) - 8);
                    if (wordJam != 0) {
                        break;
                    }
                    i--;
                } while (i != 0);
                ptr = zPtr;
            }
            if (Integer.compareUnsigned(wordDist, 4) < 0) {
                aPtr += wordDist * 8;
                innerDist = dist & 63;
                if (innerDist != 0) {
                    softfloat_shortShiftRightJamM(4 - wordDist, aPtr, innerDist, zPtr);
                    if (wordDist == 0) {
                        break L1;
                    }
                } else {
                    ptr = zPtr;
                    for (i = 4 - wordDist; i != 0; i--) {
                        st64(ptr, ld64(aPtr));
                        aPtr += 8;
                        ptr += 8;
                    }
                }
                ptr = zPtr + (4 - wordDist) * 8;
            }
            do {
                st64((ptr += 8) - 8, 0L);
                wordDist--;
            } while (wordDist != 0);
        }
        if (wordJam != 0) {
            st64(zPtr, ld64(zPtr) | 1L);
        }
    }
}
