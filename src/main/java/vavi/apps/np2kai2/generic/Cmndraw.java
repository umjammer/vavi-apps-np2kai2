// ported from np2kai: generic/cmndraw.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng_h;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;
import vavi.apps.np2kai2.struct.CMNBMP;
import vavi.apps.np2kai2.struct.CMNPAL;
import vavi.apps.np2kai2.struct.CMNVRAM;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cmndraw.c
 */
@SuppressWarnings("unused")
public final class Cmndraw {

    private Cmndraw() {}

    public static void cmndraw_makegrad(int pal, int pals, int bg, int fg) {
        int i = 0;
        if (pals <= 0) {
            return;
        }
        pals--;
        for (i = 0; i < pals; i++) {
            st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, ldu8(bg + RGB32.p + RGB32_anon.b) + (ldu8(fg + RGB32.p + RGB32_anon.b) - ldu8(bg + RGB32.p + RGB32_anon.b)) * i / pals & 0xff);
            st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, ldu8(bg + RGB32.p + RGB32_anon.r) + (ldu8(fg + RGB32.p + RGB32_anon.r) - ldu8(bg + RGB32.p + RGB32_anon.r)) * i / pals & 0xff);
            st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, ldu8(bg + RGB32.p + RGB32_anon.g) + (ldu8(fg + RGB32.p + RGB32_anon.g) - ldu8(bg + RGB32.p + RGB32_anon.g)) * i / pals & 0xff);
            st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.e, ldu8(bg + RGB32.p + RGB32_anon.e) + (ldu8(fg + RGB32.p + RGB32_anon.e) - ldu8(bg + RGB32.p + RGB32_anon.e)) * i / pals & 0xff);
        }
        st32(pal + i * RGB32.SIZEOF + RGB32.d, ld32(fg + RGB32.d));
    }

    public static void cmndraw_fill(int vram, int x, int y, int cx, int cy, int fg) {
        int p = 0;
        int dalign = 0;
        int r = 0;
        if (vram == 0) {
            return;
        }
        p = ld32(vram + CMNVRAM.ptr) + x * ld32(vram + CMNVRAM.xalign) + y * ld32(vram + CMNVRAM.yalign);
        dalign = ld32(vram + CMNVRAM.yalign) - ld32(vram + CMNVRAM.xalign) * cx;
        switch (ld32(vram + CMNVRAM.bpp)) {
        case 8:
            do {
                r = cx;
                do {
                    st8(p, ldu8(fg + CMNPAL.pal8));
                    p += ld32(vram + CMNVRAM.xalign);
                } while (--r != 0);
                p += dalign;
            } while (--cy != 0);
            break;
        case 16:
            do {
                r = cx;
                do {
                    st16(p, ldu16(fg + CMNPAL.pal16));
                    p += ld32(vram + CMNVRAM.xalign);
                } while (--r != 0);
                p += dalign;
            } while (--cy != 0);
            break;
        case 24:
            do {
                r = cx;
                do {
                    st8(p, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.r));
                    st8(p + Scrnmng_h.RGB24_G, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.g));
                    st8(p + Scrnmng_h.RGB24_B, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.b));
                    p += ld32(vram + CMNVRAM.xalign);
                } while (--r != 0);
                p += dalign;
            } while (--cy != 0);
            break;
        case 32:
            do {
                r = cx;
                do {
                    st32(p, ld32(fg + CMNPAL.pal32 + RGB32.d));
                    p += ld32(vram + CMNVRAM.xalign);
                } while (--r != 0);
                p += dalign;
            } while (--cy != 0);
            break;
        }
    }

    public static void cmndraw_setfg(int vram, int src, int x, int y, int fg) {
        int p = 0;
        int q = 0;
        int cy = 0;
        int dalign = 0;
        int c = 0;
        int bit = 0;
        int cx = 0;
        if (vram == 0) {
            return;
        }
        p = src + 2;
        q = ld32(vram + CMNVRAM.ptr) + x * ld32(vram + CMNVRAM.xalign) + y * ld32(vram + CMNVRAM.yalign);
        dalign = ld32(vram + CMNVRAM.yalign) - ld32(vram + CMNVRAM.xalign) * ldu8(src);
        cy = ldu8(src + 1);
        do {
            cx = ldu8(src);
            bit = 0;
            c = 0;
            switch (ld32(vram + CMNVRAM.bpp)) {
            case 8:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st8(q, ldu8(fg + CMNPAL.pal8));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 16:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st16(q, ldu16(fg + CMNPAL.pal16));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 24:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st8(q, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.b));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 32:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st32(q, ld32(fg + CMNPAL.pal32 + RGB32.d));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            }
            q += dalign;
        } while ((cy = cy - 1 & 0xff) != 0);
    }

    public static void cmndraw_setpat(int vram, int src, int x, int y, int bg, int fg) {
        int p = 0;
        int q = 0;
        int cy = 0;
        int dalign = 0;
        int c = 0;
        int bit = 0;
        int cx = 0;
        p = src + 2;
        q = ld32(vram + CMNVRAM.ptr) + x * ld32(vram + CMNVRAM.xalign) + y * ld32(vram + CMNVRAM.yalign);
        dalign = ld32(vram + CMNVRAM.yalign) - ld32(vram + CMNVRAM.xalign) * ldu8(src);
        cy = ldu8(src + 1);
        do {
            cx = ldu8(src);
            bit = 0;
            c = 0;
            switch (ld32(vram + CMNVRAM.bpp)) {
            case 8:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st8(q, ldu8(fg + CMNPAL.pal8));
                    } else {
                        st8(q, ldu8(bg + CMNPAL.pal8));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 16:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st16(q, ldu16(fg + CMNPAL.pal16));
                    } else {
                        st16(q, ldu16(bg + CMNPAL.pal16));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 24:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st8(q, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(fg + CMNPAL.pal32 + RGB32.p + RGB32_anon.b));
                    } else {
                        st8(q, ldu8(bg + CMNPAL.pal32 + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(bg + CMNPAL.pal32 + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(bg + CMNPAL.pal32 + RGB32.p + RGB32_anon.b));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            case 32:
                do {
                    if (bit == 0) {
                        bit = 0x80;
                        c = ldu8(p++);
                    }
                    if ((c & bit) != 0) {
                        st32(q, ld32(fg + CMNPAL.pal32 + RGB32.d));
                    } else {
                        st32(q, ld32(bg + CMNPAL.pal32 + RGB32.d));
                    }
                    bit = bit >> 1;
                    q += ld32(vram + CMNVRAM.xalign);
                } while ((cx = cx - 1 & 0xff) != 0);
                break;
            }
            q += dalign;
        } while ((cy = cy - 1 & 0xff) != 0);
    }

    public static void cmddraw_text8(int vram, int x, int y, int str, int fg) {
        final int fp = enter(16);
        int s = 0;
        int ptr = 0;
        final int src = fp + 0;
        if (vram == 0 || str == 0) {
            leave(fp + 16);
            return;
        }
        st8(src, 0);
        st8(src + 1, 7);
        while (lds8(str) != 0) {
            s = lds8(str++);
            ptr = 0;
            if (Integer.compareUnsigned(s, 0x20) >= 0 && Integer.compareUnsigned(s, 0x80) < 0) {
                ptr = Minifont_res.minifont + (s - 0x20) * 8;
            } else if (Integer.compareUnsigned(s, 0xa0) >= 0 && Integer.compareUnsigned(s, 0xe0) < 0) {
                ptr = Minifont_res.minifont + (s - 0xa0 + 0x60) * 8;
            }
            if (ptr == 0) {
                continue;
            }
            st8(src, ldu8(ptr));
            Libc.memcpy(src + 2, ptr + 1, 7);
            cmndraw_setfg(vram, src, x, y, fg);
            x += ldu8(ptr) + 1;
        }
        leave(fp + 16);
    }

    /**
     * ---- bmp
     */
    public static int cmndraw_bmp4inf(int bmp, int ptr) {
        final int fp = enter(16);
        int bf = 0;
        int bi = 0;
        int palptr = 0;
        final int inf = fp + 0;
        int src = 0;
        int bmpalign = 0;
        int pals = 0;
        int c = 0;
        if (bmp == 0 || ptr == 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        bf = ptr;
        bi = bf + 1 * BMPFILE.SIZEOF;
        palptr = bi + 1 * BMPINFO.SIZEOF;
        if (ldu8(bf + BMPFILE.bfType) != 'B' && ldu8(bf + BMPFILE.bfType + 1) != 'M' || Bmpdata.bmpdata_getinfo(bi, inf) != Common_h.SUCCESS || ld32(inf + BMPDATA.bpp) != 4) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        pals = Integer.compareUnsigned(ldu8(bi + BMPINFO.biClrUsed) | ldu8(bi + BMPINFO.biClrUsed + 1) << 8 | ldu8(bi + BMPINFO.biClrUsed + 2) << 16 | ldu8(bi + BMPINFO.biClrUsed + 3) << 24, 16) < 0 ? ldu8(bi + BMPINFO.biClrUsed) | ldu8(bi + BMPINFO.biClrUsed + 1) << 8 | ldu8(bi + BMPINFO.biClrUsed + 2) << 16 | ldu8(bi + BMPINFO.biClrUsed + 3) << 24 : 16;
        src = bf + (ldu8(bf + BMPFILE.bfOffBits) | ldu8(bf + BMPFILE.bfOffBits + 1) << 8 | ldu8(bf + BMPFILE.bfOffBits + 2) << 16 | ldu8(bf + BMPFILE.bfOffBits + 3) << 24);
        bmpalign = Bmpdata.bmpdata_getalign(bi);
        if (ld32(inf + BMPDATA.height) > 0) {
            st32(bmp + CMNBMP.ptr, src + (ld32(inf + BMPDATA.height) - 1) * bmpalign);
            st32(bmp + CMNBMP.width, ld32(inf + BMPDATA.width));
            st32(bmp + CMNBMP.height, ld32(inf + BMPDATA.height));
            st32(bmp + CMNBMP.align, bmpalign * -1);
        } else {
            st32(bmp + CMNBMP.ptr, src);
            st32(bmp + CMNBMP.width, ld32(inf + BMPDATA.width));
            st32(bmp + CMNBMP.height, ld32(inf + BMPDATA.height) * -1);
            st32(bmp + CMNBMP.align, bmpalign);
        }
        st32(bmp + CMNBMP.pals, pals);
        Libc.memset(bmp + CMNBMP.paltbl, 0, 16 * RGB32.SIZEOF);
        for (c = 0; Integer.compareUnsigned(c, pals) < 0; c++) {
            st8(bmp + CMNBMP.paltbl + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, ldu8(palptr + (c * 4 + 0)));
            st8(bmp + CMNBMP.paltbl + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, ldu8(palptr + (c * 4 + 1)));
            st8(bmp + CMNBMP.paltbl + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, ldu8(palptr + (c * 4 + 2)));
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static void cmndraw_bmp16(int vram, int ptr, int cnv, int flag) {
        final int fp = enter(160);
        final int bmp = fp + 0;
        final int pal = fp + 84;
        int src = 0;
        int dst = 0;
        int yalign = 0;
        int x = 0;
        int y = 0;
        int c = 0;
        if (vram == 0 || cnv == 0 || cmndraw_bmp4inf(bmp, ptr) != Common_h.SUCCESS || ld32(vram + CMNVRAM.width) < ld32(bmp + CMNBMP.width) || ld32(vram + CMNVRAM.height) < ld32(bmp + CMNBMP.height)) {
            leave(fp + 160);
            return;
        }
        Fn.V_IIII(cnv).call(pal, bmp + CMNBMP.paltbl, ld32(bmp + CMNBMP.pals), ld32(vram + CMNVRAM.bpp));
        src = ld32(bmp + CMNBMP.ptr);
        dst = ld32(vram + CMNVRAM.ptr);
        switch (flag & 0x03) {
        case Cmndraw_h.CMNBMP_CENTER:
            dst += (ld32(vram + CMNVRAM.width) - ld32(bmp + CMNBMP.width)) / 2 * ld32(vram + CMNVRAM.xalign);
            break;
        case Cmndraw_h.CMNBMP_RIGHT:
            dst += (ld32(vram + CMNVRAM.width) - ld32(bmp + CMNBMP.width)) * ld32(vram + CMNVRAM.xalign);
            break;
        }
        switch (flag & 0x0c) {
        case Cmndraw_h.CMNBMP_MIDDLE:
            dst += (ld32(vram + CMNVRAM.height) - ld32(bmp + CMNBMP.height)) / 2 * ld32(vram + CMNVRAM.yalign);
            break;
        case Cmndraw_h.CMNBMP_BOTTOM:
            dst += (ld32(vram + CMNVRAM.height) - ld32(bmp + CMNBMP.height)) * ld32(vram + CMNVRAM.yalign);
            break;
        }
        yalign = ld32(vram + CMNVRAM.yalign) - ld32(bmp + CMNBMP.width) * ld32(vram + CMNVRAM.xalign);
        for (y = 0; y < ld32(bmp + CMNBMP.height); y++) {
            switch (ld32(vram + CMNVRAM.bpp)) {
            case 8:
                for (x = 0; x < ld32(bmp + CMNBMP.width); x++) {
                    if ((x & 1) == 0) {
                        c = ldu8(src + (x >> 1)) >> 4;
                    } else {
                        c = ldu8(src + (x >> 1)) & 15;
                    }
                    st8(dst, ldu8(pal + c * CMNPAL.SIZEOF + CMNPAL.pal8));
                    dst += ld32(vram + CMNVRAM.xalign);
                }
                break;
            case 16:
                for (x = 0; x < ld32(bmp + CMNBMP.width); x++) {
                    if ((x & 1) == 0) {
                        c = ldu8(src + (x >> 1)) >> 4;
                    } else {
                        c = ldu8(src + (x >> 1)) & 15;
                    }
                    st16(dst, ldu16(pal + c * CMNPAL.SIZEOF + CMNPAL.pal16));
                    dst += ld32(vram + CMNVRAM.xalign);
                }
                break;
            case 24:
                for (x = 0; x < ld32(bmp + CMNBMP.width); x++) {
                    if ((x & 1) == 0) {
                        c = ldu8(src + (x >> 1)) >> 4;
                    } else {
                        c = ldu8(src + (x >> 1)) & 15;
                    }
                    st8(dst, ldu8(pal + c * CMNPAL.SIZEOF + CMNPAL.pal32 + RGB32.p + RGB32_anon.r));
                    st8(dst + Scrnmng_h.RGB24_G, ldu8(pal + c * CMNPAL.SIZEOF + CMNPAL.pal32 + RGB32.p + RGB32_anon.g));
                    st8(dst + Scrnmng_h.RGB24_B, ldu8(pal + c * CMNPAL.SIZEOF + CMNPAL.pal32 + RGB32.p + RGB32_anon.b));
                    dst += ld32(vram + CMNVRAM.xalign);
                }
                break;
            case 32:
                for (x = 0; x < ld32(bmp + CMNBMP.width); x++) {
                    if ((x & 1) == 0) {
                        c = ldu8(src + (x >> 1)) >> 4;
                    } else {
                        c = ldu8(src + (x >> 1)) & 15;
                    }
                    st32(dst, ld32(pal + c * CMNPAL.SIZEOF + CMNPAL.pal32 + RGB32.d));
                    dst += ld32(vram + CMNVRAM.xalign);
                }
                break;
            }
            src += ld32(bmp + CMNBMP.align);
            dst += yalign;
        }
        leave(fp + 160);
    }
}
