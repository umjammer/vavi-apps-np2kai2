// ported from np2kai: codecnv/utf8ucs2.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * utf8ucs2.c
 */
@SuppressWarnings("unused")
public final class Utf8ucs2 {

    private Utf8ucs2() {}

    public static final int fp_codecnv_utf8toucs2 = fn((Fn.I_IIII) Utf8ucs2::codecnv_utf8toucs2);

    /**
     * Maps a UTF-8 string to a UTF-16 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_utf8toucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpInput != 0) {
            if (lpOutput == 0 || cchOutput == 0) {
                lpOutput = 0;
                if (cchInput == 0xffffffff) {
                    cchOutput = 0;
                } else {
                    cchOutput = 0xffffffff;
                }
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = utf8toucs2(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = utf8toucs2(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
                if (lpOutput != 0) {
                    st16(lpOutput + nLength * 2, 0);
                }
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Maps a UTF-8 string to a UTF-16 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int utf8toucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        final int fp = enter(16);
        int n = 0;
        int m = 0;
        int nRemain = 0;
        final int c = fp + 0;
        int len = 0;
        n = m = 1;
        nRemain = cchOutput;
        while (cchInput != 0 && m != 0 && n != 0) {
            if (Integer.compareUnsigned(nRemain, 0) <= 0 && cchOutput > 0) {
                break;
            }
            n = Utf8ucs4.codecnv_utf8toucs4_1(c, lpInput, cchInput);
            if (n != 0) {
                st32(c + 4, 0);
                m = Ucs4ucs2.codecnv_ucs4toucs2(lpOutput, 2, c, 1);
                lpInput += n;
                cchInput -= n;
                if (lpOutput != 0) {
                    lpOutput += m * 2;
                    nRemain -= m;
                }
                len += m;
            }
        }
        leave(fp + 16);
        return len;
    }
}
