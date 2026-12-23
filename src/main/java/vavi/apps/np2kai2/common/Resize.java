// ported from np2kai: common/resize.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._RSZEX;
import vavi.apps.np2kai2.struct._RSZHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * resize.c
 */
@SuppressWarnings("unused")
public final class Resize {

    private Resize() {}

    public static final int RESIZE_HDIF = 1;
    public static final int RESIZE_VDIF = 2;
    public static final int MXBITS = 8;
    public static final int MYBITS = 8;
    public static final int MULTIX = 256;
    public static final int MULTIY = 256;
    public static final int MXMASK = 255;
    public static final int MYMASK = 255;
    public static final int B16BIT = 5;
    public static final int G16BIT = 6;
    public static final int R16BIT = 5;
    public static final int B16SFT = 0;
    public static final int G16SFT = 5;
    public static final int R16SFT = 11;

    public static final int cnvcpy = alloc(36, 4);
    public static final int fnaamix = alloc(36, 4);
    public static final int fnaaout = alloc(36, 4);

    public static final int fp_aamix16 = fn((Fn.V_III) Resize::aamix16);
    public static final int fp_aamix24 = fn((Fn.V_III) Resize::aamix24);
    public static final int fp_aamix32 = fn((Fn.V_III) Resize::aamix32);
    public static final int fp_aamix8 = fn((Fn.V_III) Resize::aamix8);
    public static final int fp_aaout16 = fn((Fn.V_II) Resize::aaout16);
    public static final int fp_aaout16by24 = fn((Fn.V_II) Resize::aaout16by24);
    public static final int fp_aaout16by32 = fn((Fn.V_II) Resize::aaout16by32);
    public static final int fp_aaout24 = fn((Fn.V_II) Resize::aaout24);
    public static final int fp_aaout24by16 = fn((Fn.V_II) Resize::aaout24by16);
    public static final int fp_aaout32 = fn((Fn.V_II) Resize::aaout32);
    public static final int fp_aaout32by16 = fn((Fn.V_II) Resize::aaout32by16);
    public static final int fp_aaout32by24 = fn((Fn.V_II) Resize::aaout32by24);
    public static final int fp_aaout8 = fn((Fn.V_II) Resize::aaout8);
    public static final int fp_areaavefunc = fn((Fn.V_IIIIII) Resize::areaavefunc);
    public static final int fp_cc16 = fn((Fn.V_III) Resize::cc16);
    public static final int fp_cc16by24 = fn((Fn.V_III) Resize::cc16by24);
    public static final int fp_cc16by32 = fn((Fn.V_III) Resize::cc16by32);
    public static final int fp_cc24 = fn((Fn.V_III) Resize::cc24);
    public static final int fp_cc24by16 = fn((Fn.V_III) Resize::cc24by16);
    public static final int fp_cc32 = fn((Fn.V_III) Resize::cc32);
    public static final int fp_cc32by16 = fn((Fn.V_III) Resize::cc32by16);
    public static final int fp_cc32by24 = fn((Fn.V_III) Resize::cc32by24);
    public static final int fp_cc8 = fn((Fn.V_III) Resize::cc8);
    public static final int fp_fastcopyfunc = fn((Fn.V_IIIIII) Resize::fastcopyfunc);

    /** initial values of the static data */
    public static void init_() {
        init32(cnvcpy, fp_cc8, fp_cc16, fp_cc24, fp_cc32, fp_cc16by24, fp_cc16by32, fp_cc24by16, fp_cc32by16, fp_cc32by24);
        init32(fnaamix, fp_aamix8, fp_aamix16, fp_aamix24, fp_aamix32, fp_aamix24, fp_aamix32, fp_aamix16, fp_aamix16, fp_aamix24);
        init32(fnaaout, fp_aaout8, fp_aaout16, fp_aaout24, fp_aaout32, fp_aaout16by24, fp_aaout16by32, fp_aaout24by16, fp_aaout32by16, fp_aaout32by24);
    }

    public static void cc16by24(int hdl, int dst, int src) {
        int width = 0;
        int col = 0;
        width = ld32(hdl + _RSZHDL.width);
        do {
            col = ldu8(src) >> 8 - B16BIT << B16SFT;
            col += ldu8(src + 1) >> 8 - G16BIT << G16SFT;
            col += ldu8(src + 2) >> 8 - R16BIT << R16SFT;
            st16(dst, col & 0xffff);
            src += 3;
            dst += 2;
        } while (--width != 0);
    }

