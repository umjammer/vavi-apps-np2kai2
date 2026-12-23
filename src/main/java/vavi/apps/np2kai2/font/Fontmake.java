// ported from np2kai: font/fontmake.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.codecnv.Sjisucs2;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.common.Parts;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;
import vavi.apps.np2kai2.struct.JISPAIR;
import vavi.apps.np2kai2.struct._FNTDAT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontmake.c
 */
@SuppressWarnings("unused")
public final class Fontmake {

    private Fontmake() {}

    public static final int fntinf = alloc(BMPDATA.SIZEOF, 4);
    public static final int fntpal = alloc(8, 4);
    public static final int deltable = alloc(50, 4);
    public static final int jis7883 = alloc(4 * JISPAIR.SIZEOF, 4);
    public static final int jis8390 = alloc(22 * JISPAIR.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        st32(fntinf + BMPDATA.width, 2048);
        st32(fntinf + BMPDATA.height, 2048);
        st32(fntinf + BMPDATA.bpp, 1);
        init8(fntpal, 0x00, 0x00, 0x00, 0x00, 0xff, 0xff, 0xff, 0x00);
        init8(deltable,
                0x0f, 0x5f, 0, 0x01, 0x10, 0x1a, 0x21, 0x3b, 0x41, 0x5b, 0x5f, 0, 0x54, 0x5f, 0, 0x57,
                0x5f, 0, 0x19, 0x21, 0x39, 0x5f, 0, 0x22, 0x31, 0x52, 0x5f, 0, 0x01, 0x5f, 0, 0x01,
                0x5f, 0, 0x01, 0x5f, 0, 0x01, 0x5f, 0, 0x01, 0x5f, 0, 0x1f, 0x20, 0x37, 0x3f, 0x5d,
                0x5f);
        st16(jis7883 + JISPAIR.jis1, 0x3646);
        st16(jis7883 + JISPAIR.jis2, 0x7421);
        st16(jis7883 + 1 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x4b6a);
        st16(jis7883 + 1 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x7422);
        st16(jis7883 + 2 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x4d5a);
        st16(jis7883 + 2 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x7423);
        st16(jis7883 + 3 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x596a);
        st16(jis7883 + 3 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x7424);
        st16(jis8390 + JISPAIR.jis1, 0x724d);
        st16(jis8390 + JISPAIR.jis2, 0x3033);
        st16(jis8390 + 1 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x7274);
        st16(jis8390 + 1 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3229);
        st16(jis8390 + 2 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x695a);
        st16(jis8390 + 2 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3342);
        st16(jis8390 + 3 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5978);
        st16(jis8390 + 3 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3349);
        st16(jis8390 + 4 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x635e);
        st16(jis8390 + 4 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3376);
        st16(jis8390 + 5 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5e75);
        st16(jis8390 + 5 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3443);
        st16(jis8390 + 6 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6b5d);
        st16(jis8390 + 6 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3452);
        st16(jis8390 + 7 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x7074);
        st16(jis8390 + 7 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x375b);
        st16(jis8390 + 8 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6268);
        st16(jis8390 + 8 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x395c);
        st16(jis8390 + 9 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6922);
        st16(jis8390 + 9 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3c49);
        st16(jis8390 + 10 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x7057);
        st16(jis8390 + 10 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x3f59);
        st16(jis8390 + 11 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6c4d);
        st16(jis8390 + 11 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4128);
        st16(jis8390 + 12 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5464);
        st16(jis8390 + 12 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x445b);
        st16(jis8390 + 13 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x626a);
        st16(jis8390 + 13 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4557);
        st16(jis8390 + 14 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5b6d);
        st16(jis8390 + 14 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x456e);
        st16(jis8390 + 15 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5e39);
        st16(jis8390 + 15 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4573);
        st16(jis8390 + 16 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6d6e);
        st16(jis8390 + 16 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4676);
        st16(jis8390 + 17 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6a24);
        st16(jis8390 + 17 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4768);
        st16(jis8390 + 18 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5b58);
        st16(jis8390 + 18 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4930);
        st16(jis8390 + 19 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x5056);
        st16(jis8390 + 19 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4b79);
        st16(jis8390 + 20 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x692e);
        st16(jis8390 + 20 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4c79);
        st16(jis8390 + 21 * JISPAIR.SIZEOF + JISPAIR.jis1, 0x6446);
        st16(jis8390 + 21 * JISPAIR.SIZEOF + JISPAIR.jis2, 0x4f36);
    }

