// ported from np2kai: common/bmpdata.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bmpdata.c
 */
@SuppressWarnings("unused")
public final class Bmpdata {

    private Bmpdata() {}

    public static int bmpdata_getalign(int bi) {
        int ret = 0;
        int width = 0;
        int bit = 0;
        width = ldu8(bi + BMPINFO.biWidth) | ldu8(bi + BMPINFO.biWidth + 1) << 8 | ldu8(bi + BMPINFO.biWidth + 2) << 16 | ldu8(bi + BMPINFO.biWidth + 3) << 24;
        bit = ldu8(bi + BMPINFO.biBitCount) | ldu8(bi + BMPINFO.biBitCount + 1) << 8;
        ret = (width * bit + 7) / 8;
        ret = ret + 3 & ~3;
        return ret;
    }

    public static int bmpdata_getdatasize(int bi) {
        int height = 0;
        height = ldu8(bi + BMPINFO.biHeight) | ldu8(bi + BMPINFO.biHeight + 1) << 8 | ldu8(bi + BMPINFO.biHeight + 2) << 16 | ldu8(bi + BMPINFO.biHeight + 3) << 24;
        if (height < 0) {
            height = 0 - height;
        }
        return height * bmpdata_getalign(bi);
    }

    public static int bmpdata_sethead(int bf, int bi) {
        int ret = 0;
        int bit = 0;
        int pal = 0;
        L1: {
            ret = 0;
            if (bi == 0) {
                break L1;
            }
            ret = BMPFILE.SIZEOF + BMPINFO.SIZEOF;
            bit = ldu8(bi + BMPINFO.biBitCount) | ldu8(bi + BMPINFO.biBitCount + 1) << 8;
            if (Integer.compareUnsigned(bit, 8) < 0) {
                pal = ldu8(bi + BMPINFO.biClrUsed) | ldu8(bi + BMPINFO.biClrUsed + 1) << 8 | ldu8(bi + BMPINFO.biClrUsed + 2) << 16 | ldu8(bi + BMPINFO.biClrUsed + 3) << 24;
                pal = Integer.compareUnsigned(pal, 1 << bit) < 0 ? pal : 1 << bit;
                ret += pal * 4;
            }
            if (bf != 0) {
                Libc.memset(bf, 0, BMPFILE.SIZEOF);
                st8(bf + BMPFILE.bfType, 'B');
                st8(bf + BMPFILE.bfType + 1, 'M');
                st8(bf + BMPFILE.bfOffBits, ret & 0xff);
                st8(bf + BMPFILE.bfOffBits + 1, ret >>> 8 & 0xff);
                st8(bf + BMPFILE.bfOffBits + 2, ret >>> 16 & 0xff);
                st8(bf + BMPFILE.bfOffBits + 3, ret >>> 24);
            }
            ret += bmpdata_getdatasize(bi);
        }
        return ret;
    }

    public static int bmpdata_setinfo(int bi, int inf) {
        int ret = 0;
        int tmp = 0;
        L1: {
            ret = 0;
            if (bi == 0 || inf == 0) {
                break L1;
            }
            Libc.memset(bi, 0, BMPINFO.SIZEOF);
            st8(bi + BMPINFO.biSize, BMPINFO.SIZEOF);
            st8(bi + BMPINFO.biSize + 1, BMPINFO.SIZEOF >> 8);
            st8(bi + BMPINFO.biSize + 2, BMPINFO.SIZEOF >> 16);
            st8(bi + BMPINFO.biSize + 3, BMPINFO.SIZEOF >> 24);
            st8(bi + BMPINFO.biWidth, ld32(inf + BMPDATA.width) & 0xff);
            st8(bi + BMPINFO.biWidth + 1, ld32(inf + BMPDATA.width) >> 8 & 0xff);
            st8(bi + BMPINFO.biWidth + 2, ld32(inf + BMPDATA.width) >> 16 & 0xff);
            st8(bi + BMPINFO.biWidth + 3, ld32(inf + BMPDATA.width) >> 24 & 0xff);
            st8(bi + BMPINFO.biHeight, ld32(inf + BMPDATA.height) & 0xff);
            st8(bi + BMPINFO.biHeight + 1, ld32(inf + BMPDATA.height) >> 8 & 0xff);
            st8(bi + BMPINFO.biHeight + 2, ld32(inf + BMPDATA.height) >> 16 & 0xff);
            st8(bi + BMPINFO.biHeight + 3, ld32(inf + BMPDATA.height) >> 24 & 0xff);
            st8(bi + BMPINFO.biPlanes, 1);
            st8(bi + BMPINFO.biPlanes + 1, 1 >> 8);
            st8(bi + BMPINFO.biBitCount, ld32(inf + BMPDATA.bpp) & 0xff);
            st8(bi + BMPINFO.biBitCount + 1, ld32(inf + BMPDATA.bpp) >> 8 & 0xff);
            // STOREINTELDWORD(bi->biCompression, BI_RGB);
            ret = bmpdata_getdatasize(bi);
            st8(bi + BMPINFO.biSizeImage, ret & 0xff);
            st8(bi + BMPINFO.biSizeImage + 1, ret >>> 8 & 0xff);
            st8(bi + BMPINFO.biSizeImage + 2, ret >>> 16 & 0xff);
            st8(bi + BMPINFO.biSizeImage + 3, ret >>> 24);
            // STOREINTELDWORD(bi->biXPelsPerMeter, 0);
            // STOREINTELDWORD(bi->biYPelsPerMeter, 0);
            if (ld32(inf + BMPDATA.bpp) <= 8) {
                tmp = 1 << ld32(inf + BMPDATA.bpp);
                st8(bi + BMPINFO.biClrUsed, tmp & 0xff);
                st8(bi + BMPINFO.biClrUsed + 1, tmp >>> 8 & 0xff);
                st8(bi + BMPINFO.biClrUsed + 2, tmp >>> 16 & 0xff);
                st8(bi + BMPINFO.biClrUsed + 3, tmp >>> 24);
                st8(bi + BMPINFO.biClrImportant, tmp & 0xff);
                st8(bi + BMPINFO.biClrImportant + 1, tmp >>> 8 & 0xff);
                st8(bi + BMPINFO.biClrImportant + 2, tmp >>> 16 & 0xff);
                st8(bi + BMPINFO.biClrImportant + 3, tmp >>> 24);
            }
        }
        return ret;
    }

