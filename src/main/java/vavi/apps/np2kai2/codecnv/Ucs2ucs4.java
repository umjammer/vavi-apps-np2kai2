// ported from np2kai: codecnv/ucs2ucs4.c

package vavi.apps.np2kai2.codecnv;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ucs2ucs4.c
 */
@SuppressWarnings("unused")
public final class Ucs2ucs4 {

    private Ucs2ucs4() {}

    /**
     * Maps a UTF-16 string to a UTF-8 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs2toucs4(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpOutput != 0 && lpInput != 0) {
            if (cchOutput == 0) {
                lpOutput = 0;
                cchOutput = 0xffffffff;
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = ucs2toucs4(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = ucs2toucs4(lpOutput, cchOutput - 1, lpInput, Ucs2utf8.codecnv_ucs2len(lpInput));
                st32(lpOutput + nLength * 4, 0);
                n = nLength + 1;
            }
        }
        return n;
    }

    public static int isucs2highsurrogate(int c) {
        return 0xD800 <= c && c < 0xDC00 ? 1 : 0;
    }

    public static int isucs2lowsurrogate(int c) {
        return 0xDC00 <= c && c < 0xE000 ? 1 : 0;
    }

    /**
     * Maps a UTF-16 char to a UTF-32 character
     * @param[out] lpOutput Pointer to a buffer that receives the converted character
     * @param[in] lpInput Pointer to the character to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters read to the buffer indicated by lpInput
     */
    public static int codecnv_ucs2toucs4_1(int lpOutput, int lpInput, int cchInput) {
        int n = 0;
        if (isucs2highsurrogate(ldu16(lpInput)) != 0) {
            if (isucs2lowsurrogate(ldu16(lpInput + 2)) != 0 && Integer.compareUnsigned(cchInput, 2) >= 0) {
                st32(lpOutput, 0x10000);
                st32(lpOutput, ld32(lpOutput) + (ldu16(lpInput) - 0xD800) * 0x400);
                st32(lpOutput, ld32(lpOutput) + (ldu16(lpInput + 2) - 0xDC00));
                n = 2;
            } else if (ldu16(lpInput + 2) == 0 && Integer.compareUnsigned(cchInput, 1) >= 0) {
                st32(lpOutput, ldu16(lpInput));
                n = 1;
            }
        } else if (isucs2lowsurrogate(ldu16(lpInput)) != 0) {
            if (ldu16(lpInput + 2) == 0 && Integer.compareUnsigned(cchInput, 1) >= 0) {
                st32(lpOutput, ldu16(lpInput));
                n = 1;
            }
        } else {
            if (Integer.compareUnsigned(cchInput, 1) >= 0) {
                st32(lpOutput, ldu16(lpInput));
                n = 1;
            }
        }
        return n;
    }

    /**
     * Maps a UTF-16 string to a UTF-32 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int ucs2toucs4(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int n = 1;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0 && n > 0) {
            n = codecnv_ucs2toucs4_1(lpOutput, lpInput, nRemain);
            cchInput -= n;
            lpInput += n * 2;
            lpOutput += 4;
            nRemain--;
        }
        return cchOutput - nRemain;
    }
}
