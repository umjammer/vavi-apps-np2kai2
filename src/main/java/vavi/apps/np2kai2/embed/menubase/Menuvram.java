// ported from np2kai: embed/menubase/menuvram.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.embed.Vramhdl;
import vavi.apps.np2kai2.embed.Vrammix;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.MENURES;
import vavi.apps.np2kai2.struct.MENURES2;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct.RESPUT;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menuvram.c
 */
@SuppressWarnings("unused")
public final class Menuvram {

    private Menuvram() {}

    public static final int menucolor = alloc(52, 4);
    public static final int __pat = alloc(64, 4);
    public static final int menucolor16 = alloc(26, 4);
    public static final int __rsft = alloc(12, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(menucolor, 0xffffff, 0xffffff, 0xc0c0c0, 0x808080, 0x000000, 0xe0e0e0, 0xc0c0c0, 0x000000, 0x808080, 0xffffff, 0xc0c0c0, 0xffffff, 0x000080);
        init8(__pat,
                0x00, 0x00, 0x00, 0x00, 0x11, 0x00, 0x00, 0x00, 0x11, 0x00, 0x44, 0x00, 0x55, 0x00, 0x44, 0x00,
                0x55, 0x00, 0x55, 0x00, 0x55, 0x22, 0x55, 0x00, 0x55, 0x22, 0x55, 0x88, 0x55, 0xaa, 0x55, 0x88,
                0x55, 0xaa, 0x55, 0xaa, 0x77, 0xaa, 0x55, 0xaa, 0x77, 0xaa, 0xdd, 0xaa, 0xff, 0xaa, 0xdd, 0xaa,
                0xff, 0xaa, 0xff, 0xaa, 0xff, 0xbb, 0xff, 0xaa, 0xff, 0xbb, 0xff, 0xee, 0xff, 0xff, 0xff, 0xee);
        init16(menucolor16, (0xffffff & 0x0000f8) >> 3 | (0xffffff & 0x00fc00) >> 5 | (0xffffff & 0xf80000) >> 8, (0xffffff & 0x0000f8) >> 3 | (0xffffff & 0x00fc00) >> 5 | (0xffffff & 0xf80000) >> 8, (0xc0c0c0 & 0x0000f8) >> 3 | (0xc0c0c0 & 0x00fc00) >> 5 | (0xc0c0c0 & 0xf80000) >> 8, (0x808080 & 0x0000f8) >> 3 | (0x808080 & 0x00fc00) >> 5 | (0x808080 & 0xf80000) >> 8, (0x000000 & 0x0000f8) >> 3 | (0x000000 & 0x00fc00) >> 5 | (0x000000 & 0xf80000) >> 8, (0xe0e0e0 & 0x0000f8) >> 3 | (0xe0e0e0 & 0x00fc00) >> 5 | (0xe0e0e0 & 0xf80000) >> 8, (0xc0c0c0 & 0x0000f8) >> 3 | (0xc0c0c0 & 0x00fc00) >> 5 | (0xc0c0c0 & 0xf80000) >> 8, (0x000000 & 0x0000f8) >> 3 | (0x000000 & 0x00fc00) >> 5 | (0x000000 & 0xf80000) >> 8, (0x808080 & 0x0000f8) >> 3 | (0x808080 & 0x00fc00) >> 5 | (0x808080 & 0xf80000) >> 8, (0xffffff & 0x0000f8) >> 3 | (0xffffff & 0x00fc00) >> 5 | (0xffffff & 0xf80000) >> 8, (0xc0c0c0 & 0x0000f8) >> 3 | (0xc0c0c0 & 0x00fc00) >> 5 | (0xc0c0c0 & 0xf80000) >> 8, (0xffffff & 0x0000f8) >> 3 | (0xffffff & 0x00fc00) >> 5 | (0xffffff & 0xf80000) >> 8, (0x000080 & 0x0000f8) >> 3 | (0x000080 & 0x00fc00) >> 5 | (0x000080 & 0xf80000) >> 8);
        init32(__rsft, 1, 7, 12);
    }

