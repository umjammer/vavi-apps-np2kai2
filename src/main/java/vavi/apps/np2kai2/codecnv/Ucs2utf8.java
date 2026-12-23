// ported from np2kai: codecnv/ucs2utf8.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ucs2utf8.c
 */
@SuppressWarnings("unused")
public final class Ucs2utf8 {

    private Ucs2utf8() {}

    public static final int fp_codecnv_ucs2toutf8 = fn((Fn.I_IIII) Ucs2utf8::codecnv_ucs2toutf8);

    /**
     * Maps a UTF-16 string to a UTF-8 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs2toutf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpOutput != 0 && lpInput != 0) {
            if (cchOutput == 0) {
                lpOutput = 0;
                cchOutput = 0xffffffff;
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = ucs2toutf8(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = ucs2toutf8(lpOutput, cchOutput - 1, lpInput, codecnv_ucs2len(lpInput));
                st8(lpOutput + nLength, 0);
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Get the length of a string
     * @param[in] lpString Null-terminated string
     * @return the number of characters in lpString
     */
    public static int codecnv_ucs2len(int lpString) {
        int p = lpString;
        while (ldu16(p) != 0) {
            p += 2;
        }
        return (p - lpString) / 2;
    }

    /**
     * Maps a UTF-16 string to a UTF-8 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int ucs2toutf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        final int fp = enter(16);
        int n = 0;
        int m = 0;
        int nRemain = 0;
        final int c = fp + 0;
        n = m = 1;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0 && m != 0 && n != 0) {
            n = Ucs2ucs4.codecnv_ucs2toucs4(c, 1, lpInput, 2);
            if (n != 0) {
                m = Ucs4utf8.codecnv_ucs4toutf8(lpOutput, nRemain, c, 1);
                lpInput += n * 2;
                cchInput -= n;
                lpOutput += m;
                nRemain -= m;
            }
        }
        return leave(fp + 16, cchOutput - nRemain);
    }
}