    public static void cc16by32(int hdl, int dst, int src) {
        int width = 0;
        int col = 0;
        width = ld32(hdl + _RSZHDL.width);
        do {
            col = ldu8(src) >> 8 - B16BIT << B16SFT;
            col += ldu8(src + 1) >> 8 - G16BIT << G16SFT;
            col += ldu8(src + 2) >> 8 - R16BIT << R16SFT;
            st16(dst, col & 0xffff);
            src += 4;
            dst += 2;
        } while (--width != 0);
    }

    public static void cc24by16(int hdl, int dst, int src) {
        int width = 0;
        int col = 0;
        int tmp = 0;
        width = ld32(hdl + _RSZHDL.width);
        do {
            col = ldu16(src);
            tmp = col >>> B16SFT & (1 << B16BIT) - 1;
            st8(dst, (tmp << 8 - B16BIT) + (tmp >>> B16BIT * 2 - 8) & 0xff);
            tmp = col >>> G16SFT & (1 << G16BIT) - 1;
            st8(dst + 1, (tmp << 8 - G16BIT) + (tmp >>> G16BIT * 2 - 8) & 0xff);
            tmp = col >>> R16SFT & (1 << R16BIT) - 1;
            st8(dst + 2, (tmp << 8 - R16BIT) + (tmp >>> R16BIT * 2 - 8) & 0xff);
            src += 2;
            dst += 3;
        } while (--width != 0);
    }

    public static void cc32by16(int hdl, int dst, int src) {
        int width = 0;
        int col = 0;
        int tmp = 0;
        width = ld32(hdl + _RSZHDL.width);
        do {
            col = ldu16(src);
            tmp = col >>> B16SFT & (1 << B16BIT) - 1;
            st8(dst, (tmp << 8 - B16BIT) + (tmp >>> B16BIT * 2 - 8) & 0xff);
            tmp = col >>> G16SFT & (1 << G16BIT) - 1;
            st8(dst + 1, (tmp << 8 - G16BIT) + (tmp >>> G16BIT * 2 - 8) & 0xff);
            tmp = col >>> R16SFT & (1 << R16BIT) - 1;
            st8(dst + 2, (tmp << 8 - R16BIT) + (tmp >>> R16BIT * 2 - 8) & 0xff);
            src += 2;
            dst += 4;
        } while (--width != 0);
    }

    public static void cc32by24(int hdl, int dst, int src) {
        int width = 0;
        width = ld32(hdl + _RSZHDL.width);
        do {
            st8(dst, ldu8(src));
            st8(dst + 1, ldu8(src + 1));
            st8(dst + 2, ldu8(src + 2));
            src += 3;
            dst += 4;
        } while (--width != 0);
    }

    public static void cc8(int hdl, int dst, int src) {
        Libc.memcpy(dst, src, ld32(hdl + _RSZHDL.width));
    }

    public static void cc16(int hdl, int dst, int src) {
        Libc.memcpy(dst, src, ld32(hdl + _RSZHDL.width) * 2);
    }

    public static void cc24(int hdl, int dst, int src) {
        Libc.memcpy(dst, src, ld32(hdl + _RSZHDL.width) * 3);
    }

    public static void cc32(int hdl, int dst, int src) {
        Libc.memcpy(dst, src, ld32(hdl + _RSZHDL.width) * 4);
    }

    public static void fastcopyfunc(int hdl, int type, int dst, int dalign, int src, int salign) {
        int height = 0;
        int cnv = 0;
        if (Integer.compareUnsigned(type, Resize_h.RSZFNMAX) >= 0) {
            return;
        }
        height = ld32(hdl + _RSZHDL.height);
        cnv = ld32(cnvcpy + type * 4);
        do {
            Fn.V_III(cnv).call(hdl, dst, src);
            src += salign;
            dst += dalign;
        } while (--height != 0);
    }

    public static int fastcopy(int width, int height) {
        int ret = 0;
        ret = Libc.malloc(_RSZHDL.SIZEOF);
        if (ret != 0) {
            st32(ret + _RSZHDL.func, fp_fastcopyfunc);
            st32(ret + _RSZHDL.width, width);
            st32(ret + _RSZHDL.height, height);
        }
        return ret;
    }

