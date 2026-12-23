// ported from np2kai: codecnv/sjisucs2.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sjisucs2.c
 */
@SuppressWarnings("unused")
public final class Sjisucs2 {

    private Sjisucs2() {}

    /**
     * ! 2nd table
     */
    public static final int s_level2 = alloc(19628, 4);
    /**
     * ! 1st table
     */
    public static final int s_level1 = alloc(1024, 4);

    /** initial values of the static data */
    public static void init_() {
        load(s_level2, "Sjisucs2.s_level2.bin", 19628);
        init32(s_level1,
                0x00000000, 0x00000001, 0x00000002, 0x00000003, 0x00000004, 0x00000005, 0x00000006, 0x00000007, 0x00000008, 0x00000009, 0x0000000a, 0x0000000b, 0x0000000c, 0x0000000d, 0x0000000e, 0x0000000f,
                0x00000010, 0x00000011, 0x00000012, 0x00000013, 0x00000014, 0x00000015, 0x00000016, 0x00000017, 0x00000018, 0x00000019, 0x0000001a, 0x0000001b, 0x0000001c, 0x0000001d, 0x0000001e, 0x0000001f,
                0x00000020, 0x00000021, 0x00000022, 0x00000023, 0x00000024, 0x00000025, 0x00000026, 0x00000027, 0x00000028, 0x00000029, 0x0000002a, 0x0000002b, 0x0000002c, 0x0000002d, 0x0000002e, 0x0000002f,
                0x00000030, 0x00000031, 0x00000032, 0x00000033, 0x00000034, 0x00000035, 0x00000036, 0x00000037, 0x00000038, 0x00000039, 0x0000003a, 0x0000003b, 0x0000003c, 0x0000003d, 0x0000003e, 0x0000003f,
                0x00000040, 0x00000041, 0x00000042, 0x00000043, 0x00000044, 0x00000045, 0x00000046, 0x00000047, 0x00000048, 0x00000049, 0x0000004a, 0x0000004b, 0x0000004c, 0x0000004d, 0x0000004e, 0x0000004f,
                0x00000050, 0x00000051, 0x00000052, 0x00000053, 0x00000054, 0x00000055, 0x00000056, 0x00000057, 0x00000058, 0x00000059, 0x0000005a, 0x0000005b, 0x0000005c, 0x0000005d, 0x0000005e, 0x0000005f,
                0x00000060, 0x00000061, 0x00000062, 0x00000063, 0x00000064, 0x00000065, 0x00000066, 0x00000067, 0x00000068, 0x00000069, 0x0000006a, 0x0000006b, 0x0000006c, 0x0000006d, 0x0000006e, 0x0000006f,
                0x00000070, 0x00000071, 0x00000072, 0x00000073, 0x00000074, 0x00000075, 0x00000076, 0x00000077, 0x00000078, 0x00000079, 0x0000007a, 0x0000007b, 0x0000007c, 0x0000007d, 0x0000007e, 0x0000007f,
                0x00000080, 0x0001bd40, 0x00bea34f, 0x01619740, 0x01f87f40, 0x02770000, 0x02770000, 0x02775d40, 0x02d45e9f, 0x0332bd40, 0x03efbd40, 0x04acbd40, 0x0569bd40, 0x0626bd40, 0x06e3bd40, 0x07a0bd40,
                0x085dbd40, 0x091abd40, 0x09d7bd40, 0x0a94bd40, 0x0b51bd40, 0x0c0ebd40, 0x0ccbbd40, 0x0d88bd40, 0x0e45bd40, 0x0f02bd40, 0x0fbfbd40, 0x107cbd40, 0x1139bd40, 0x11f6bd40, 0x12b3bd40, 0x1370bd40,
                0x0000f8f0, 0x0000ff61, 0x0000ff62, 0x0000ff63, 0x0000ff64, 0x0000ff65, 0x0000ff66, 0x0000ff67, 0x0000ff68, 0x0000ff69, 0x0000ff6a, 0x0000ff6b, 0x0000ff6c, 0x0000ff6d, 0x0000ff6e, 0x0000ff6f,
                0x0000ff70, 0x0000ff71, 0x0000ff72, 0x0000ff73, 0x0000ff74, 0x0000ff75, 0x0000ff76, 0x0000ff77, 0x0000ff78, 0x0000ff79, 0x0000ff7a, 0x0000ff7b, 0x0000ff7c, 0x0000ff7d, 0x0000ff7e, 0x0000ff7f,
                0x0000ff80, 0x0000ff81, 0x0000ff82, 0x0000ff83, 0x0000ff84, 0x0000ff85, 0x0000ff86, 0x0000ff87, 0x0000ff88, 0x0000ff89, 0x0000ff8a, 0x0000ff8b, 0x0000ff8c, 0x0000ff8d, 0x0000ff8e, 0x0000ff8f,
                0x0000ff90, 0x0000ff91, 0x0000ff92, 0x0000ff93, 0x0000ff94, 0x0000ff95, 0x0000ff96, 0x0000ff97, 0x0000ff98, 0x0000ff99, 0x0000ff9a, 0x0000ff9b, 0x0000ff9c, 0x0000ff9d, 0x0000ff9e, 0x0000ff9f,
                0x142dbd40, 0x14eabd40, 0x15a7bd40, 0x1664bd40, 0x1721bd40, 0x17debd40, 0x189bbd40, 0x1958bd40, 0x1a15bd40, 0x1ad2bd40, 0x1b8f6540, 0x1bf40000, 0x1bf40000, 0x1bf4bd40, 0x1cb1bd40, 0x1d6e0000,
                0x1d6ebd40, 0x1e2bbd40, 0x1ee8bd40, 0x1fa5bd40, 0x2062bd40, 0x211fbd40, 0x21dcbd40, 0x2299bd40, 0x2356bd40, 0x2413bd40, 0x24d0bd40, 0x258dbd40, 0x264a0c40, 0x0000f8f1, 0x0000f8f2, 0x0000f8f3);
    }