    public static int resputprepare(int vram, int res, int pt, int rp) {
        int width = 0;
        int height = 0;
        int step = 0;
        int pos = 0;
        L1: {
            if (vram == 0 || res == 0) {
                break L1;
            }
            width = ld32(res + MENURES2.width);
            height = ld32(res + MENURES2.height);
            step = 0;
            pos = ld32(pt + POINT_T.x);
            if (pos < 0) {
                width += pos;
                step += pos;
                pos = 0;
            }
            st32(rp + RESPUT.pos, pos * ld32(vram + _VRAMHDL.xalign));
            pos = ld32(vram + _VRAMHDL.width) - pos;
            if (width > pos) {
                width = pos;
            }
            if (width <= 0) {
                break L1;
            }
            st32(rp + RESPUT.width, width);
            pos = ld32(pt + POINT_T.y);
            if (pos < 0) {
                height += pos;
                step += pos * ld32(res + MENURES2.width);
                pos = 0;
            }
            st32(rp + RESPUT.pos, ld32(rp + RESPUT.pos) + pos * ld32(vram + _VRAMHDL.yalign));
            pos = ld32(vram + _VRAMHDL.height) - pos;
            if (height > pos) {
                height = pos;
            }
            if (height <= 0) {
                break L1;
            }
            st32(rp + RESPUT.height, height);
            st32(rp + RESPUT.step, step);
            st32(rp + RESPUT.linedel, width - ld32(res + MENURES2.width));
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void res2put16(int vram, int res, int rp) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        // for cygwin
        int c = 0;
        int dat = 0;
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 2;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        bit = 0;
        while (true) {
            while (cnt <= 0) {
                cnt++;
                pix = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if (pix >= 7) {
                    cnt += pix - 7 + 2;
                    pix = ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix != 0) {
                dat = ldu16(menucolor16 + (pix - 1) * 2);
                do {
                    st16(q, dat);
                    q += 2;
                } while (--c != 0);
            } else {
                q += c * 2;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void res3put16(int vram, int res, int rp, int mvc) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        int c = 0;
        int dat = 0;
        dat = ldu16(menucolor16 + mvc * 2);
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 2;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        pix = 0;
        bit = 0;
        while (true) {
            while (cnt <= 0) {
                pix ^= 1;
                c = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if ((c & 8) != 0) {
                    c -= 8;
                    c <<= 4;
                    c |= ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
                cnt += c;
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix == 0) {
                do {
                    st16(q, dat);
                    q += 2;
                } while (--c != 0);
            } else {
                q += c * 2;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void captionbar16(int vram, int rect, int color1, int color2) {
        final int fp = enter(80);
        final int rct = fp + 0;
        int width = 0;
        int height = 0;
        int i = 0;
        int x = 0;
        int y = 0;
        final int col = fp + 16;
        final int step = fp + 28;
        final int dir = fp + 40;
        int tmp = 0;
        int sft = 0;
        int p = 0;
        int q = 0;
        int r = 0;
        final int pat = fp + 52;
        int cur = 0;
        int mask = 0;
        int c = 0;
        L1: {
            if (Vramhdl.vram_cliprect(rct, vram, rect) != Common_h.SUCCESS) {
                break L1;
            }
            width = ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left);
            height = ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top);
            i = 0;
            do {
                sft = (i << 3) + 4;
                st32(col + i * 4, color1 >>> sft & 0xf);
                tmp = (color2 >>> sft & 0xf) - ld32(col + i * 4);
                if (tmp == 0) {
                    st32(dir + i * 4, 0);
                    st32(step + i * 4, 0);
                } else {
                    if (tmp > 0) {
                        st32(dir + i * 4, 1);
                    } else {
                        st32(dir + i * 4, -1);
                        tmp = 0 - tmp;
                    }
                    tmp <<= 4;
                    // x16
                    tmp <<= 16;
                    st32(step + i * 4, tmp / width);
                }
            } while (++i < 3);
            p = ld32(vram + _VRAMHDL.ptr);
            p += ld32(rct + RECT_T.left) * ld32(vram + _VRAMHDL.xalign);
            p += ld32(rct + RECT_T.top) * ld32(vram + _VRAMHDL.yalign);
            x = 0;
            do {
                q = p;
                p += 2;
                y = 0;
                do {
                    st32(pat + y * 4, 0);
                } while (++y < 4);
                mask = 0x80 >> (x & 7);
                i = 0;
                do {
                    cur = x * ld32(step + i * 4) >> 16;
                    r = __pat + ((cur & 15) << 2);
                    cur >>= 4;
                    cur *= ld32(dir + i * 4);
                    cur += ld32(col + i * 4);
                    y = 0;
                    do {
                        c = cur;
                        if ((ldu8(r + y) & mask) != 0) {
                            c += ld32(dir + i * 4);
                        }
                        st32(pat + y * 4, ld32(pat + y * 4) | c << ld32(__rsft + i * 4));
                    } while (++y < 4);
                } while (++i < 3);
                y = 0;
                do {
                    st8(q, ld32(pat + (y & 3) * 4) & 0xff);
                    st8(q + 1, ld32(pat + (y & 3) * 4) >>> 8 & 0xff);
                    q += ld32(vram + _VRAMHDL.yalign);
                } while (++y < height);
            } while (++x < width);
        }
        leave(fp + 80);
        return;
    }

    public static void res2put24(int vram, int res, int rp) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        int c = 0;
        int dat = 0;
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 3;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        bit = 0;
        pix = 0;
        while (true) {
            while (cnt <= 0) {
                cnt++;
                pix = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if (pix >= 7) {
                    cnt += pix - 7 + 2;
                    pix = ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix != 0) {
                dat = ld32(menucolor + (pix - 1) * 4);
                do {
                    st8(q++, dat & 0xff);
                    st8(q++, dat >>> 8 & 0xff);
                    st8(q++, dat >>> 16 & 0xff);
                } while (--c != 0);
            } else {
                q += c * 3;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void res3put24(int vram, int res, int rp, int mvc) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        int c = 0;
        int dat = 0;
        dat = ld32(menucolor + mvc * 4);
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 3;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        pix = 0;
        bit = 0;
        while (true) {
            while (cnt <= 0) {
                pix ^= 1;
                c = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if ((c & 8) != 0) {
                    c -= 8;
                    c <<= 4;
                    c |= ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
                cnt += c;
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix == 0) {
                do {
                    st8(q++, dat & 0xff);
                    st8(q++, dat >>> 8 & 0xff);
                    st8(q++, dat >>> 16 & 0xff);
                } while (--c != 0);
            } else {
                q += c * 3;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void captionbar24(int vram, int rect, int color1, int color2) {
        final int fp = enter(64);
        final int rct = fp + 0;
        int width = 0;
        int height = 0;
        int i = 0;
        int x = 0;
        int y = 0;
        final int col = fp + 16;
        final int step = fp + 28;
        final int dir = fp + 40;
        int tmp = 0;
        int sft = 0;
        int p = 0;
        int q = 0;
        int r = 0;
        final int pat = fp + 52;
        int cur = 0;
        int mask = 0;
        int c = 0;
        L1: {
            if (Vramhdl.vram_cliprect(rct, vram, rect) != Common_h.SUCCESS) {
                break L1;
            }
            width = ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left);
            height = ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top);
            i = 0;
            do {
                sft = (i << 3) + 4;
                st32(col + i * 4, color1 >>> sft & 0xf);
                tmp = (color2 >>> sft & 0xf) - ld32(col + i * 4);
                if (tmp == 0) {
                    st32(dir + i * 4, 0);
                    st32(step + i * 4, 0);
                } else {
                    if (tmp > 0) {
                        st32(dir + i * 4, 1);
                    } else {
                        st32(dir + i * 4, -1);
                        tmp = 0 - tmp;
                    }
                    tmp <<= 4;
                    // x16
                    tmp <<= 16;
                    st32(step + i * 4, tmp / width);
                }
            } while (++i < 3);
            p = ld32(vram + _VRAMHDL.ptr);
            p += ld32(rct + RECT_T.left) * ld32(vram + _VRAMHDL.xalign);
            p += ld32(rct + RECT_T.top) * ld32(vram + _VRAMHDL.yalign);
            x = 0;
            do {
                q = p;
                p += 3;
                mask = 0x80 >> (x & 7);
                i = 0;
                do {
                    cur = x * ld32(step + i * 4) >> 16;
                    r = __pat + ((cur & 15) << 2);
                    cur >>= 4;
                    cur *= ld32(dir + i * 4);
                    cur += ld32(col + i * 4);
                    y = 0;
                    do {
                        c = cur;
                        if ((ldu8(r + y) & mask) != 0) {
                            c += ld32(dir + i * 4);
                        }
                        st8(pat + i * 4 + y, (c << 4 | c) & 0xff);
                    } while (++y < 4);
                } while (++i < 3);
                y = 0;
                do {
                    st8(q, ldu8(pat + (y & 3)));
                    st8(q + 1, ldu8(pat + 4 + (y & 3)));
                    st8(q + 2, ldu8(pat + 8 + (y & 3)));
                    q += ld32(vram + _VRAMHDL.yalign);
                } while (++y < height);
            } while (++x < width);
        }
        leave(fp + 64);
        return;
    }

    public static void res2put32(int vram, int res, int rp) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        int c = 0;
        int dat = 0;
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 4;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        bit = 0;
        pix = 0;
        while (true) {
            while (cnt <= 0) {
                cnt++;
                pix = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if (pix >= 7) {
                    cnt += pix - 7 + 2;
                    pix = ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix != 0) {
                dat = ld32(menucolor + (pix - 1) * 4);
                do {
                    st8(q++, dat & 0xff);
                    st8(q++, dat >>> 8 & 0xff);
                    st8(q++, dat >>> 16 & 0xff);
                    q++;
                } while (--c != 0);
            } else {
                q += c * 4;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void res3put32(int vram, int res, int rp, int mvc) {
        int width = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        int step = 0;
        int bit = 0;
        int pix = 0;
        int c = 0;
        int dat = 0;
        dat = ld32(menucolor + mvc * 4);
        p = ld32(res + MENURES2.pat);
        q = ld32(vram + _VRAMHDL.ptr) + ld32(rp + RESPUT.pos);
        step = ld32(vram + _VRAMHDL.yalign) - ld32(rp + RESPUT.width) * 4;
        cnt = ld32(rp + RESPUT.step);
        width = ld32(rp + RESPUT.width);
        pix = 0;
        bit = 0;
        while (true) {
            while (cnt <= 0) {
                pix ^= 1;
                c = ldu8(p) >> bit & 0x0f;
                bit ^= 4;
                if (bit == 0) {
                    p++;
                }
                if ((c & 8) != 0) {
                    c -= 8;
                    c <<= 4;
                    c |= ldu8(p) >> bit & 0x0f;
                    bit ^= 4;
                    if (bit == 0) {
                        p++;
                    }
                }
                cnt += c;
            }
            c = cnt < width ? cnt : width;
            cnt -= c;
            width -= c;
            if (pix == 0) {
                do {
                    st8(q++, dat & 0xff);
                    st8(q++, dat >>> 8 & 0xff);
                    st8(q++, dat >>> 16 & 0xff);
                    q++;
                } while (--c != 0);
            } else {
                q += c * 4;
            }
            if (width == 0) {
                st32(rp + RESPUT.height, ld32(rp + RESPUT.height) - 1);
                if (ld32(rp + RESPUT.height) == 0) {
                    break;
                }
                width = ld32(rp + RESPUT.width);
                cnt += ld32(rp + RESPUT.linedel);
                q += step;
            }
        }
    }

    public static void captionbar32(int vram, int rect, int color1, int color2) {
        final int fp = enter(64);
        final int rct = fp + 0;
        int width = 0;
        int height = 0;
        int i = 0;
        int x = 0;
        int y = 0;
        final int col = fp + 16;
        final int step = fp + 28;
        final int dir = fp + 40;
        int tmp = 0;
        int sft = 0;
        int p = 0;
        int q = 0;
        int r = 0;
        final int pat = fp + 52;
        int cur = 0;
        int mask = 0;
        int c = 0;
        L1: {
            if (Vramhdl.vram_cliprect(rct, vram, rect) != Common_h.SUCCESS) {
                break L1;
            }
            width = ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left);
            height = ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top);
            i = 0;
            do {
                sft = (i << 3) + 4;
                st32(col + i * 4, color1 >>> sft & 0xf);
                tmp = (color2 >>> sft & 0xf) - ld32(col + i * 4);
                if (tmp == 0) {
                    st32(dir + i * 4, 0);
                    st32(step + i * 4, 0);
                } else {
                    if (tmp > 0) {
                        st32(dir + i * 4, 1);
                    } else {
                        st32(dir + i * 4, -1);
                        tmp = 0 - tmp;
                    }
                    tmp <<= 4;
                    // x16
                    tmp <<= 16;
                    st32(step + i * 4, tmp / width);
                }
            } while (++i < 3);
            p = ld32(vram + _VRAMHDL.ptr);
            p += ld32(rct + RECT_T.left) * ld32(vram + _VRAMHDL.xalign);
            p += ld32(rct + RECT_T.top) * ld32(vram + _VRAMHDL.yalign);
            x = 0;
            do {
                q = p;
                p += 4;
                mask = 0x80 >> (x & 7);
                i = 0;
                do {
                    cur = x * ld32(step + i * 4) >> 16;
                    r = __pat + ((cur & 15) << 2);
                    cur >>= 4;
                    cur *= ld32(dir + i * 4);
                    cur += ld32(col + i * 4);
                    y = 0;
                    do {
                        c = cur;
                        if ((ldu8(r + y) & mask) != 0) {
                            c += ld32(dir + i * 4);
                        }
                        st8(pat + i * 4 + y, (c << 4 | c) & 0xff);
                    } while (++y < 4);
                } while (++i < 3);
                y = 0;
                do {
                    st8(q, ldu8(pat + (y & 3)));
                    st8(q + 1, ldu8(pat + 4 + (y & 3)));
                    st8(q + 2, ldu8(pat + 8 + (y & 3)));
                    q += ld32(vram + _VRAMHDL.yalign);
                } while (++y < height);
            } while (++x < width);
        }
        leave(fp + 64);
        return;
    }

    public static void vramlzxsolve(int ptr, int size, int dat) {
        int level = 0;
        int ctrl = 0;
        int bit = 0;
        int mask = 0;
        int tmp = 0;
        int pos = 0;
        int leng = 0;
        ctrl = 0;
        bit = 0;
        level = ldu8(dat++);
        mask = (1 << level) - 1;
        while (size != 0) {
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
                leng = leng < size ? leng : size;
                size -= leng;
                while (leng-- != 0) {
                    st8(ptr, ldu8(ptr + pos));
                    ptr++;
                }
            } else {
                st8(ptr++, ldu8(dat++));
                size--;
            }
            bit = bit >> 1;
        }
    }

    public static int menuvram_resload(int res, int bpp) {
        int ret = 0;
        int size = 0;
        int alpha = 0;
        L1: {
            alpha = ld32(res + MENURES.alpha) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
            ret = Vramhdl.vram_create(ld32(res + MENURES.width), ld32(res + MENURES.height), alpha, bpp);
            if (ret == 0) {
                break L1;
            }
            size = ld32(res + MENURES.width) * ld32(res + MENURES.height);
            vramlzxsolve(ld32(ret + _VRAMHDL.ptr), size * ld32(ret + _VRAMHDL.xalign), ld32(res + MENURES.data));
            if (alpha != 0) {
                vramlzxsolve(ld32(ret + _VRAMHDL.alpha), size, ld32(res + MENURES.alpha));
            }
        }
        return ret;
    }

    public static void menuvram_res2put(int vram, int res, int pt) {
        final int fp = enter(32);
        final int rp = fp + 0;
        L1: {
            if (resputprepare(vram, res, pt, rp) != Common_h.SUCCESS) {
                break L1;
            }
            switch (ld32(vram + _VRAMHDL.bpp)) {
            case 16:
                res2put16(vram, res, rp);
                break;
            case 24:
                res2put24(vram, res, rp);
                break;
            case 32:
                res2put32(vram, res, rp);
                break;
            default:
                break;
            }
        }
        leave(fp + 32);
        return;
    }

    public static void menuvram_res3put(int vram, int res, int pt, int mvc) {
        final int fp = enter(32);
        final int rp = fp + 0;
        L1: {
            if (resputprepare(vram, res, pt, rp) != Common_h.SUCCESS) {
                break L1;
            }
            switch (ld32(vram + _VRAMHDL.bpp)) {
            case 16:
                res3put16(vram, res, rp, mvc);
                break;
            case 24:
                res3put24(vram, res, rp, mvc);
                break;
            case 32:
                res3put32(vram, res, rp, mvc);
                break;
            default:
                break;
            }
        }
        leave(fp + 32);
        return;
    }

    public static void menuvram_linex(int vram, int posx, int posy, int term, int mvc) {
        final int fp = enter(16);
        int p = 0;
        L1: {
            if (vram == 0 || posy < 0 || posy >= ld32(vram + _VRAMHDL.height)) {
                break L1;
            }
            if (posx < 0) {
                posx = 0;
            }
            if (term >= ld32(vram + _VRAMHDL.width)) {
                term = ld32(vram + _VRAMHDL.width);
            }
            p = ld32(vram + _VRAMHDL.ptr);
            p += posy * ld32(vram + _VRAMHDL.yalign);
            p += posx * ld32(vram + _VRAMHDL.xalign);
            if (ld32(vram + _VRAMHDL.bpp) == 16) {
                int color = 0;
                color = ldu16(menucolor16 + mvc * 2);
                while (posx < term) {
                    posx++;
                    st16(p, color);
                    p += 2;
                }
            }
            if (ld32(vram + _VRAMHDL.bpp) == 24) {
                int color = 0;
                final int col = fp + 0;
                color = ld32(menucolor + mvc * 4);
                st8(col, color & 0xff);
                st8(col + 1, color >>> 8 & 0xff);
                st8(col + 2, color >>> 16 & 0xff);
                while (posx < term) {
                    posx++;
                    st8(p, ldu8(col));
                    st8(p + 1, ldu8(col + 1));
                    st8(p + 2, ldu8(col + 2));
                    p += 3;
                }
            }
            if (ld32(vram + _VRAMHDL.bpp) == 32) {
                int color = 0;
                final int col = fp + 4;
                color = ld32(menucolor + mvc * 4);
                st8(col, color & 0xff);
                st8(col + 1, color >>> 8 & 0xff);
                st8(col + 2, color >>> 16 & 0xff);
                while (posx < term) {
                    posx++;
                    st8(p, ldu8(col));
                    st8(p + 1, ldu8(col + 1));
                    st8(p + 2, ldu8(col + 2));
                    p += 4;
                }
            }
        }
        leave(fp + 16);
        return;
    }

    public static void menuvram_liney(int vram, int posx, int posy, int term, int mvc) {
        final int fp = enter(16);
        int p = 0;
        L1: {
            if (vram == 0 || posx < 0 || posx >= ld32(vram + _VRAMHDL.width)) {
                break L1;
            }
            if (posy < 0) {
                posy = 0;
            }
            if (term >= ld32(vram + _VRAMHDL.height)) {
                term = ld32(vram + _VRAMHDL.height);
            }
            p = ld32(vram + _VRAMHDL.ptr);
            p += posy * ld32(vram + _VRAMHDL.yalign);
            p += posx * ld32(vram + _VRAMHDL.xalign);
            if (ld32(vram + _VRAMHDL.bpp) == 16) {
                int color = 0;
                color = ldu16(menucolor16 + mvc * 2);
                while (posy < term) {
                    posy++;
                    st16(p, color);
                    p += ld32(vram + _VRAMHDL.yalign);
                }
            }
            if (ld32(vram + _VRAMHDL.bpp) == 24) {
                int color = 0;
                final int col = fp + 0;
                color = ld32(menucolor + mvc * 4);
                st8(col, color & 0xff);
                st8(col + 1, color >>> 8 & 0xff);
                st8(col + 2, color >>> 16 & 0xff);
                while (posy < term) {
                    posy++;
                    st8(p, ldu8(col));
                    st8(p + 1, ldu8(col + 1));
                    st8(p + 2, ldu8(col + 2));
                    p += ld32(vram + _VRAMHDL.yalign);
                }
            }
            if (ld32(vram + _VRAMHDL.bpp) == 32) {
                int color = 0;
                final int col = fp + 4;
                color = ld32(menucolor + mvc * 4);
                st8(col, color & 0xff);
                st8(col + 1, color >>> 8 & 0xff);
                st8(col + 2, color >>> 16 & 0xff);
                while (posy < term) {
                    posy++;
                    st8(p, ldu8(col));
                    st8(p + 1, ldu8(col + 1));
                    st8(p + 2, ldu8(col + 2));
                    p += ld32(vram + _VRAMHDL.yalign);
                }
            }
        }
        leave(fp + 16);
        return;
    }

    public static void menuvram_box(int vram, int rect, int mvc2, int reverse) {
        int c1 = 0;
        int c2 = 0;
        L1: {
            if (rect == 0) {
                break L1;
            }
            if (reverse == 0) {
                c1 = mvc2 & 0x0f;
                c2 = mvc2 >>> 4 & 0x0f;
            } else {
                c1 = mvc2 >>> 4 & 0x0f;
                c2 = mvc2 & 0x0f;
            }
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.top) + 0, ld32(rect + RECT_T.right) - 1, c1);
            menuvram_liney(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.top) + 1, ld32(rect + RECT_T.bottom) - 1, c1);
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.bottom) - 1, ld32(rect + RECT_T.right) - 1, c2);
            menuvram_liney(vram, ld32(rect + RECT_T.right) - 1, ld32(rect + RECT_T.top) + 0, ld32(rect + RECT_T.bottom) - 0, c2);
        }
        return;
    }

    public static void menuvram_box2(int vram, int rect, int mvc4) {
        int col = 0;
        L1: {
            if (rect == 0) {
                break L1;
            }
            col = mvc4 & 0x0f;
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.top) + 0, ld32(rect + RECT_T.right) - 1, col);
            menuvram_liney(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.top) + 1, ld32(rect + RECT_T.bottom) - 1, col);
            col = mvc4 >>> 4 & 0x0f;
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 0, ld32(rect + RECT_T.bottom) - 1, ld32(rect + RECT_T.right) - 1, col);
            menuvram_liney(vram, ld32(rect + RECT_T.right) - 1, ld32(rect + RECT_T.top) + 0, ld32(rect + RECT_T.bottom) - 0, col);
            col = mvc4 >>> 8 & 0x0f;
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 1, ld32(rect + RECT_T.top) + 1, ld32(rect + RECT_T.right) - 2, col);
            menuvram_liney(vram, ld32(rect + RECT_T.left) + 1, ld32(rect + RECT_T.top) + 2, ld32(rect + RECT_T.bottom) - 2, col);
            col = mvc4 >>> 12 & 0x0f;
            menuvram_linex(vram, ld32(rect + RECT_T.left) + 1, ld32(rect + RECT_T.bottom) - 2, ld32(rect + RECT_T.right) - 2, col);
            menuvram_liney(vram, ld32(rect + RECT_T.right) - 2, ld32(rect + RECT_T.top) + 1, ld32(rect + RECT_T.bottom) - 1, col);
        }
        return;
    }