    public static int bmpdata_getinfo(int bi, int inf) {
        int tmp = 0;
        int width = 0;
        int height = 0;
        L1: {
            if (bi == 0 || inf == 0) {
                break L1;
            }
            tmp = ldu8(bi + BMPINFO.biSize) | ldu8(bi + BMPINFO.biSize + 1) << 8 | ldu8(bi + BMPINFO.biSize + 2) << 16 | ldu8(bi + BMPINFO.biSize + 3) << 24;
            if (tmp != BMPINFO.SIZEOF) {
                break L1;
            }
            tmp = ldu8(bi + BMPINFO.biPlanes) | ldu8(bi + BMPINFO.biPlanes + 1) << 8;
            if (tmp != 1) {
                break L1;
            }
            tmp = ldu8(bi + BMPINFO.biCompression) | ldu8(bi + BMPINFO.biCompression + 1) << 8 | ldu8(bi + BMPINFO.biCompression + 2) << 16 | ldu8(bi + BMPINFO.biCompression + 3) << 24;
            if (tmp != 0) {
                break L1;
            }
            width = ldu8(bi + BMPINFO.biWidth) | ldu8(bi + BMPINFO.biWidth + 1) << 8 | ldu8(bi + BMPINFO.biWidth + 2) << 16 | ldu8(bi + BMPINFO.biWidth + 3) << 24;
            height = ldu8(bi + BMPINFO.biHeight) | ldu8(bi + BMPINFO.biHeight + 1) << 8 | ldu8(bi + BMPINFO.biHeight + 2) << 16 | ldu8(bi + BMPINFO.biHeight + 3) << 24;
            if (width <= 0 || height == 0) {
                break L1;
            }
            st32(inf + BMPDATA.width, width);
            st32(inf + BMPDATA.height, height);
            st32(inf + BMPDATA.bpp, ldu8(bi + BMPINFO.biBitCount) | ldu8(bi + BMPINFO.biBitCount + 1) << 8);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static int bmpdata_lzx(int level, int dstsize, int dat) {
        int ret = 0;
        int ptr = 0;
        int ctrl = 0;
        int bit = 0;
        int mask = 0;
        int tmp = 0;
        int pos = 0;
        int leng = 0;
        L1: {
            ret = 0;
            if (dat == 0) {
                return 0;
            }
            ret = Libc.malloc(dstsize);
            if (ret == 0) {
                break L1;
            }
            ptr = ret;
            ctrl = 0;
            bit = 0;
            mask = (1 << level) - 1;
            while (dstsize > 0) {
                if (bit == 0) {
                    ctrl = ldu8(dat++);
                    bit = 0x80;
                }
                if ((ctrl & bit) != 0) {
                    tmp = ldu8(dat++);
                    tmp <<= 8;
                    tmp |= ldu8(dat++);
                    pos = 0xffffffff - (tmp >>> level);
                    leng = (tmp & mask) + 1;
                    leng = leng < dstsize ? leng : dstsize;
                    dstsize -= leng;
                    while (leng-- != 0) {
                        st8(ptr, ldu8(ptr + pos));
                        ptr++;
                    }
                } else {
                    st8(ptr++, ldu8(dat++));
                    dstsize--;
                }
                bit = bit >> 1;
            }
        }
        return ret;
    }

    public static int bmpdata_solvedata(int dat) {
        int dstsize = 0;
        if (dat == 0) {
            return 0;
        }
        dstsize = ldu8(dat) + (ldu8(dat + 1) << 8) + (ldu8(dat + 2) << 16);
        return bmpdata_lzx(ldu8(dat + 3), dstsize, dat + 4);
    }
}
