// ported from np2kai: codecnv/sjiseuc.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sjiseuc.c
 */
@SuppressWarnings("unused")
public final class Sjiseuc {

    private Sjiseuc() {}

    /**
     * Maps a S-JIS string to a EUC string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_sjistoeuc(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nLength = 0;
        if (lpInput == 0) {
            return 0;
        }
        if (cchOutput == 0) {
            lpOutput = 0;
            cchOutput = 0xffffffff;
        }
        if (cchInput != 0xffffffff) {
            // Binary mode
            return sjistoeuc(lpOutput, cchOutput, lpInput, cchInput);
        } else {
            // String mode
            nLength = sjistoeuc(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st8(lpOutput + nLength, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a S-JIS string to a EUC string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int sjistoeuc(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int c = 0;
        int c2 = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0) {
            cchInput--;
            c = lds8(lpInput++);
            if ((c & 0x80) == 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, c);
                }
            } else if (((c ^ 0x20) - 0xa1 & 0xff) < 0x2f) {
                if (cchInput == 0) {
                    break;
                }
                cchInput--;
                c2 = lds8(lpInput++) & 0xff;
                if (c2 == 0) {
                    continue;
                }
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    c2 += 0x62 - ((c2 & 0x80) >> 7);
                    if (Integer.compareUnsigned(c2, 256) < 0) {
                        c2 = c2 - 0xa2 & 0x1ff;
                    }
                    c2 += 0x9fa1;
                    st8(lpOutput++, (byte) (((c & 0x3f) << 1) + (c2 >>> 8)));
                    st8(lpOutput++, (byte) c2);
                }
            } else if ((c - 0xa0 & 0xff) < 0x40) {
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    st8(lpOutput++, -114);
                    st8(lpOutput++, c);
                }
            }
        }
        return cchOutput - nRemain;
    }
}