    public static void aamix8(int hdl, int src, int volume) {
        int buf = 0;
        int posx = 0;
        int i = 0;
        int curx = 0;
        int vol = 0;
        buf = ld32(hdl + _RSZEX.buf);
        posx = 0;
        for (i = 0; i < ld32(hdl + _RSZEX.orgx); i++) {
            curx = ld32(ld32(hdl + _RSZEX.h) + i * 4);
            while ((curx ^ posx) >>> MXBITS != 0) {
                vol = (MULTIX - (posx & MXMASK)) * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
                buf += 4;
                posx &= ~MXMASK;
                posx += MULTIX;
            }
            curx -= posx;
            if (curx != 0) {
                posx += curx;
                vol = curx * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
            }
            src++;
        }
    }

    public static void aamix16(int hdl, int src, int volume) {
        int buf = 0;
        int posx = 0;
        int i = 0;
        int col = 0;
        int r = 0;
        int g = 0;
        int b = 0;
        int curx = 0;
        int vol = 0;
        buf = ld32(hdl + _RSZEX.buf);
        posx = 0;
        for (i = 0; i < ld32(hdl + _RSZEX.orgx); i++) {
            col = ldu16(src);
            src += 2;
            b = col >>> B16SFT & (1 << B16BIT) - 1;
            g = col >>> G16SFT & (1 << G16BIT) - 1;
            r = col >>> R16SFT & (1 << R16BIT) - 1;
            curx = ld32(ld32(hdl + _RSZEX.h) + i * 4);
            while ((curx ^ posx) >>> MXBITS != 0) {
                vol = (MULTIX - (posx & MXMASK)) * volume;
                st32(buf, ld32(buf) + b * vol);
                st32(buf + 4, ld32(buf + 4) + g * vol);
                st32(buf + 8, ld32(buf + 8) + r * vol);
                buf += 12;
                posx &= ~MXMASK;
                posx += MULTIX;
            }
            curx -= posx;
            if (curx != 0) {
                posx += curx;
                vol = curx * volume;
                st32(buf, ld32(buf) + b * vol);
                st32(buf + 4, ld32(buf + 4) + g * vol);
                st32(buf + 8, ld32(buf + 8) + r * vol);
            }
        }
    }

    public static void aamix24(int hdl, int src, int volume) {
        int buf = 0;
        int posx = 0;
        int i = 0;
        int curx = 0;
        int vol = 0;
        buf = ld32(hdl + _RSZEX.buf);
        posx = 0;
        for (i = 0; i < ld32(hdl + _RSZEX.orgx); i++) {
            curx = ld32(ld32(hdl + _RSZEX.h) + i * 4);
            while ((curx ^ posx) >>> MXBITS != 0) {
                vol = (MULTIX - (posx & MXMASK)) * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
                st32(buf + 4, ld32(buf + 4) + ldu8(src + 1) * vol);
                st32(buf + 8, ld32(buf + 8) + ldu8(src + 2) * vol);
                buf += 12;
                posx &= ~MXMASK;
                posx += MULTIX;
            }
            curx -= posx;
            if (curx != 0) {
                posx += curx;
                vol = curx * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
                st32(buf + 4, ld32(buf + 4) + ldu8(src + 1) * vol);
                st32(buf + 8, ld32(buf + 8) + ldu8(src + 2) * vol);
            }
            src += 3;
        }
    }

    public static void aamix32(int hdl, int src, int volume) {
        int buf = 0;
        int posx = 0;
        int i = 0;
        int curx = 0;
        int vol = 0;
        buf = ld32(hdl + _RSZEX.buf);
        posx = 0;
        for (i = 0; i < ld32(hdl + _RSZEX.orgx); i++) {
            curx = ld32(ld32(hdl + _RSZEX.h) + i * 4);
            while ((curx ^ posx) >>> MXBITS != 0) {
                vol = (MULTIX - (posx & MXMASK)) * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
                st32(buf + 4, ld32(buf + 4) + ldu8(src + 1) * vol);
                st32(buf + 8, ld32(buf + 8) + ldu8(src + 2) * vol);
                buf += 16;
                posx &= ~MXMASK;
                posx += MULTIX;
            }
            curx -= posx;
            if (curx != 0) {
                posx += curx;
                vol = curx * volume;
                st32(buf, ld32(buf) + ldu8(src) * vol);
                st32(buf + 4, ld32(buf + 4) + ldu8(src + 1) * vol);
                st32(buf + 8, ld32(buf + 8) + ldu8(src + 2) * vol);
            }
            src += 4;
        }
    }

