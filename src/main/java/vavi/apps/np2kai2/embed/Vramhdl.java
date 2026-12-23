// ported from np2kai: embed/vramhdl.c

package vavi.apps.np2kai2.embed;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Resize;
import vavi.apps.np2kai2.common.Resize_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct._RSZHDL;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * vramhdl.c
 */
@SuppressWarnings("unused")
public final class Vramhdl {

    private Vramhdl() {}

    public static int vram_create(int width, int height, int alpha, int bpp) {
        int size = 0;
        int allocsize = 0;
        int xalign = 0;
        int alphasize = 0;
        int ret = 0;
        // #if defined(SCREEN_BPP)
        // if (bpp == DEFAULT_BPP) {
        // bpp = SCREEN_BPP;
        // }
        // #endif
        size = width * height;
        xalign = bpp + 7 >> 3;
        if (width <= 0 || size <= 0 || size > 0x1000000 || xalign <= 0 || xalign > 4) {
            return 0;
        }
        allocsize = _VRAMHDL.SIZEOF;
        allocsize += size * xalign;
        alphasize = 0;
        if (alpha != 0) {
            alphasize = size + 7 & ~7;
            // boundary!!
            allocsize += alphasize;
        }
        ret = Libc.malloc(allocsize);
        if (ret != 0) {
            Libc.memset(ret, 0, allocsize);
            st32(ret + _VRAMHDL.width, width);
            st32(ret + _VRAMHDL.height, height);
            st32(ret + _VRAMHDL.xalign, xalign);
            st32(ret + _VRAMHDL.yalign, xalign * width);
            st32(ret + _VRAMHDL.bpp, bpp);
            st32(ret + _VRAMHDL.scrnsize, size);
            if (alpha != 0) {
                st32(ret + _VRAMHDL.alpha, ret + 1 * _VRAMHDL.SIZEOF);
                st32(ret + _VRAMHDL.ptr, ld32(ret + _VRAMHDL.alpha) + alphasize);
            } else {
                st32(ret + _VRAMHDL.ptr, ret + 1 * _VRAMHDL.SIZEOF);
            }
        }
        return ret;
    }

    public static void vram_destroy(int hdl) {
        if (hdl != 0) {
            if (ld32(hdl + _VRAMHDL.alpha) != 0 && ld32(hdl + _VRAMHDL.alpha) != hdl + 1 * _VRAMHDL.SIZEOF) {
                Libc.free(ld32(hdl + _VRAMHDL.alpha));
            }
            Libc.free(hdl);
        }
    }

    public static int vram_allocalpha(int hdl) {
        if (hdl == 0) {
            return Common_h.FAILURE;
        }
        if (ld32(hdl + _VRAMHDL.alpha) == 0) {
            st32(hdl + _VRAMHDL.alpha, Libc.malloc(ld32(hdl + _VRAMHDL.scrnsize)));
            if (ld32(hdl + _VRAMHDL.alpha) == 0) {
                return Common_h.FAILURE;
            }
            Libc.memset(ld32(hdl + _VRAMHDL.alpha), 0, ld32(hdl + _VRAMHDL.scrnsize));
        }
        return Common_h.SUCCESS;
    }

