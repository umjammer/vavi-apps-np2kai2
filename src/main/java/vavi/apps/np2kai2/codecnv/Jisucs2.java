// ported from np2kai: codecnv/jisucs2.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * jisucs2.c
 */
@SuppressWarnings("unused")
public final class Jisucs2 {

    private Jisucs2() {}

    public static final int jisutf16_ascii = alloc(256, 4);
    public static final int jisutf16_katakana = alloc(256, 4);
    public static final int jisutf16 = alloc(17672, 4);

    /** initial values of the static data */
    public static void init_() {
        init16(jisutf16_ascii,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000,
                0x0020, 0x0021, 0x0022, 0x0023, 0x0024, 0x0025, 0x0026, 0x0027, 0x0028, 0x0029, 0x002A, 0x002B, 0x002C, 0x002D, 0x002E, 0x002F,
                0x0030, 0x0031, 0x0032, 0x0033, 0x0034, 0x0035, 0x0036, 0x0037, 0x0038, 0x0039, 0x003A, 0x003B, 0x003C, 0x003D, 0x003E, 0x003F,
                0x0040, 0x0041, 0x0042, 0x0043, 0x0044, 0x0045, 0x0046, 0x0047, 0x0048, 0x0049, 0x004A, 0x004B, 0x004C, 0x004D, 0x004E, 0x004F,
                0x0050, 0x0051, 0x0052, 0x0053, 0x0054, 0x0055, 0x0056, 0x0057, 0x0058, 0x0059, 0x005A, 0x005B, 0x005C, 0x005D, 0x005E, 0x005F,
                0x0060, 0x0061, 0x0062, 0x0063, 0x0064, 0x0065, 0x0066, 0x0067, 0x0068, 0x0069, 0x006A, 0x006B, 0x006C, 0x006D, 0x006E, 0x006F,
                0x0070, 0x0071, 0x0072, 0x0073, 0x0074, 0x0075, 0x0076, 0x0077, 0x0078, 0x0079, 0x007A, 0x007B, 0x007C, 0x007D, 0x007E, 0x0000);
        init16(jisutf16_katakana,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000,
                0x0000, 0xFF61, 0xFF62, 0xFF63, 0xFF64, 0xFF65, 0xFF66, 0xFF67, 0xFF68, 0xFF69, 0xFF6A, 0xFF6B, 0xFF6C, 0xFF6D, 0xFF6E, 0xFF6F,
                0xFF70, 0xFF71, 0xFF72, 0xFF73, 0xFF74, 0xFF75, 0xFF76, 0xFF77, 0xFF78, 0xFF79, 0xFF7A, 0xFF7B, 0xFF7C, 0xFF7D, 0xFF7E, 0xFF7F,
                0xFF80, 0xFF81, 0xFF82, 0xFF83, 0xFF84, 0xFF85, 0xFF86, 0xFF87, 0xFF88, 0xFF89, 0xFF8A, 0xFF8B, 0xFF8C, 0xFF8D, 0xFF8E, 0xFF8F,
                0xFF90, 0xFF91, 0xFF92, 0xFF93, 0xFF94, 0xFF95, 0xFF96, 0xFF97, 0xFF98, 0xFF99, 0xFF9A, 0xFF9B, 0xFF9C, 0xFF9D, 0xFF9E, 0xFF9F,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000,
                0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000);
        load(jisutf16, "Jisucs2.jisutf16.bin", 17672);
    }

    /**
     * Maps a JIS string to a UTF-16 string
     * @param[out] puType Pointer to next character type
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @param[in] uType Input character type
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_jistoucs2(int puType, int lpOutput, int cchOutput, int lpInput, int cchInput, int uType) {
        int n = 0;
        int nLength = 0;
        if (lpOutput != 0 && lpInput != 0) {
            if (cchOutput == 0) {
                lpOutput = 0;
                cchOutput = 0xffffffff;
            }
            if (cchInput != 0xffffffff) {
                // Binary mode
                n = jistoucs2(puType, lpOutput, cchOutput, lpInput, cchInput, uType);
            } else {
                // String mode
                nLength = jistoucs2(puType, lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput), uType);
                st16(lpOutput + nLength * 2, 0);
                n = nLength + 1;
            }
        }
        return n;
    }

    /**
     * Maps a JIS char to a UTF-16 character
     * @param[out] puType Pointer to next character type
     * @param[out] lpOutput Pointer to a buffer that receives the converted character
     * @param[in] lpInput Pointer to the character to convert
     * @param[in] uType Input character type
     * @return The number of characters written to the buffer indicated by lpInput
     */
    public static int codecnv_jistoucs2_1(int puType, int lpOutput, int lpInput, int uType) {
        int n = 0;
        int j = 0;
        int c = 0;
        if (lds8(lpInput) == 0x1B && lds8(lpInput + 1) == 0x28 && lds8(lpInput + 2) == 0x42) {
            n = 3;
            st32(puType, 0);
        } else if (lds8(lpInput) == 0x1B && lds8(lpInput + 1) == 0x28 && lds8(lpInput + 2) == 0x49) {
            n = 3;
            st32(puType, 1);
        } else if (lds8(lpInput) == 0x1B && lds8(lpInput + 1) == 0x24 && lds8(lpInput + 2) == 0x42) {
            n = 3;
            st32(puType, 2);
        }
        if (n == 0) {
            st32(puType, uType);
        }
        switch (ld32(puType)) {
        case 0:
            c = ldu16(jisutf16_ascii + lds8(lpInput + n) * 2);
            if (c != 0) {
                st16(lpOutput, c);
                n++;
            }
            break;
        case 1:
            c = ldu16(jisutf16_katakana + lds8(lpInput + n) * 2);
            if (c != 0) {
                st16(lpOutput, c);
                n++;
            }
            break;
        case 2:
            j = (lds8(lpInput + n) << 8 | lds8(lpInput + (n + 1))) & 0xffff;
            c = ldu16(jisutf16 + (((j >> 8 & 0x7F) - 0x21) * 0x5E + (j & 0x7F) - 0x21) * 2);
            if (c != 0) {
                st16(lpOutput, c);
                n += 2;
            }
            break;
        }
        return n;
    }

    /**
     * Maps a JIS string to a UTF-16 string (inner)
     * @param[out] puType Pointer to next character type
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @param[in] uType Input character type
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int jistoucs2(int puType, int lpOutput, int cchOutput, int lpInput, int cchInput, int uType) {
        final int fp = enter(16);
        int n = 0;
        int t = 0;
        final int nt_p = fp + 0;
        int nRemain = 0;
        t = uType;
        n = 1;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0 && n != 0) {
            n = codecnv_jistoucs2_1(nt_p, lpOutput, lpInput, t);
            if (n != 0) {
                t = ld32(nt_p);
                lpInput += n;
                cchInput -= n;
                lpOutput += 2;
                nRemain--;
            }
        }
        st32(puType, t);
        return leave(fp + 16, cchOutput - nRemain);
    }
}