    /**
     * Maps a S-JIS string to a UTF-16 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_sjistoucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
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
            return sjis2ucs2(lpOutput, cchOutput, lpInput, cchInput);
        } else {
            // String mode
            nLength = sjis2ucs2(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st16(lpOutput + nLength * 2, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a S-JIS string to a UTF-16 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int sjis2ucs2(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int c = 0;
        int r = 0;
        int idx = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0) {
            c = lds8(lpInput++) & 0xff;
            cchInput--;
            r = ld32(s_level1 + c * 4);
            if ((r & 0xffff0000) != 0) {
                if (cchInput == 0) {
                    break;
                }
                cchInput--;
                c = lds8(lpInput++) - r & 0xff;
                if (Integer.compareUnsigned(c, r >>> 8 & 0xff) < 0) {
                    idx = (r >>> 16 & 0xffff) + c;
                    r = Integer.compareUnsigned(idx, 19628 / 2) < 0 ? ldu16(s_level2 + idx * 2) : 0x30fb;
                } else {
                    r = 0x30fb;
                }
            }
            nRemain--;
            if (lpOutput != 0) {
                st16((lpOutput += 2) - 2, r & 0xffff);
            }
        }
        return cchOutput - nRemain;
    }

    /**
     * Maps a S-JIS string to a UTF-8 string
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int codecnv_sjistoutf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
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
            return sjis2utf8(lpOutput, cchOutput, lpInput, cchInput);
        } else {
            // String mode
            nLength = sjis2utf8(lpOutput, cchOutput - 1, lpInput, Libc.strlen(lpInput));
            if (lpOutput != 0) {
                st8(lpOutput + nLength, 0);
            }
            return nLength + 1;
        }
    }

    /**
     * Maps a S-JIS string to a UTF-8 string (inner)
     * @param[out] lpOutput Pointer to a buffer that receives the converted string
     * @param[in] cchOutput Size, in characters, of the buffer indicated by lpOutput
     * @param[in] lpInput Pointer to the character string to convert
     * @param[in] cchInput Size, in characters, of the buffer indicated by lpInput
     * @return The number of characters written to the buffer indicated by lpOutput
     */
    public static int sjis2utf8(int lpOutput, int cchOutput, int lpInput, int cchInput) {
        int nRemain = 0;
        int c = 0;
        int r = 0;
        int idx = 0;
        nRemain = cchOutput;
        while (cchInput != 0 && nRemain != 0) {
            c = lds8(lpInput++) & 0xff;
            cchInput--;
            r = ld32(s_level1 + c * 4);
            if ((r & 0xffff0000) != 0) {
                if (cchInput == 0) {
                    break;
                }
                cchInput--;
                c = lds8(lpInput++) - r & 0xff;
                if (Integer.compareUnsigned(c, r >>> 8 & 0xff) < 0) {
                    idx = (r >>> 16 & 0xffff) + c;
                    r = Integer.compareUnsigned(idx, 19628 / 2) < 0 ? ldu16(s_level2 + idx * 2) : 0x30fb;
                } else {
                    r = 0x30fb;
                }
            }
            if (Integer.compareUnsigned(r, 0x80) < 0) {
                nRemain--;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) r);
                }
            } else if (Integer.compareUnsigned(r, 0x800) < 0) {
                if (Integer.compareUnsigned(nRemain, 2) < 0) {
                    break;
                }
                nRemain -= 2;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (0xc0 + (r >>> 6 & 0x1f)));
                    st8(lpOutput++, (byte) (0x80 + (r >>> 0 & 0x3f)));
                }
            } else {
                if (Integer.compareUnsigned(nRemain, 3) < 0) {
                    break;
                }
                nRemain -= 3;
                if (lpOutput != 0) {
                    st8(lpOutput++, (byte) (0xe0 + (r >>> 12 & 0x0f)));
                    st8(lpOutput++, (byte) (0x80 + (r >>> 6 & 0x3f)));
                    st8(lpOutput++, (byte) (0x80 + (r >>> 0 & 0x3f)));
                }
            }
        }
        return cchOutput - nRemain;
    }
}
