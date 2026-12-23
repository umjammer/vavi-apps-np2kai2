// ported from np2kai: codecnv/utf8ucs4.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * utf8ucs4.c
 */
@SuppressWarnings("unused")
public final class Utf8ucs4 {

    private Utf8ucs4() {}

    /**
     * Maps a UTF-8 string to a UTF-32 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_utf8toucs4(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpOutput != 0 && lpInput != 0) {
            if (cchOutput == 0) {
                cchOutput = 0xffffffff;
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = utf8toucs4(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = utf8toucs4(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
                st32(lpOutput + nLength * 4, 0);
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Maps a UTF-8 char to a UTF-32 character
     * @param[out] lpOutput Pointer to a buffer that receives the converted character
     * @param[in] lpInput Pointer to the character to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters read to the buffer indicated by lpInput
     */
    public static int codecnv_utf8toucs4_1(int lpOutput, int lpInput, int cchInput) {
        int c = 0;
        int n = 0;
        c = lds8(lpInput) & 0xff;
        if (Integer.compareUnsigned(c, 0x80) < 0) {
            n = 1;
        } else if (Integer.compareUnsigned(0xC2, c) <= 0 && Integer.compareUnsigned(c, 0xE0) < 0) {
            n = 2;
        } else if (Integer.compareUnsigned(0xE0, c) <= 0 && Integer.compareUnsigned(c, 0xF0) < 0) {
            n = 3;
        } else if (Integer.compareUnsigned(0xF0, c) <= 0 && Integer.compareUnsigned(c, 0xF8) < 0) {
            n = 4;
        } else {
            n = 0;
        }
        if (Integer.compareUnsigned(cchInput, n) < 0) {
            n = 0;
        }
        switch (n) {
        case 1:
            st32(lpOutput, lds8(lpInput) & 0xff);
            break;
        case 2:
            st32(lpOutput, (lds8(lpInput) & 0xff & 0x1F) << 6);
            st32(lpOutput, ld32(lpOutput) | lds8(lpInput + 1) & 0xff & 0x3F);
            break;
        case 3:
            st32(lpOutput, (lds8(lpInput) & 0xff & 0x0F) << 12);
            st32(lpOutput, ld32(lpOutput) | (lds8(lpInput + 1) & 0xff & 0x3F) << 6);
            st32(lpOutput, ld32(lpOutput) | lds8(lpInput + 2) & 0xff & 0x3F);
            break;
        case 4:
            st32(lpOutput, (lds8(lpInput) & 0xff & 0x07) << 18);
            st32(lpOutput, ld32(lpOutput) | (lds8(lpInput + 1) & 0xff & 0x3F) << 12);
            st32(lpOutput, ld32(lpOutput) | (lds8(lpInput + 2) & 0xff & 0x3F) << 6);
            st32(lpOutput, ld32(lpOutput) | lds8(lpInput + 3) & 0xff & 0x3F);
            break;
        }
        return n;
    }

    /**
     * Maps a UTF-8 string to a UTF-32 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int utf8toucs4(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int n = 1;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0 && n != 0) {
            n = codecnv_utf8toucs4_1(lpOutput, lpInput, nRemain);
            cchInput -= n;
            lpInput += n;
            lpOutput += 4;
            nRemain--;
        }
        return cchOutput - nRemain;
    }
}