    public static void aaout8(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            st8(dst++, ld32((buf += 4) - 4) >>> MXBITS + MYBITS & 0xff);
        } while (--rem != 0);
    }

    public static void aaout16(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        int tmp = 0;
        int col = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            tmp = ld32(buf) + (ld32(buf) >>> 8 - B16BIT);
            col = tmp >>> MXBITS + MYBITS - B16SFT & (1 << B16BIT) - 1 << B16SFT;
            tmp = ld32(buf + 4) + (ld32(buf + 4) >>> 8 - G16BIT);
            col += tmp >>> MXBITS + MYBITS - G16SFT & (1 << G16BIT) - 1 << G16SFT;
            tmp = ld32(buf + 8) + (ld32(buf + 8) >>> 8 - R16BIT);
            col += tmp >>> MXBITS + MYBITS - R16SFT & (1 << R16BIT) - 1 << R16SFT;
            st16(dst, col & 0xffff);
            dst += 2;
            buf += 12;
        } while (--rem != 0);
    }

    public static void aaout24(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width) * 3;
        do {
            st8(dst++, ld32((buf += 4) - 4) >>> MXBITS + MYBITS & 0xff);
        } while (--rem != 0);
    }

    public static void aaout32(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width) * 4;
        do {
            st8(dst++, ld32((buf += 4) - 4) >>> MXBITS + MYBITS & 0xff);
        } while (--rem != 0);
    }

    public static void aaout16by24(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        int col = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            col = ld32(buf) >>> MXBITS + MYBITS + 8 - B16BIT - B16SFT & (1 << B16BIT) - 1 << B16SFT;
            col += ld32(buf + 4) >>> MXBITS + MYBITS + 8 - G16BIT - G16SFT & (1 << G16BIT) - 1 << G16SFT;
            col += ld32(buf + 8) >>> MXBITS + MYBITS + 8 - R16BIT - R16SFT & (1 << R16BIT) - 1 << R16SFT;
            st16(dst, col & 0xffff);
            dst += 2;
            buf += 12;
        } while (--rem != 0);
    }

    public static void aaout16by32(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        int col = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            col = ld32(buf) >>> MXBITS + MYBITS + 8 - B16BIT - B16SFT & (1 << B16BIT) - 1 << B16SFT;
            col += ld32(buf + 4) >>> MXBITS + MYBITS + 8 - G16BIT - G16SFT & (1 << G16BIT) - 1 << G16SFT;
            col += ld32(buf + 8) >>> MXBITS + MYBITS + 8 - R16BIT - R16SFT & (1 << R16BIT) - 1 << R16SFT;
            st16(dst, col & 0xffff);
            dst += 2;
            buf += 16;
        } while (--rem != 0);
    }

    public static void aaout24by16(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            st8(dst, ld32(buf) >>> MXBITS + MYBITS - 8 + B16BIT & 0xff);
            st8(dst + 1, ld32(buf + 4) >>> MXBITS + MYBITS - 8 + G16BIT & 0xff);
            st8(dst + 2, ld32(buf + 8) >>> MXBITS + MYBITS - 8 + R16BIT & 0xff);
            dst += 3;
            buf += 12;
        } while (--rem != 0);
    }

    public static void aaout32by16(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            st8(dst, ld32(buf) >>> MXBITS + MYBITS - 8 + B16BIT & 0xff);
            st8(dst + 1, ld32(buf + 4) >>> MXBITS + MYBITS - 8 + G16BIT & 0xff);
            st8(dst + 2, ld32(buf + 8) >>> MXBITS + MYBITS - 8 + R16BIT & 0xff);
            dst += 4;
            buf += 12;
        } while (--rem != 0);
    }

    public static void aaout32by24(int hdl, int dst) {
        int buf = 0;
        int rem = 0;
        buf = ld32(hdl + _RSZEX.buf);
        rem = ld32(hdl + _RSZEX.width);
        do {
            st8(dst, ld32(buf) >>> MXBITS + MYBITS & 0xff);
            st8(dst + 1, ld32(buf + 4) >>> MXBITS + MYBITS & 0xff);
            st8(dst + 2, ld32(buf + 8) >>> MXBITS + MYBITS & 0xff);
            dst += 4;
            buf += 12;
        } while (--rem != 0);
    }

    public static void areaavefunc(int hdl, int type, int dst, int dalign, int src, int salign) {
        int aamix = 0;
        int aaout = 0;
        int posy = 0;
        int i = 0;
        int cury = 0;
        if (Integer.compareUnsigned(type, Resize_h.RSZFNMAX) >= 0) {
            return;
        }
        aamix = ld32(fnaamix + type * 4);
        aaout = ld32(fnaaout + type * 4);
        Libc.memset(ld32(hdl + _RSZEX.buf), 0, ld32(hdl + _RSZEX.bufsize));
        posy = 0;
        for (i = 0; Integer.compareUnsigned(i, ld32(hdl + _RSZEX.orgy)) < 0; i++) {
            cury = Integer.divideUnsigned((i + 1 << MYBITS) * ld32(hdl + _RSZEX.height), ld32(hdl + _RSZEX.orgy));
            while ((cury ^ posy) >>> MYBITS != 0) {
                Fn.V_III(aamix).call(hdl, src, MULTIY - (posy & MYMASK));
                Fn.V_II(aaout).call(hdl, dst);
                dst += dalign;
                Libc.memset(ld32(hdl + _RSZEX.buf), 0, ld32(hdl + _RSZEX.bufsize));
                posy &= ~MYMASK;
                posy += MULTIY;
            }
            cury -= posy;
            if (cury != 0) {
                posy += cury;
                Fn.V_III(aamix).call(hdl, src, cury);
            }
            src += salign;
        }
    }

    public static int areaave(int width, int height, int orgx, int orgy) {
        int dstcnt = 0;
        int tbls = 0;
        int rszex = 0;
        int ptr = 0;
        int i = 0;
        dstcnt = width * 3;
        tbls = orgx + orgy + dstcnt;
        rszex = Libc.malloc(_RSZEX.SIZEOF + tbls * 4);
        if (rszex != 0) {
            st32(rszex + _RSZEX.func, fp_areaavefunc);
            st32(rszex + _RSZEX.width, width);
            st32(rszex + _RSZEX.height, height);
            st32(rszex + _RSZEX.orgx, orgx);
            st32(rszex + _RSZEX.orgy, orgy);
            ptr = rszex + 1 * _RSZEX.SIZEOF;
            st32(rszex + _RSZEX.h, ptr);
            i = 0;
            do {
                i++;
                st32((ptr += 4) - 4, Integer.divideUnsigned((i << MXBITS) * width, orgx));
            } while (Integer.compareUnsigned(i, orgx) < 0);
            st32(rszex + _RSZEX.buf, ptr);
            st32(rszex + _RSZEX.bufsize, dstcnt * 4);
        }
        return rszex;
    }

    public static int resize_gettype(int dbpp, int sbpp) {
        int ret = 0;
        if (dbpp == 8) {
            ret = Resize_h.RSZFN_8BPP;
        } else if (dbpp == 16) {
            ret = sbpp == 24 ? Resize_h.RSZFN_16BY24 : Resize_h.RSZFN_16BPP;
        } else if (dbpp == 24) {
            ret = sbpp == 16 ? Resize_h.RSZFN_24BY16 : Resize_h.RSZFN_24BPP;
        } else if (dbpp == 32) {
            ret = sbpp == 16 ? Resize_h.RSZFN_32BY16 : sbpp == 24 ? Resize_h.RSZFN_32BY24 : Resize_h.RSZFN_32BPP;
        } else {
            ret = Resize_h.RSZFNMAX;
        }
        if (dbpp != sbpp && Integer.compareUnsigned(ret, Resize_h.RSZFN_16BY24) < 0) {
            ret = Resize_h.RSZFNMAX;
        }
        return ret;
    }

    public static int resize(int xdst, int ydst, int xsrc, int ysrc) {
        int flag = 0;
        L1: {
            flag = 0;
            if (xsrc <= 0 || xdst <= 0) {
                break L1;
            }
            if (xsrc != xdst) {
                flag += RESIZE_HDIF;
            }
            if (ysrc <= 0 || ydst <= 0) {
                break L1;
            }
            if (ysrc != ydst) {
                flag += RESIZE_VDIF;
            }
            if (flag == 0) {
                return fastcopy(xdst, ydst);
            }
            return areaave(xdst, ydst, xsrc, ysrc);
        }
        return 0;
    }
}