    public static int cnvjis(int jis, int tbl, int tblsize) {
        int tblterm = 0;
        tblterm = tbl + tblsize;
        while (tbl < tblterm) {
            if (jis == ldu16(tbl + JISPAIR.jis1)) {
                return ldu16(tbl + JISPAIR.jis2);
            } else if (jis == ldu16(tbl + JISPAIR.jis2)) {
                return ldu16(tbl + JISPAIR.jis1);
            }
            tbl += JISPAIR.SIZEOF;
        }
        return jis;
    }

    public static int ispc98jis(int jis) {
        int p = 0;
        int tmp = 0;
        switch (jis >> 8) {
        case 0x22:
        case 0x23:
        case 0x24:
        case 0x25:
        case 0x26:
        case 0x27:
        case 0x28:
        case 0x29:
        case 0x2a:
        case 0x2b:
        case 0x2c:
        case 0x2d:
            p = deltable;
            tmp = (jis >> 8) - 0x22;
            while (tmp != 0) {
                tmp--;
                while (ldu8(p++) != 0) {
                }
            }
            tmp = (jis & 0xff) - 0x20;
            while (ldu8(p) != 0) {
                if (Integer.compareUnsigned(tmp, ldu8(p)) >= 0 && Integer.compareUnsigned(tmp, ldu8(p + 1)) < 0) {
                    return 1 == 0 ? 1 : 0;
                }
                p += 2;
            }
            break;
        case 0x4f:
            tmp = jis & 0xff;
            if (Integer.compareUnsigned(tmp, 0x54) >= 0) {
                return 1 == 0 ? 1 : 0;
            }
            break;
        case 0x7c:
            tmp = jis & 0xff;
            if (tmp == 0x6f || tmp == 0x70) {
                return 1 == 0 ? 1 : 0;
            }
            break;
        case 0x2e:
        case 0x2f:
        case 0x74:
        case 0x75:
        case 0x76:
        case 0x77:
        case 0x78:
        case 0x7d:
        case 0x7e:
        case 0x7f:
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void setank(int ptr, int fnt, int from, int to) {
        final int fp = enter(16);
        final int work = fp + 0;
        int dat = 0;
        int p = 0;
        int q = 0;
        int width = 0;
        int height = 0;
        int bit = 0;
        int i = 0;
        final int oemwork = fp + 4;
        ptr += (2048 * (2048 / 8) + from);
        st8(work + 1, 0);
        while (Integer.compareUnsigned(from, to) < 0) {
            st8(work, (byte) from);
            Sjisucs2.codecnv_sjistoutf8(oemwork, 4 / 1, work, 0xffffffff);
            dat = Fontmng.fontmng_get(fnt, oemwork);
            if (dat != 0) {
                width = ld32(dat + _FNTDAT.width) < 8 ? ld32(dat + _FNTDAT.width) : 8;
                height = ld32(dat + _FNTDAT.height) < 16 ? ld32(dat + _FNTDAT.height) : 16;
                p = dat + 1 * _FNTDAT.SIZEOF;
                q = ptr;
                while (height > 0) {
                    height--;
                    q -= 256;
                    bit = 0xff;
                    for (i = 0; i < width; i++) {
                        if (ldu8(p + i) != 0) {
                            bit = (bit ^ 0x80 >> i) & 0xff;
                        }
                    }
                    st8(q, bit);
                    p += ld32(dat + _FNTDAT.width);
                }
            }
            from++;
            ptr++;
        }
        leave(fp + 16);
    }

    public static void patchank(int ptr, int fnt, int from) {
        int r = 0;
        int y = 0;
        ptr += (2048 * (2048 / 8) + from);
        r = 0x20;
        do {
            y = 16;
            do {
                ptr -= 256;
                st8(ptr, ~ldu8(fnt++) & 0xff);
            } while (--y != 0);
            ptr += 4097;
        } while (--r != 0);
    }

    public static void setjis(int ptr, int fnt) {
        final int fp = enter(16);
        final int work = fp + 0;
        int h = 0;
        int l = 0;
        int jis = 0;
        int sjis = 0;
        int dat = 0;
        int p = 0;
        int q = 0;
        int width = 0;
        int height = 0;
        int bit = 0;
        int i = 0;
        final int oemwork = fp + 4;
        st8(work + 2, 0);
        ptr += 389122;
        for (h = 0x2100; h < 0x8000; h = h + 0x100 & 0xffff) {
            for (l = 0x21; l < 0x7f; l = l + 1 & 0xffff) {
                jis = h + l & 0xffff;
                if (ispc98jis(jis) != 0) {
                    jis = cnvjis(jis, jis7883, 4 * JISPAIR.SIZEOF);
                    jis = cnvjis(jis, jis8390, 22 * JISPAIR.SIZEOF);
                    sjis = Parts.jis2sjis(jis);
                    st8(work, (byte) (sjis >>> 8 & 0xff));
                    st8(work + 1, (byte) (sjis & 0xff));
                    Sjisucs2.codecnv_sjistoutf8(oemwork, 4 / 1, work, 0xffffffff);
                    dat = Fontmng.fontmng_get(fnt, oemwork);
                    if (dat != 0) {
                        width = ld32(dat + _FNTDAT.width) < 16 ? ld32(dat + _FNTDAT.width) : 16;
                        height = ld32(dat + _FNTDAT.height) < 16 ? ld32(dat + _FNTDAT.height) : 16;
                        p = dat + 1 * _FNTDAT.SIZEOF;
                        q = ptr;
                        while (height > 0) {
                            height--;
                            q -= 256;
                            bit = 0xffff;
                            for (i = 0; i < width; i++) {
                                if (ldu8(p + i) != 0) {
                                    bit = (bit ^ 0x8000 >> i) & 0xffff;
                                }
                            }
                            st8(q, bit >> 8);
                            st8(q + 1, bit & 0xff);
                            p += ld32(dat + _FNTDAT.width);
                        }
                    }
                }
                ptr -= 4096;
            }
            ptr += 385026;
        }
        leave(fp + 16);
    }

    public static void patchextank(int ptr, int fnt, int pos) {
        int r = 0;
        ptr += ((0x80 - 0x21) * 16 * (2048 / 8) + pos * 2);
        r = 0x5e * 16;
        do {
            ptr -= 256;
            st8(ptr, ~ldu8(fnt++) & 0xff);
        } while (--r != 0);
    }

    public static void patchextfnt(int ptr, int fnt) {
        // 2c24-2c6f
        int r = 0;
        ptr += 376856;
        r = 0x4c * 16;
        do {
            ptr -= 256;
            st8(ptr, ~ldu8(fnt) & 0xff);
            st8(ptr + 1, ~ldu8(fnt + 1) & 0xff);
            fnt += 2;
        } while (--r != 0);
    }

    /**
     * 文字コピー
     */
    public static void copyglyph(int ptr, int srccode, int srcwidth, int dstcode, int dstwidth, int copyflag) {
        final int fp = enter(32);
        int i = 0;
        int stride = 2048 / 8;
        int stridedst = 2048 / 8;
        final int reversebuf = fp + 0;
        int srcptr = 0;
        int dstptr = 0;
        int dstptrbase = 0;
        if (Integer.compareUnsigned(srccode, 0xff) <= 0) {
            srcptr = ptr + 520192 + srccode;
        } else {
            int jisy = srccode & 0xff;
            int jisx = (srccode >>> 8 & 0xff) - 0x20;
            srcptr = ptr + (2048 / 16 - 1 - jisy) * (2048 / 8 * 16) + jisx * 2;
        }
        if (Integer.compareUnsigned(dstcode, 0xff) <= 0) {
            dstptr = ptr + 520192 + dstcode;
        } else {
            int jisy = dstcode & 0xff;
            int jisx = (dstcode >>> 8 & 0xff) - 0x20;
            dstptr = ptr + (2048 / 16 - 1 - jisy) * (2048 / 8 * 16) + jisx * 2;
        }
        dstptrbase = dstptr;
        if ((copyflag & 0x40) != 0) {
            Libc.memset(reversebuf, 0xff, 32);
            if (srcwidth == 8) {
                int tmp = 0;
                int bitstate = 0xff;
                for (i = 0; i < 16; i++) {
                    tmp = ldu8(srcptr);
                    tmp = (tmp & 0x0f) << 4 | tmp >> 4 & 0x0f;
                    tmp = (tmp & 0x33) << 2 | tmp >> 2 & 0x33;
                    tmp = (tmp & 0x55) << 1 | tmp >> 1 & 0x55;
                    bitstate = bitstate & tmp;
                    st8(reversebuf + i * 2, tmp);
                    srcptr += stride;
                }
                if ((bitstate & 0x01) != 0) {
                    // 右端が空いていれば1pxずらす
                    for (i = 0; i < 16; i++) {
                        st8(reversebuf + i * 2, ldu8(reversebuf + i * 2) >> 1 | 0x80);
                    }
                }
            } else if (srcwidth == 16) {
                int tmp = 0;
                int bitstate = 0xffff;
                for (i = 0; i < 16; i++) {
                    tmp = ldu16(srcptr);
                    tmp = (tmp & 0x00ff) << 8 | tmp >> 8 & 0x00ff;
                    tmp = (tmp & 0x0f0f) << 4 | tmp >> 4 & 0x0f0f;
                    tmp = (tmp & 0x3333) << 2 | tmp >> 2 & 0x3333;
                    tmp = (tmp & 0x5555) << 1 | tmp >> 1 & 0x5555;
                    bitstate = bitstate & tmp;
                    st8(reversebuf + i * 2, tmp >> 8 & 0xff);
                    st8(reversebuf + (i * 2 + 1), tmp & 0xff);
                    srcptr += stride;
                }
                if ((bitstate & 0x0001) != 0) {
                    // 右端が空いていれば1pxずらす
                    for (i = 0; i < 16; i++) {
                        st16(reversebuf + i * 2, ldu16(reversebuf + i * 2) >> 1 | 0x8000);
                    }
                }
            }
            srcptr = reversebuf;
            stride = 2;
        }
        if (srcwidth == 8 && dstwidth == 8) {
            // 半角→半角
            for (i = 0; i < 16; i++) {
                st8(dstptr, ldu8(srcptr));
                srcptr += stride;
                dstptr += stridedst;
            }
        } else if (srcwidth == 16 && dstwidth == 16) {
            // 全角→全角
            for (i = 0; i < 16; i++) {
                st8(dstptr, ldu8(srcptr));
                st8(dstptr + 1, ldu8(srcptr + 1));
                srcptr += stride;
                dstptr += stridedst;
            }
        } else if (srcwidth == 8 && dstwidth == 16) {
            // 半角→全角（右側空白）
            for (i = 0; i < 16; i++) {
                st8(dstptr, ldu8(srcptr));
                st8(dstptr + 1, 0xff);
                srcptr += stride;
                dstptr += stridedst;
            }
        } else if (srcwidth == 16 && dstwidth == 8) {
            // 全角→半角
            if ((copyflag & 0x1) != 0) {
                // 左側のみ
                for (i = 0; i < 16; i++) {
                    st8(dstptr, ldu8(srcptr));
                    srcptr += stride;
                    dstptr += stridedst;
                }
            } else if ((copyflag & 0x2) != 0) {
                // 右側のみ
                for (i = 0; i < 16; i++) {
                    st8(dstptr, ldu8(srcptr + 1));
                    srcptr += stride;
                    dstptr += stridedst;
                }
            } else if ((copyflag & (0x4 | 0x8)) != 0) {
                // データがあるX座標を起点
                int beginX = 0;
                int endX = 0;
                int bitstate = 0xffff;
                int bitstateTmp = 0;
                int srcptr2 = srcptr;
                for (i = 0; i < 16; i++) {
                    bitstate = bitstate & (ldu8(srcptr2) << 8 | ldu8(srcptr2 + 1));
                    srcptr2 += stride;
                }
                bitstateTmp = bitstate;
                for (beginX = 0; beginX < 16; beginX++) {
                    if ((bitstateTmp & 0x8000) == 0) {
                        break;
                    }
                    bitstateTmp = bitstateTmp << 1 & 0xffff;
                }
                endX = 16;
                bitstateTmp = bitstate;
                for (endX = 16; endX > beginX; endX--) {
                    if ((bitstateTmp & 0x1) == 0) {
                        break;
                    }
                    bitstateTmp = bitstateTmp >> 1;
                }
                if ((copyflag & 0x8) != 0) {
                    beginX -= 8 - (endX - beginX);
                    // 右揃えにする
                    if (beginX < 0) {
                        beginX = 0;
                    }
                } else {
                    if (endX - beginX < 8 && beginX > 0) {
                        beginX--;
                    }
                }
                for (i = 0; i < 16; i++) {
                    int src1 = ldu8(srcptr);
                    int src2 = ldu8(srcptr + 1);
                    if (beginX < 8) {
                        src1 = src1 << beginX & 0xff;
                        src1 = (src1 | src2 >> 8 - beginX) & 0xff;
                    } else {
                        src1 = src2 << beginX - 8 & 0xff;
                        src1 = (src1 | 0xff >> 8 - (beginX - 8)) & 0xff;
                    }
                    st8(dstptr, src1);
                    srcptr += stride;
                    dstptr += stridedst;
                }
            } else {
                // 半幅化
                for (i = 0; i < 16; i++) {
                    int src1 = ldu8(srcptr);
                    int src2 = ldu8(srcptr + 1);
                    src1 = src1 & src1 >> 1;
                    src1 = src1 & 0x55;
                    src2 = src2 & src2 >> 1;
                    src2 = src2 & 0x55;
                    st8(dstptr, src1 << 1 & 0x80 | src1 << 2 & 0x40 | src1 << 3 & 0x20 | src1 << 4 & 0x10 | src2 >> 3 & 0x08 | src2 >> 2 & 0x04 | src2 >> 1 & 0x02 | src2 >> 0 & 0x01);
                    srcptr += stride;
                    dstptr += stridedst;
                }
            }
        }
        dstptr = dstptrbase;
        if ((copyflag & 0x10) != 0) {
            dstptr += stridedst * 14;
            if (dstwidth == 16) {
                dstptr++;
            }
            st8(dstptr, ldu8(dstptr) & 0xfa);
            st8(dstptr, ldu8(dstptr) | 0x02);
            dstptr += stridedst;
            st8(dstptr, ldu8(dstptr) & 0xfa);
            st8(dstptr, ldu8(dstptr) | 0x02);
        } else if ((copyflag & 0x20) != 0) {
            dstptr += stridedst * 12;
            if (dstwidth == 16) {
                dstptr++;
            }
            st8(dstptr, ldu8(dstptr) & 0xfd);
            st8(dstptr, ldu8(dstptr) | 0x05);
            dstptr += stridedst;
            st8(dstptr, ldu8(dstptr) & 0xfa);
            st8(dstptr, ldu8(dstptr) | 0x02);
            dstptr += stridedst;
            st8(dstptr, ldu8(dstptr) & 0xfa);
            st8(dstptr, ldu8(dstptr) | 0x02);
            dstptr += stridedst;
            st8(dstptr, ldu8(dstptr) & 0xfd);
            st8(dstptr, ldu8(dstptr) | 0x05);
        }
        dstptr = dstptrbase;
        if ((copyflag & 0x80) != 0) {
            Libc.memset(reversebuf, 0xff, 32);
            if (dstwidth == 8) {
                int tmp = 0;
                int bitstate = 0xff;
                int bitsame = 0x00;
                for (i = 0; i < 16; i++) {
                    tmp = ldu8(dstptr);
                    bitstate = bitstate & tmp;
                    bitsame = (bitsame | tmp ^ tmp << 1) & 0xff;
                    dstptr += stridedst;
                }
                if ((bitstate & 0x01) != 0) {
                } else if ((bitstate & 0xc0) == 0xc0) {
                    // 左端が2px空いていれば左へ1pxずらす
                    dstptr = dstptrbase;
                    for (i = 0; i < 16; i++) {
                        st8(dstptr, (ldu8(dstptr) << 1 | 0x01) & 0xff);
                        dstptr += stridedst;
                    }
                } else {
                    // 中央に同じ内容が連続していたらそこを削る
                    dstptr = dstptrbase;
                    if ((bitsame & 0x08) == 0) {
                        for (i = 0; i < 16; i++) {
                            tmp = ldu8(dstptr);
                            tmp = tmp & 0xf0 | (tmp & 0x7) << 1 | 0x01;
                            st8(dstptr, tmp);
                            dstptr += stridedst;
                        }
                    } else if ((bitsame & 0x10) == 0) {
                        for (i = 0; i < 16; i++) {
                            tmp = ldu8(dstptr);
                            tmp = tmp & 0xe0 | (tmp & 0xf) << 1 | 0x01;
                            st8(dstptr, tmp);
                            dstptr += stridedst;
                        }
                    }
                }
            } else if (srcwidth == 16) {
            }
        }
        leave(fp + 32);
    }

    public static void makepc98bmp(int filename, int fontface) {
        final int fp = enter(64);
        int fnt = 0;
        final int bf = fp + 0;
        int size = 0;
        final int bi = fp + 16;
        int ptr = 0;
        int fh = 0;
        int r = 0;
        int i = 0;
        L3: {
            L2: {
                L1: {
                    fnt = Fontmng.fontmng_create(16, 0, fontface);
                    if (fnt == 0) {
                        break L3;
                    }
                    size = Bmpdata.bmpdata_setinfo(bi, fntinf);
                    Bmpdata.bmpdata_sethead(bf, bi);
                    ptr = Libc.malloc(size);
                    if (ptr == 0) {
                        break L2;
                    }
                    Libc.memset(ptr, 0xff, size);
                    setank(ptr, fnt, 0x20, 0x7f);
                    setank(ptr, fnt, 0xa1, 0xe0);
                    patchank(ptr, Fontdata_res.fontdata_16, 0x00);
                    patchank(ptr, Fontdata_res.fontdata_16 + 512, 0x80);
                    patchank(ptr, Fontdata_res.fontdata_16 + 1024, 0xe0);
                    setjis(ptr, fnt);
                    patchextank(ptr, Fontdata_res.fontdata_2b, 0x0b);
                    patchextfnt(ptr, Fontdata_res.fontdata_2c);
                    // ねこー内蔵代替フォント
                    // 指定フォントから擬似的に生成
                    copyglyph(ptr, 0x315f, 16, 0xf1, 8, 0);
                    // 円
                    copyglyph(ptr, 0x472f, 16, 0xf2, 8, 0);
                    // 年
                    copyglyph(ptr, 0x376e, 16, 0xf3, 8, 0);
                    // 月
                    copyglyph(ptr, 0x467c, 16, 0xf4, 8, 0);
                    // 日
                    copyglyph(ptr, 0x3b7e, 16, 0xf5, 8, 0);
                    // 時
                    copyglyph(ptr, 0x4a2c, 16, 0xf6, 8, 0);
                    // 分
                    copyglyph(ptr, 0x4943, 16, 0xf7, 8, 0);
                    // 秒
                    for (i = 0; i < 0x7f - 0x21; i++) {
                        copyglyph(ptr, 0x21 + i, 8, 0x2921 + i, 8, 0);
                    }
                    for (i = 0x20; i < 0x39; i++) {
                        copyglyph(ptr, 0x21 + i, 8, 0x2921 + i, 8, 0x80);
                    }
                    for (i = 0x40; i < 0x59; i++) {
                        copyglyph(ptr, 0x21 + i, 8, 0x2921 + i, 8, 0x80);
                    }
                    for (i = 0; i < 0x60 - 0x21; i++) {
                        copyglyph(ptr, 0xa1 + i, 8, 0x2a21 + i, 8, 0);
                    }
                    copyglyph(ptr, 0x2570, 16, 0x2a60, 8, 0);
                    // ヰ
                    copyglyph(ptr, 0x2571, 16, 0x2a61, 8, 0);
                    // ヱ
                    copyglyph(ptr, 0x256e, 16, 0x2a62, 8, 0);
                    // ヮ
                    copyglyph(ptr, 0x2575, 16, 0x2a63, 8, 0);
                    // ヵ
                    copyglyph(ptr, 0x2576, 16, 0x2a64, 8, 0);
                    // ヶ
                    copyglyph(ptr, 0xb3, 8, 0x2a65, 8, 0x10);
                    // ヴ
                    for (i = 0; i < 15; i++) {
                        // ガ行、ザ行、ダ行
                        copyglyph(ptr, 0xb6 + i, 8, 0x2a66 + i, 8, 0x10);
                    }
                    for (i = 0; i < 5; i++) {
                        // バ行、パ行
                        copyglyph(ptr, 0xca + i, 8, 0x2a75 + i * 2, 8, 0x10);
                        copyglyph(ptr, 0xca + i, 8, 0x2a75 + i * 2 + 1, 8, 0x20);
                    }
                    copyglyph(ptr, 0x214c, 16, 0x2b74, 8, 0x8);
                    // 〔
                    copyglyph(ptr, 0x214d, 16, 0x2b75, 8, 0x4);
                    // 〕
                    copyglyph(ptr, 0x2152, 16, 0x2b76, 8, 0x8);
                    // 〈
                    copyglyph(ptr, 0x2153, 16, 0x2b77, 8, 0x4);
                    // 〉
                    copyglyph(ptr, 0x2154, 16, 0x2b78, 8, 0x8);
                    // 《
                    copyglyph(ptr, 0x2155, 16, 0x2b79, 8, 0x4);
                    // 》
                    copyglyph(ptr, 0x2158, 16, 0x2b7a, 8, 0x8);
                    // 『
                    copyglyph(ptr, 0x2159, 16, 0x2b7b, 8, 0x4);
                    // 』
                    copyglyph(ptr, 0x215a, 16, 0x2b7c, 8, 0x8);
                    // 【
                    copyglyph(ptr, 0x215b, 16, 0x2b7d, 8, 0x4);
                    // 】
                    copyglyph(ptr, '-', 8, 0x2b7e, 8, 0);
                    copyglyph(ptr, '/', 8, 0xfc, 8, 0x40);
                    // バックスラッシュ
                    fh = Dosio.file_create(filename);
                    if (fh == 0) {
                        break L1;
                    }
                    r = Dosio.file_write(fh, bf, BMPFILE.SIZEOF) == BMPFILE.SIZEOF && Dosio.file_write(fh, bi, BMPINFO.SIZEOF) == BMPINFO.SIZEOF && Dosio.file_write(fh, fntpal, 8) == 8 && Dosio.file_write(fh, ptr, size) == size ? 1 : 0;
                    Dosio.file_close(fh);
                    if (r == 0) {
                        Dosio.file_delete(filename);
                    }
                }
                Libc.free(ptr);
            }
            Fontmng.fontmng_destroy(fnt);
        }
        leave(fp + 64);
        return;
    }
}