    public static void menuvram_base(int vram) {
        final int fp = enter(16);
        final int rct = fp + 0;
        Vramhdl.vram_filldat(vram, 0, ld32(menucolor + 24));
        st32(rct + RECT_T.left, 0);
        st32(rct + RECT_T.top, 0);
        st32(rct + RECT_T.right, ld32(vram + _VRAMHDL.width));
        st32(rct + RECT_T.bottom, ld32(vram + _VRAMHDL.height));
        menuvram_box2(vram, rct, Menuvram_h.MVC_LIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12);
        leave(fp + 16);
    }

    public static int menuvram_create(int width, int height, int bpp) {
        int ret = 0;
        L1: {
            ret = Vramhdl.vram_create(width, height, 1 == 0 ? 1 : 0, bpp);
            if (ret == 0) {
                break L1;
            }
            menuvram_base(ret);
        }
        return ret;
    }

    public static void menuvram_caption(int vram, int rect, int icon, int caption) {
        final int fp = enter(16);
        final int pt = fp + 0;
        int work = 0;
        L1: {
            if (vram == 0 || rect == 0) {
                break L1;
            }
            if (ld32(vram + _VRAMHDL.bpp) == 16) {
                captionbar16(vram, rect, 0x000080, 0x000000);
            }
            if (ld32(vram + _VRAMHDL.bpp) == 24) {
                captionbar24(vram, rect, 0x000080, 0x000000);
            }
            if (ld32(vram + _VRAMHDL.bpp) == 32) {
                captionbar32(vram, rect, 0x000080, 0x000000);
            }
            st32(pt + POINT_T.x, ld32(rect + RECT_T.left) + Menudeco_inc.MENU_PXCAPTION);
            if (icon != 0) {
                st32(pt + POINT_T.y, ld32(rect + RECT_T.top) + Menudeco_inc.MENU_PYCAPTION);
                work = Menuicon.menuicon_lock(icon, Menudeco_inc.MENUSYS_SZICON, Menudeco_inc.MENUSYS_SZICON, ld32(vram + _VRAMHDL.bpp));
                if (work != 0) {
                    if (ld32(work + _VRAMHDL.alpha) != 0) {
                        Vrammix.vramcpy_cpyex(vram, pt, work, 0);
                    } else {
                        Vrammix.vramcpy_cpy(vram, pt, work, 0);
                    }
                    Menuicon.menuicon_unlock(work);
                }
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + (Menudeco_inc.MENUSYS_SZICON + Menudeco_inc.MENU_PXCAPTION));
            }
            st32(pt + POINT_T.y, ld32(rect + RECT_T.top) + (ld32(rect + RECT_T.bottom) - ld32(rect + RECT_T.top) - Menudeco_inc.MENU_FONTSIZE) / 2);
            Vrammix.vrammix_text(vram, ld32(Menubase.menubase + MENUBASE.font), caption, 0xffffff, pt, rect);
        }
        leave(fp + 16);
        return;
    }

    public static void putbtn(int vram, int rect, int res, int focus) {
        final int fp = enter(32);
        final int rct = fp + 0;
        final int pt = fp + 16;
        int mvc4 = 0;
        if (rect != 0) {
            copy(rct, rect, RECT_T.SIZEOF);
        } else {
            Vramhdl.vram_getrect(vram, rct);
        }
        if (focus == 0) {
            mvc4 = Menuvram_h.MVC_LIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12;
        } else {
            mvc4 = Menuvram_h.MVC_DARK | Menuvram_h.MVC_LIGHT << 4 | Menuvram_h.MVC_SHADOW << 8 | Menuvram_h.MVC_HILIGHT << 12;
        }
        menuvram_box2(vram, rct, mvc4);
        st32(rct + RECT_T.left, ld32(rct + RECT_T.left) + Menudeco_inc.MENU_LINE * 2);
        st32(rct + RECT_T.top, ld32(rct + RECT_T.top) + Menudeco_inc.MENU_LINE * 2);
        st32(rct + RECT_T.right, ld32(rct + RECT_T.right) - Menudeco_inc.MENU_LINE * 2);
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.bottom) - Menudeco_inc.MENU_LINE * 2);
        Vramhdl.vram_filldat(vram, rct, ld32(menucolor + 40));
        st32(pt + POINT_T.x, ld32(rct + RECT_T.left));
        st32(pt + POINT_T.y, ld32(rct + RECT_T.top));
        if (focus != 0) {
            st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE);
            st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE);
        }
        menuvram_res3put(vram, res, pt, Menuvram_h.MVC_TEXT);
        leave(fp + 32);
    }

    public static void menuvram_minimizebtn(int vram, int rect, int focus) {
        putbtn(vram, rect, Menures.menures_minimize, focus);
    }

    public static void menuvram_closebtn(int vram, int rect, int focus) {
        putbtn(vram, rect, Menures.menures_close, focus);
    }
}
