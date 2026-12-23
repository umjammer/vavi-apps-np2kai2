// ported from np2kai: codecnv/ucs2sjis.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ucs2sjis.c
 */
@SuppressWarnings("unused")
public final class Ucs2sjis {

    private Ucs2sjis() {}

    /**
     * ! 1st table
     */
    public static final int s_level1 = alloc(1024, 4);
    /**
     * ! 2nd table
     */
    public static final int s_level2 = alloc(96040, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(s_level1,
                0x00010000, 0x00000000, 0x00000000, 0x02003991, 0x02725101, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x03142c10, 0x036cd203, 0x0510c000, 0x06900112, 0x06921460, 0x06baf000, 0x089a6b05, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x0970ff00, 0x00000000, 0x0b6e7831, 0x0c5ecb03, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x0df4fd00, 0x0fef0000,
                0x11eef705, 0x13dcff00, 0x15db0000, 0x17dafb00, 0x19d0ff01, 0x1bcefb04, 0x1dc4fa06, 0x1fb8fd00, 0x21b2fe00, 0x23aefe02, 0x25aafb01, 0x27a0f709, 0x298efd01, 0x2b88f807, 0x2d78fe02, 0x2f74ff01,
                0x3172ee0e, 0x334f0000, 0x354f0000, 0x374efa01, 0x3942f906, 0x3b34fc00, 0x3d2d0000, 0x3f2d0000, 0x412cfa01, 0x43210000, 0x4520fa02, 0x4714f004, 0x48f4ec08, 0x4accf904, 0x4cbefb05, 0x4eb4fe01,
                0x50b0fd01, 0x52aafc04, 0x54a2f806, 0x5692f50a, 0x587cf603, 0x5a68ff01, 0x5c66fe01, 0x5e62fc01, 0x605afc02, 0x6252fb01, 0x64490000, 0x6648f602, 0x6834ff00, 0x6a32fc00, 0x6c2a9c01, 0x6d62c736,
                0x6ef0fe00, 0x70ecfd02, 0x72e6fb01, 0x74dcfd01, 0x76d6fd03, 0x78d0ff00, 0x7acefd02, 0x7cc8ff00, 0x7ec6fa05, 0x80baf702, 0x82a8ff00, 0x84a69b00, 0x85dcc737, 0x876afc04, 0x8962f708, 0x8b50fb03,
                0x8d46fe00, 0x8f42fe02, 0x913efa06, 0x9332f702, 0x95207f03, 0x961e6f77, 0x96fce01c, 0x98bd0000, 0x9abcfe01, 0x9cb8fd03, 0x9eb2fb01, 0xa0a8f006, 0xa288f700, 0xa476fb03, 0xa66ce519, 0xa8369a07,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0xa96b0000, 0xab6b0000, 0xad6b0000, 0xaf6b0000, 0xb16b0000, 0xb36b0000, 0xb56b0000, 0xb76a5800, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000,
                0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0xb81a04f0, 0xb822b429, 0xb98a200e, 0x00000000, 0x00000000, 0x00000000, 0x00000000, 0xb9cae501);
        load(s_level2, "Ucs2sjis.s_level2.bin", 96040);
    }

    /**
     * Maps a UTF-16 string to a S-SJIS string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cbInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_ucs2tosjis(int lpOutput, int cchOutput, int lpInput, int cbInput) {
        int nLength = 0;
        if (lpInput == 0) {
            return 0;
        }
        if (cchOutput == 0) {
            lpOutput = 0;
            cchOutput = 0xffffffff;
        }
        if (cbInput != 0xffffffff) {
            // Binary mode
            return ucs2tosjis(lpOutput, cchOutput, lpInput, cbInput);
        } else {
            // String mode
            nLength = ucs2tosjis(lpOutput, cchOutput - 1, lpInput, ucs2len(lpInput));
            if (lpOutput != 0) {
                st8(lpOutput + nLength, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Get the length of a string
     * @param[in] lpString Null-terminated string
     * @return the number of characters in lpString
     */
    public static int ucs2len(int lpString) {
        int p = lpString;
        while (ldu16(p) != 0) {
            p += 2;
        }
        return (p - lpString) / 2;
    }

    /**
     * Maps a UTF-16 string to a S-JIS string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cbInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int ucs2tosjis(int lpOutput, int cchOutput, int lpInput, int cbInput) {
        int nRemain = 0;
        int c = 0;
        int r = 0;
        nRemain = cchOutput;
        while (cbInput != 0 && nRemain != 0) {
            c = ldu16((lpInput += 2) - 2);
            cbInput--;
            r = ld32(s_level1 + (c >>> 8) * 4);
            c = c - r & 0xff;
            if (Integer.compareUnsigned(c, r >>> 8 & 0x1ff) < 0) {
                c = ld32(s_level2 + ((r >>> 17) + c) * 4);
            } else {
                c = 0x003f;
            }
            if (Integer.compareUnsigned(c, 0x100) < 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) c);
                }
            } else {
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (c >>> 8));
                    st8(lpOutput++, (byte) (c >>> 0));
                }
            }
        }
        return cchOutput - nRemain;
    }

    /**
     * Maps a UTF-8 string to a S-SJIS string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cbInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_utf8tosjis(int lpOutput, int cchOutput, int lpInput, int cbInput) {
        int nLength = 0;
        if (lpInput == 0) {
            return 0;
        }
        if (cchOutput == 0) {
            lpOutput = 0;
            cchOutput = 0xffffffff;
        }
        if (cbInput != 0xffffffff) {
            // Binary mode
            return utf8tosjis(lpOutput, cchOutput, lpInput, cbInput);
        } else {
            // String mode
            nLength = utf8tosjis(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st8(lpOutput + nLength, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a UTF-8 string to a S-JIS string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cbInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int utf8tosjis(int lpOutput, int cchOutput, int lpInput, int cbInput) {
        int nRemain = 0;
        int c = 0;
        int nBits = 0;
        int r = 0;
        nRemain = cchOutput;
        while (cbInput != 0 && nRemain != 0) {
            c = lds8(lpInput++);
            cbInput--;
            if ((c & 0x80) != 0) {
                nBits = 0;
                while (nBits < 6 && (c & 0x80 >> nBits) != 0) {
                    nBits++;
                }
                c &= 0x7f >> nBits;
                nBits--;
                while (nBits > 0 && cbInput != 0 && (lds8(lpInput) & 0xc0) == 0x80) {
                    c = c << 6 | lds8(lpInput++) & 0x3f;
                    cbInput--;
                    nBits--;
                }
                r = 0;
                if (Integer.compareUnsigned(c, 0x10000) < 0) {
                    r = ld32(s_level1 + (c >>> 8) * 4);
                }
                c = c - r & 0xff;
                if (Integer.compareUnsigned(c, r >>> 8 & 0x1ff) < 0) {
                    c = ld32(s_level2 + ((r >>> 17) + c) * 4);
                } else {
                    c = 0x003f;
                }
            }
            if (Integer.compareUnsigned(c, 0x100) < 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) c);
                }
            } else {
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (c >>> 8));
                    st8(lpOutput++, (byte) (c >>> 0));
                }
            }
        }
        return cchOutput - nRemain;
    }
}
