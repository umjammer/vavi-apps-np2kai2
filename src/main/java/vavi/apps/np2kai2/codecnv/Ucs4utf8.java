// ported from np2kai: codecnv/ucs4utf8.c

package vavi.apps.np2kai2.codecnv;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ucs4utf8.c
 */
@SuppressWarnings("unused")
public final class Ucs4utf8 {

    private Ucs4utf8() {}

    /**
     * Maps a UTF-32 string to a UTF-8 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs4toutf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpOutput != 0 && lpInput != 0) {
            if (cchOutput == 0) {
                lpOutput = 0;
                cchOutput = 0xffffffff;
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = ucs4toutf8(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = ucs4toutf8(lpOutput, cchOutput - 1, lpInput, Ucs4ucs2.codecnv_ucs4len(lpInput));
                st8(lpOutput + nLength, 0);
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Maps a UTF-32 string to a UTF-8 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int ucs4toutf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int c = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0) {
            c = ld32((lpInput += 4) - 4);
            cchInput--;
            if (Integer.compareUnsigned(c, 0x80) < 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) c);
                }
            } else if (Integer.compareUnsigned(c, 0x800) < 0) {
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (0xc0 + (c >>> 6 & 0x1f)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 0 & 0x3f)));
                }
            } else if (Integer.compareUnsigned(c, 0x10000) < 0) {
                if (Integer.compareUnsigned(nRemain, 3) < 0) {
                    break;
                }
                nRemain -= 3;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (0xe0 + (c >>> 12 & 0x0f)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 6 & 0x3f)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 0 & 0x3f)));
                }
            } else {
                if (Integer.compareUnsigned(nRemain, 4) < 0) {
                    break;
                }
                nRemain -= 4;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (0xe0 + (c >>> 18 & 0x07)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 12 & 0x3f)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 6 & 0x3f)));
                    st8(lpOutput++, (byte) (0x80 + (c >>> 0 & 0x3f)));
                }
            }
        }
        return cchOutput - nRemain;
    }
}
