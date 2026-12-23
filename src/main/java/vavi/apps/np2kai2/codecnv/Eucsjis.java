// ported from np2kai: codecnv/eucsjis.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * eucsjis.c
 */
@SuppressWarnings("unused")
public final class Eucsjis {

    private Eucsjis() {}

    /**
     * Maps a EUC string to a S-JIS string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_euctosjis(int lpOutput, int cchOutput, int lpInput, int cchInput) {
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
            return euctosjis(lpOutput, cchOutput, lpInput, cchInput);
        } else {
            // String mode
            nLength = euctosjis(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st8(lpOutput + nLength, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a EUC string to a S-JIS string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int euctosjis(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int h = 0;
        int l = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0) {
            cchInput--;
            h = lds8(lpInput++);
            if ((h & 0x80) == 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, h);
                }
            } else if (h == -114) {
                if (cchInput == 0) {
                    break;
                }
                cchInput--;
                h = lds8(lpInput++);
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, h);
                }
            } else {
                if (cchInput == 0) {
                    break;
                }
                cchInput--;
                l = lds8(lpInput++);
                if (l == 0) {
                    continue;
                }
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    h = h & 0x7f;
                    l &= 0x7f;
                    l += (h & 1) - 1 & 0x5e;
                    if (Integer.compareUnsigned(l, 0x60) >= 0) {
                        l++;
                    }
                    st8(lpOutput++, (byte) (h + 0x121 >> 1 ^ 0x20));
                    st8(lpOutput++, (byte) (l + 0x1f));
                }
            }
        }
        return cchOutput - nRemain;
    }
}
