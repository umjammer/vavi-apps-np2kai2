// ported from np2kai: codecnv/ucs4ucs2.c

package vavi.apps.np2kai2.codecnv;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ucs4ucs2.c
 */
@SuppressWarnings("unused")
public final class Ucs4ucs2 {

    private Ucs4ucs2() {}

    /**
     * Maps a UTF-32 string to a UTF-16 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs4toucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int n = 0;
        int nLength = 0;
        if (lpInput != 0) {
            if (lpOutput == 0 || cchOutput == 0) {
                lpOutput = 0;
                if (cchInput != 0xffffffff) {
                    cchOutput = 0xffffffff;
                } else {
                    cchOutput = 0;
                }
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = ucs4toucs2(lpOutput, cchOutput, lpInput, cchInput);
            } else {
                // String mode
                nLength = ucs4toucs2(lpOutput, cchOutput - 1, lpInput, codecnv_ucs4len(lpInput));
                if (lpOutput != 0) {
                    st16(lpOutput + nLength * 2, 0);
                }
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Get the length of input string
     * @param[in] lpString Null-terminated string
     * @return the number of characters in lpString
     */
    public static int codecnv_ucs4len(int lpString) {
        int p = lpString;
        while (ld32(p) != 0) {
            p += 4;
        }
        return (p - lpString) / 4;
    }

    /**
     * Maps a UTF-32 char to a UTF-16 character
     * @param[out] lpOutput Pointer to a buffer that receives the converted character
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character to convert
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs4toucs2_1(int lpOutput, int cchOutput, int lpInput) {
        int n = 0;
        if (Integer.compareUnsigned(ld32(lpInput), 0x10FFFF) > 0) {
            return n;
        }
        if (Integer.compareUnsigned(ld32(lpInput), 0x10000) < 0 && Integer.compareUnsigned(cchOutput, 1) > 0) {
            if (lpOutput != 0) {
                st16(lpOutput, ld32(lpInput) & 0xffff);
                st16(lpOutput + 2, 0);
            }
            n = 1;
        } else if (Integer.compareUnsigned(cchOutput, 2) > 0) {
            if (lpOutput != 0) {
                st16(lpOutput, Integer.divideUnsigned(ld32(lpInput) - 0x10000, 0x400) + 0xD800 & 0xffff);
                st16(lpOutput + 2, Integer.remainderUnsigned(ld32(lpInput) - 0x10000, 0x400) + 0xDC00);
            }
            n = 2;
        }
        return n;
    }

    /**
     * Maps a UTF-32 string to a UTF-16 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int ucs4toucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int n = 1;
        int len = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0 && n != 0) {
            if (Integer.compareUnsigned(nRemain, 0) <= 0 && cchOutput > 0) {
                break;
            }
            n = codecnv_ucs4toucs2_1(lpOutput, nRemain, lpInput);
            if (lpOutput != 0) {
                lpOutput += n * 2;
                nRemain -= n;
            }
            lpInput += 4;
            cchInput--;
            len += n;
        }
        return len;
    }
}
