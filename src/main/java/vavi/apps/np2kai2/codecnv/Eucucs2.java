// ported from np2kai: codecnv/eucucs2.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * eucucs2.c
 */
@SuppressWarnings("unused")
public final class Eucucs2 {

    private Eucucs2() {}

    /**
     * Maps a EUC string to a UTF-16 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_euctoucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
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
            return euctoucs2(lpOutput, cchOutput, lpInput, cchInput);
        } else {
            // String mode
            nLength = euctoucs2(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st16(lpOutput + nLength * 2, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a EUC string to a UTF-16 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int euctoucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nLength = 0;
        int pWork = 0;
        nLength = Eucsjis.codecnv_euctosjis(0, 0, lpInput, cchInput);
        if (nLength != 0) {
            pWork = Libc.malloc(nLength * 1);
            nLength = Eucsjis.codecnv_euctosjis(pWork, nLength, lpInput, cchInput);
            nLength = Sjisucs2.codecnv_sjistoucs2(lpOutput, cchOutput, pWork, nLength);
            Libc.free(pWork);
        }
        return nLength;
    }
}