    public static void vram_zerofill(int hdl, int rect) {
        int ptr = 0;
        int width = 0;
        int height = 0;
        int pos = 0;
        int remain = 0;
        int p = 0;
        if (hdl != 0) {
            if (rect == 0) {
                Libc.memset(ld32(hdl + _VRAMHDL.ptr), 0, ld32(hdl + _VRAMHDL.scrnsize) * ld32(hdl + _VRAMHDL.xalign));
                if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                    Libc.memset(ld32(hdl + _VRAMHDL.alpha), 0, ld32(hdl + _VRAMHDL.scrnsize));
                }
            } else {
                pos = ld32(rect + RECT_T.left) > 0 ? ld32(rect + RECT_T.left) : 0;
                ptr = pos;
                width = (ld32(rect + RECT_T.right) < ld32(hdl + _VRAMHDL.width) ? ld32(rect + RECT_T.right) : ld32(hdl + _VRAMHDL.width)) - pos;
                pos = ld32(rect + RECT_T.top) > 0 ? ld32(rect + RECT_T.top) : 0;
                ptr += pos * ld32(hdl + _VRAMHDL.width);
                height = (ld32(rect + RECT_T.bottom) < ld32(hdl + _VRAMHDL.height) ? ld32(rect + RECT_T.bottom) : ld32(hdl + _VRAMHDL.height)) - pos;
                if (width > 0 && height > 0) {
                    p = ld32(hdl + _VRAMHDL.ptr);
                    p += ptr * ld32(hdl + _VRAMHDL.xalign);
                    remain = height;
                    do {
                        Libc.memset(p, 0, width * ld32(hdl + _VRAMHDL.xalign));
                        p += ld32(hdl + _VRAMHDL.yalign);
                    } while (--remain != 0);
                    if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                        p = ld32(hdl + _VRAMHDL.alpha) + ptr;
                        remain = height;
                        do {
                            Libc.memset(p, 0, width);
                            p += ld32(hdl + _VRAMHDL.width);
                        } while (--remain != 0);
                    }
                }
            }
        }
    }

    public static void vram_fill(int hdl, int rect, int color, int alpha) {
        final int fp = enter(16);
        int ptr = 0;
        int width = 0;
        int height = 0;
        int pos = 0;
        int remain = 0;
        int p = 0;
        int c16 = 0;
        final int c24 = fp + 0;
        final int c32 = fp + 4;
        if (hdl == 0) {
            leave(fp + 16);
            return;
        }
        if (rect == 0) {
            p = ld32(hdl + _VRAMHDL.ptr);
            remain = ld32(hdl + _VRAMHDL.scrnsize);
            switch (ld32(hdl + _VRAMHDL.bpp)) {
            case 8:
                do {
                    st8(p++, color & 0xff);
                } while (--remain != 0);
                break;
            case 16:
                c16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                do {
                    st16(p, c16 & 0xffff);
                    p += 2;
                } while (--remain != 0);
                break;
            case 24:
                st8(c24, color & 0xff);
                st8(c24 + 1, color >>> 8 & 0xff);
                st8(c24 + 2, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(c24));
                    st8(p + 1, ldu8(c24 + 1));
                    st8(p + 2, ldu8(c24 + 2));
                    p += 3;
                } while (--remain != 0);
                break;
            case 32:
                st8(c32, color & 0xff);
                st8(c32 + 1, color >>> 8 & 0xff);
                st8(c32 + 2, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(c32));
                    st8(p + 1, ldu8(c32 + 1));
                    st8(p + 2, ldu8(c32 + 2));
                    p += 4;
                } while (--remain != 0);
                break;
            default:
                break;
            }
            if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                Libc.memset(ld32(hdl + _VRAMHDL.alpha), alpha, ld32(hdl + _VRAMHDL.scrnsize));
            }
        } else {
            pos = ld32(rect + RECT_T.left) > 0 ? ld32(rect + RECT_T.left) : 0;
            ptr = pos;
            width = (ld32(rect + RECT_T.right) < ld32(hdl + _VRAMHDL.width) ? ld32(rect + RECT_T.right) : ld32(hdl + _VRAMHDL.width)) - pos;
            pos = ld32(rect + RECT_T.top) > 0 ? ld32(rect + RECT_T.top) : 0;
            ptr += pos * ld32(hdl + _VRAMHDL.width);
            height = (ld32(rect + RECT_T.bottom) < ld32(hdl + _VRAMHDL.height) ? ld32(rect + RECT_T.bottom) : ld32(hdl + _VRAMHDL.height)) - pos;
            if (width > 0 && height > 0) {
                p = ld32(hdl + _VRAMHDL.ptr);
                p += ptr * ld32(hdl + _VRAMHDL.xalign);
                switch (ld32(hdl + _VRAMHDL.bpp)) {
                case 8:
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p++, color & 0xff);
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width);
                    } while (--remain != 0);
                    break;
                case 16:
                    c16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st16(p, c16 & 0xffff);
                            p += 2;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 2);
                    } while (--remain != 0);
                    break;
                case 24:
                    st8(c24, color & 0xff);
                    st8(c24 + 1, color >>> 8 & 0xff);
                    st8(c24 + 2, color >>> 16 & 0xff);
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(c24));
                            st8(p + 1, ldu8(c24 + 1));
                            st8(p + 2, ldu8(c24 + 2));
                            p += 3;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 3);
                    } while (--remain != 0);
                    break;
                case 32:
                    st8(c32, color & 0xff);
                    st8(c32 + 1, color >>> 8 & 0xff);
                    st8(c32 + 2, color >>> 16 & 0xff);
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(c32));
                            st8(p + 1, ldu8(c32 + 1));
                            st8(p + 2, ldu8(c32 + 2));
                            p += 4;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 4);
                    } while (--remain != 0);
                    break;
                default:
                    break;
                }
                if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                    p = ld32(hdl + _VRAMHDL.alpha) + ptr;
                    remain = height;
                    do {
                        Libc.memset(p, alpha, width);
                        p += ld32(hdl + _VRAMHDL.width);
                    } while (--remain != 0);
                }
            }
        }
        leave(fp + 16);
    }

    public static void vram_filldat(int hdl, int rect, int color) {
        final int fp = enter(16);
        int ptr = 0;
        int width = 0;
        int height = 0;
        int pos = 0;
        int remain = 0;
        int p = 0;
        int c16 = 0;
        final int c24 = fp + 0;
        final int c32 = fp + 4;
        if (hdl == 0) {
            leave(fp + 16);
            return;
        }
        if (rect == 0) {
            p = ld32(hdl + _VRAMHDL.ptr);
            remain = ld32(hdl + _VRAMHDL.scrnsize);
            switch (ld32(hdl + _VRAMHDL.bpp)) {
            case 8:
                do {
                    st8(p++, color & 0xff);
                } while (--remain != 0);
                break;
            case 16:
                c16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                do {
                    st16(p, c16 & 0xffff);
                    p += 2;
                } while (--remain != 0);
                break;
            case 24:
                st8(c24, color & 0xff);
                st8(c24 + 1, color >>> 8 & 0xff);
                st8(c24 + 2, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(c24));
                    st8(p + 1, ldu8(c24 + 1));
                    st8(p + 2, ldu8(c24 + 2));
                    p += 3;
                } while (--remain != 0);
                break;
            case 32:
                st8(c32, color & 0xff);
                st8(c32 + 1, color >>> 8 & 0xff);
                st8(c32 + 2, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(c32));
                    st8(p + 1, ldu8(c32 + 1));
                    st8(p + 2, ldu8(c32 + 2));
                    p += 4;
                } while (--remain != 0);
                break;
            default:
                break;
            }
        } else {
            pos = ld32(rect + RECT_T.left) > 0 ? ld32(rect + RECT_T.left) : 0;
            ptr = pos;
            width = (ld32(rect + RECT_T.right) < ld32(hdl + _VRAMHDL.width) ? ld32(rect + RECT_T.right) : ld32(hdl + _VRAMHDL.width)) - pos;
            pos = ld32(rect + RECT_T.top) > 0 ? ld32(rect + RECT_T.top) : 0;
            ptr += pos * ld32(hdl + _VRAMHDL.width);
            height = (ld32(rect + RECT_T.bottom) < ld32(hdl + _VRAMHDL.height) ? ld32(rect + RECT_T.bottom) : ld32(hdl + _VRAMHDL.height)) - pos;
            if (width > 0 && height > 0) {
                p = ld32(hdl + _VRAMHDL.ptr);
                p += ptr * ld32(hdl + _VRAMHDL.xalign);
                switch (ld32(hdl + _VRAMHDL.bpp)) {
                case 8:
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p++, color & 0xff);
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width);
                    } while (--remain != 0);
                    break;
                case 16:
                    c16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st16(p, c16 & 0xffff);
                            p += 2;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 2);
                    } while (--remain != 0);
                    break;
                case 24:
                    st8(c24, color & 0xff);
                    st8(c24 + 1, color >>> 8 & 0xff);
                    st8(c24 + 2, color >>> 16 & 0xff);
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(c24));
                            st8(p + 1, ldu8(c24 + 1));
                            st8(p + 2, ldu8(c24 + 2));
                            p += 3;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 3);
                    } while (--remain != 0);
                    break;
                case 32:
                    st8(c32, color & 0xff);
                    st8(c32 + 1, color >>> 8 & 0xff);
                    st8(c32 + 2, color >>> 16 & 0xff);
                    remain = height;
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(c32));
                            st8(p + 1, ldu8(c32 + 1));
                            st8(p + 2, ldu8(c32 + 2));
                            p += 4;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 4);
                    } while (--remain != 0);
                    break;
                default:
                    break;
                }
            }
        }
        leave(fp + 16);
    }

    public static void vram_fillalpha(int hdl, int rect, int alpha) {
        int ptr = 0;
        int width = 0;
        int height = 0;
        int pos = 0;
        int remain = 0;
        int p = 0;
        if (hdl == 0 || ld32(hdl + _VRAMHDL.alpha) == 0) {
            return;
        }
        if (rect == 0) {
            p = ld32(hdl + _VRAMHDL.ptr);
            remain = ld32(hdl + _VRAMHDL.scrnsize);
            Libc.memset(ld32(hdl + _VRAMHDL.alpha), alpha, ld32(hdl + _VRAMHDL.scrnsize));
        } else {
            pos = ld32(rect + RECT_T.left) > 0 ? ld32(rect + RECT_T.left) : 0;
            ptr = pos;
            width = (ld32(rect + RECT_T.right) < ld32(hdl + _VRAMHDL.width) ? ld32(rect + RECT_T.right) : ld32(hdl + _VRAMHDL.width)) - pos;
            pos = ld32(rect + RECT_T.top) > 0 ? ld32(rect + RECT_T.top) : 0;
            ptr += pos * ld32(hdl + _VRAMHDL.width);
            height = (ld32(rect + RECT_T.bottom) < ld32(hdl + _VRAMHDL.height) ? ld32(rect + RECT_T.bottom) : ld32(hdl + _VRAMHDL.height)) - pos;
            if (width > 0 && height > 0) {
                p = ld32(hdl + _VRAMHDL.alpha) + ptr;
                remain = height;
                do {
                    Libc.memset(p, alpha, width);
                    p += ld32(hdl + _VRAMHDL.width);
                } while (--remain != 0);
            }
        }
    }

    public static void vram_fillex(int hdl, int rect, int color, int alpha) {
        final int fp = enter(48);
        int ptr = 0;
        int width = 0;
        int height = 0;
        int pos = 0;
        int remain = 0;
        int p = 0;
        int tmp = 0;
        final int c16 = fp + 0;
        final int c24 = fp + 12;
        final int c32 = fp + 24;
        if (hdl == 0) {
            leave(fp + 48);
            return;
        }
        if (rect == 0) {
            p = ld32(hdl + _VRAMHDL.ptr);
            remain = ld32(hdl + _VRAMHDL.scrnsize);
            switch (ld32(hdl + _VRAMHDL.bpp)) {
            case 16:
                tmp = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                st32(c16, tmp & Vramhdl_h.B16MASK);
                st32(c16 + 4, tmp & Vramhdl_h.G16MASK);
                st32(c16 + 8, tmp & Vramhdl_h.R16MASK);
                tmp = 64 - alpha;
                do {
                    int s = 0;
                    int d = 0;
                    s = ldu16(p);
                    d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * tmp >> 6) & Vramhdl_h.B16MASK;
                    d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * tmp >> 6) & Vramhdl_h.G16MASK;
                    d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * tmp >> 6) & Vramhdl_h.R16MASK;
                    st16(p, d & 0xffff);
                    p += 2;
                } while (--remain != 0);
                break;
            case 24:
                st32(c24, color & 0xff);
                st32(c24 + 4, color >>> 8 & 0xff);
                st32(c24 + 8, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(p) + ((ld32(c24) - ldu8(p)) * alpha >> 6) & 0xff);
                    st8(p + 1, ldu8(p + 1) + ((ld32(c24 + 4) - ldu8(p + 1)) * alpha >> 6) & 0xff);
                    st8(p + 2, ldu8(p + 2) + ((ld32(c24 + 8) - ldu8(p + 2)) * alpha >> 6) & 0xff);
                    p += 3;
                } while (--remain != 0);
                break;
            case 32:
                st32(c32, color & 0xff);
                st32(c32 + 4, color >>> 8 & 0xff);
                st32(c32 + 8, color >>> 16 & 0xff);
                do {
                    st8(p, ldu8(p) + ((ld32(c32) - ldu8(p)) * alpha >> 6) & 0xff);
                    st8(p + 1, ldu8(p + 1) + ((ld32(c32 + 4) - ldu8(p + 1)) * alpha >> 6) & 0xff);
                    st8(p + 2, ldu8(p + 2) + ((ld32(c32 + 8) - ldu8(p + 2)) * alpha >> 6) & 0xff);
                    p += 4;
                } while (--remain != 0);
                break;
            default:
                break;
            }
        } else {
            pos = ld32(rect + RECT_T.left) > 0 ? ld32(rect + RECT_T.left) : 0;
            ptr = pos;
            width = (ld32(rect + RECT_T.right) < ld32(hdl + _VRAMHDL.width) ? ld32(rect + RECT_T.right) : ld32(hdl + _VRAMHDL.width)) - pos;
            pos = ld32(rect + RECT_T.top) > 0 ? ld32(rect + RECT_T.top) : 0;
            ptr += pos * ld32(hdl + _VRAMHDL.width);
            height = (ld32(rect + RECT_T.bottom) < ld32(hdl + _VRAMHDL.height) ? ld32(rect + RECT_T.bottom) : ld32(hdl + _VRAMHDL.height)) - pos;
            if (width > 0 && height > 0) {
                p = ld32(hdl + _VRAMHDL.ptr);
                p += ptr * ld32(hdl + _VRAMHDL.xalign);
                switch (ld32(hdl + _VRAMHDL.bpp)) {
                case 16:
                    tmp = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
                    st32(c16, tmp & Vramhdl_h.B16MASK);
                    st32(c16 + 4, tmp & Vramhdl_h.G16MASK);
                    st32(c16 + 8, tmp & Vramhdl_h.R16MASK);
                    tmp = 64 - alpha;
                    remain = height;
                    do {
                        int r = width;
                        do {
                            int s = 0;
                            int d = 0;
                            s = ldu16(p);
                            d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * tmp >> 6) & Vramhdl_h.B16MASK;
                            d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * tmp >> 6) & Vramhdl_h.G16MASK;
                            d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * tmp >> 6) & Vramhdl_h.R16MASK;
                            st16(p, d & 0xffff);
                            p += 2;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 2);
                    } while (--remain != 0);
                    break;
                case 24:
                    remain = height;
                    st32(c24, color & 0xff);
                    st32(c24 + 4, color >>> 8 & 0xff);
                    st32(c24 + 8, color >>> 16 & 0xff);
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(p) + ((ld32(c24) - ldu8(p)) * alpha >> 6) & 0xff);
                            st8(p + 1, ldu8(p + 1) + ((ld32(c24 + 4) - ldu8(p + 1)) * alpha >> 6) & 0xff);
                            st8(p + 2, ldu8(p + 2) + ((ld32(c24 + 8) - ldu8(p + 2)) * alpha >> 6) & 0xff);
                            p += 3;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 3);
                    } while (--remain != 0);
                    break;
                case 32:
                    remain = height;
                    st32(c32, color & 0xff);
                    st32(c32 + 4, color >>> 8 & 0xff);
                    st32(c32 + 8, color >>> 16 & 0xff);
                    do {
                        int r = width;
                        do {
                            st8(p, ldu8(p) + ((ld32(c32) - ldu8(p)) * alpha >> 6) & 0xff);
                            st8(p + 1, ldu8(p + 1) + ((ld32(c32 + 4) - ldu8(p + 1)) * alpha >> 6) & 0xff);
                            st8(p + 2, ldu8(p + 2) + ((ld32(c32 + 8) - ldu8(p + 2)) * alpha >> 6) & 0xff);
                            p += 4;
                        } while (--r != 0);
                        p += (ld32(hdl + _VRAMHDL.yalign) - width * 4);
                    } while (--remain != 0);
                    break;
                default:
                    break;
                }
            }
        }
        leave(fp + 48);
    }

    public static int vram_resize(int base, int width, int height, int bpp) {
        int ret = 0;
        int rsz = 0;
        L2: {
            L1: {
                if (base == 0) {
                    break L2;
                }
                ret = vram_create(width, height, ld32(base + _VRAMHDL.alpha) != 0 ? 1 : 0, bpp);
                if (ret == 0) {
                    break L2;
                }
                rsz = Resize.resize(width, height, ld32(base + _VRAMHDL.width), ld32(base + _VRAMHDL.height));
                if (rsz == 0) {
                    break L1;
                }
                Fn.V_IIIIII(ld32(rsz + _RSZHDL.func)).call(rsz, Resize.resize_gettype(bpp, ld32(base + _VRAMHDL.bpp)), ld32(ret + _VRAMHDL.ptr), ld32(ret + _VRAMHDL.yalign), ld32(base + _VRAMHDL.ptr), ld32(base + _VRAMHDL.yalign));
                if (ld32(base + _VRAMHDL.alpha) != 0) {
                    Fn.V_IIIIII(ld32(rsz + _RSZHDL.func)).call(rsz, Resize_h.RSZFN_8BPP, ld32(ret + _VRAMHDL.alpha), ld32(ret + _VRAMHDL.width), ld32(base + _VRAMHDL.alpha), ld32(base + _VRAMHDL.width));
                }
                Libc.free(rsz);
                return ret;
            }
            vram_destroy(ret);
        }
        return 0;
    }

    public static void vram_getrect(int hdl, int rct) {
        int x = 0;
        int y = 0;
        if (hdl != 0 && rct != 0) {
            x = ld32(hdl + _VRAMHDL.posx);
            y = ld32(hdl + _VRAMHDL.posy);
            st32(rct + RECT_T.left, x);
            st32(rct + RECT_T.top, y);
            st32(rct + RECT_T.right, x + ld32(hdl + _VRAMHDL.width));
            st32(rct + RECT_T.bottom, y + ld32(hdl + _VRAMHDL.height));
        }
    }

    public static int vram_dupe(int hdl) {
        int ret = 0;
        int size = 0;
        int datsize = 0;
        L1: {
            ret = 0;
            if (hdl == 0) {
                break L1;
            }
            datsize = ld32(hdl + _VRAMHDL.scrnsize) * ld32(hdl + _VRAMHDL.xalign);
            size = _VRAMHDL.SIZEOF;
            size += datsize;
            if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                size += ld32(hdl + _VRAMHDL.scrnsize);
            }
            ret = Libc.malloc(size);
            if (ret == 0) {
                break L1;
            }
            copy(ret, hdl, _VRAMHDL.SIZEOF);
            if (ld32(hdl + _VRAMHDL.alpha) != 0) {
                st32(ret + _VRAMHDL.alpha, ret + 1 * _VRAMHDL.SIZEOF);
                Libc.memcpy(ld32(ret + _VRAMHDL.alpha), ld32(hdl + _VRAMHDL.alpha), ld32(hdl + _VRAMHDL.scrnsize));
                st32(ret + _VRAMHDL.ptr, ld32(ret + _VRAMHDL.alpha) + ld32(hdl + _VRAMHDL.scrnsize));
            } else {
                st32(ret + _VRAMHDL.ptr, ret + 1 * _VRAMHDL.SIZEOF);
            }
            Libc.memcpy(ld32(ret + _VRAMHDL.ptr), ld32(hdl + _VRAMHDL.ptr), datsize);
        }
        return ret;
    }

    public static int vram_cliprect(int clip, int vram, int rct) {
        if (vram == 0) {
            return Common_h.FAILURE;
        }
        if (rct == 0) {
            st32(clip + RECT_T.left, 0);
            st32(clip + RECT_T.top, 0);
            st32(clip + RECT_T.right, ld32(vram + _VRAMHDL.width));
            st32(clip + RECT_T.bottom, ld32(vram + _VRAMHDL.height));
            return Common_h.SUCCESS;
        }
        if (ld32(rct + RECT_T.bottom) <= 0 || ld32(rct + RECT_T.right) <= 0 || ld32(rct + RECT_T.left) >= ld32(vram + _VRAMHDL.width) || ld32(rct + RECT_T.top) >= ld32(vram + _VRAMHDL.height)) {
            return Common_h.FAILURE;
        }
        st32(clip + RECT_T.left, ld32(rct + RECT_T.left) > 0 ? ld32(rct + RECT_T.left) : 0);
        st32(clip + RECT_T.top, ld32(rct + RECT_T.top) > 0 ? ld32(rct + RECT_T.top) : 0);
        st32(clip + RECT_T.right, ld32(rct + RECT_T.right) < ld32(vram + _VRAMHDL.width) ? ld32(rct + RECT_T.right) : ld32(vram + _VRAMHDL.width));
        st32(clip + RECT_T.bottom, ld32(rct + RECT_T.bottom) < ld32(vram + _VRAMHDL.height) ? ld32(rct + RECT_T.bottom) : ld32(vram + _VRAMHDL.height));
        if (ld32(clip + RECT_T.top) >= ld32(clip + RECT_T.bottom) || ld32(clip + RECT_T.left) >= ld32(clip + RECT_T.right)) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int vram_cliprectex(int clip, int vram, int rct) {
        if (vram == 0 || clip == 0) {
            return Common_h.FAILURE;
        }
        vram_getrect(vram, clip);
        if (rct == 0) {
            return Common_h.SUCCESS;
        }
        st32(clip + RECT_T.left, ld32(clip + RECT_T.left) > ld32(rct + RECT_T.left) ? ld32(clip + RECT_T.left) : ld32(rct + RECT_T.left));
        st32(clip + RECT_T.top, ld32(clip + RECT_T.top) > ld32(rct + RECT_T.top) ? ld32(clip + RECT_T.top) : ld32(rct + RECT_T.top));
        st32(clip + RECT_T.right, ld32(clip + RECT_T.right) < ld32(rct + RECT_T.right) ? ld32(clip + RECT_T.right) : ld32(rct + RECT_T.right));
        st32(clip + RECT_T.bottom, ld32(clip + RECT_T.bottom) < ld32(rct + RECT_T.bottom) ? ld32(clip + RECT_T.bottom) : ld32(rct + RECT_T.bottom));
        if (ld32(clip + RECT_T.left) >= ld32(clip + RECT_T.right) || ld32(clip + RECT_T.top) >= ld32(clip + RECT_T.bottom)) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }
}
