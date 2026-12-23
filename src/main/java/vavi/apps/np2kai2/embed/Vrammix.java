// ported from np2kai: embed/vrammix.c

package vavi.apps.np2kai2.embed;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.sdl.Fontmng_h;
import vavi.apps.np2kai2.struct.MIXRECTEX;
import vavi.apps.np2kai2.struct.MIX_RECT;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct._FNTDAT;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * vrammix.c
 */
@SuppressWarnings("unused")
public final class Vrammix {

    private Vrammix() {}

    public static final int VRAMALPHABASE = 1;
    public static final int FDATDEPTHBASE = 1;

    public static final int fp_vramsub_txt16a = fn((Fn.V_IIII) Vrammix::vramsub_txt16a);
    public static final int fp_vramsub_txt16e = fn((Fn.V_IIII) Vrammix::vramsub_txt16e);
    public static final int fp_vramsub_txt16p = fn((Fn.V_IIII) Vrammix::vramsub_txt16p);
    public static final int fp_vramsub_txt24a = fn((Fn.V_IIII) Vrammix::vramsub_txt24a);
    public static final int fp_vramsub_txt24e = fn((Fn.V_IIII) Vrammix::vramsub_txt24e);
    public static final int fp_vramsub_txt24p = fn((Fn.V_IIII) Vrammix::vramsub_txt24p);
    public static final int fp_vramsub_txt32a = fn((Fn.V_IIII) Vrammix::vramsub_txt32a);
    public static final int fp_vramsub_txt32e = fn((Fn.V_IIII) Vrammix::vramsub_txt32e);
    public static final int fp_vramsub_txt32p = fn((Fn.V_IIII) Vrammix::vramsub_txt32p);
    public static final int fp_vramsub_txt8p = fn((Fn.V_IIII) Vrammix::vramsub_txt8p);

    public static int cpyrect(int r, int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int p = fp + 0;
        int width = 0;
        int height = 0;
        if (dst == 0 || src == 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (pt != 0) {
            copy(p, pt, POINT_T.SIZEOF);
        } else {
            st32(p + POINT_T.x, 0);
            st32(p + POINT_T.y, 0);
        }
        st32(r + MIX_RECT.srcpos, 0);
        if (rct != 0) {
            width = ld32(rct + RECT_T.right) < ld32(src + _VRAMHDL.width) ? ld32(rct + RECT_T.right) : ld32(src + _VRAMHDL.width);
            if (ld32(rct + RECT_T.left) >= 0) {
                st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) + ld32(rct + RECT_T.left));
                width -= ld32(rct + RECT_T.left);
            } else {
                st32(p + POINT_T.x, ld32(p + POINT_T.x) - ld32(rct + RECT_T.left));
            }
            height = ld32(rct + RECT_T.bottom) < ld32(src + _VRAMHDL.height) ? ld32(rct + RECT_T.bottom) : ld32(src + _VRAMHDL.height);
            if (ld32(rct + RECT_T.top) >= 0) {
                st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) + ld32(rct + RECT_T.top) * ld32(src + _VRAMHDL.width));
                height -= ld32(rct + RECT_T.top);
            } else {
                st32(p + POINT_T.y, ld32(p + POINT_T.y) - ld32(rct + RECT_T.top));
            }
        } else {
            width = ld32(src + _VRAMHDL.width);
            height = ld32(src + _VRAMHDL.height);
        }
        st32(r + MIX_RECT.dstpos, 0);
        st32(r + MIX_RECT.width, width + ld32(p + POINT_T.x) < ld32(dst + _VRAMHDL.width) ? width + ld32(p + POINT_T.x) : ld32(dst + _VRAMHDL.width));
        if (ld32(p + POINT_T.x) > 0) {
            st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + ld32(p + POINT_T.x));
            st32(r + MIX_RECT.width, (ld32(r + MIX_RECT.width) < ld32(dst + _VRAMHDL.width) ? ld32(r + MIX_RECT.width) : ld32(dst + _VRAMHDL.width)) - ld32(p + POINT_T.x));
        } else {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - ld32(p + POINT_T.x));
        }
        if (ld32(r + MIX_RECT.width) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        st32(r + MIX_RECT.height, height + ld32(p + POINT_T.y) < ld32(dst + _VRAMHDL.height) ? height + ld32(p + POINT_T.y) : ld32(dst + _VRAMHDL.height));
        if (ld32(p + POINT_T.y) > 0) {
            st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + ld32(p + POINT_T.y) * ld32(dst + _VRAMHDL.width));
            st32(r + MIX_RECT.height, (ld32(r + MIX_RECT.height) < ld32(dst + _VRAMHDL.height) ? ld32(r + MIX_RECT.height) : ld32(dst + _VRAMHDL.height)) - ld32(p + POINT_T.y));
        } else {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - ld32(p + POINT_T.y) * ld32(src + _VRAMHDL.width));
        }
        if (ld32(r + MIX_RECT.height) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int mixrect(int r, int dst, int rct, int src, int pt) {
        final int fp = enter(16);
        int pos = 0;
        final int s = fp + 0;
        if (dst == 0 || src == 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        st32(r + MIX_RECT.srcpos, 0);
        if (rct == 0) {
            st32(s + RECT_T.left, 0);
            st32(s + RECT_T.top, 0);
            st32(s + RECT_T.right, ld32(dst + _VRAMHDL.width));
            st32(s + RECT_T.bottom, ld32(dst + _VRAMHDL.height));
            st32(r + MIX_RECT.dstpos, 0);
        } else {
            if (ld32(rct + RECT_T.bottom) <= 0 || ld32(rct + RECT_T.right) <= 0 || ld32(rct + RECT_T.left) >= ld32(dst + _VRAMHDL.width) || ld32(rct + RECT_T.top) >= ld32(dst + _VRAMHDL.height)) {
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            st32(s + RECT_T.left, ld32(rct + RECT_T.left) > 0 ? ld32(rct + RECT_T.left) : 0);
            st32(s + RECT_T.top, ld32(rct + RECT_T.top) > 0 ? ld32(rct + RECT_T.top) : 0);
            st32(s + RECT_T.right, ld32(rct + RECT_T.right) < ld32(dst + _VRAMHDL.width) ? ld32(rct + RECT_T.right) : ld32(dst + _VRAMHDL.width));
            st32(s + RECT_T.bottom, ld32(rct + RECT_T.bottom) < ld32(dst + _VRAMHDL.height) ? ld32(rct + RECT_T.bottom) : ld32(dst + _VRAMHDL.height));
            if (ld32(s + RECT_T.top) >= ld32(s + RECT_T.bottom) || ld32(s + RECT_T.left) >= ld32(s + RECT_T.right)) {
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            st32(r + MIX_RECT.dstpos, ld32(s + RECT_T.top) * ld32(dst + _VRAMHDL.width));
            st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + ld32(s + RECT_T.left));
        }
        pos = ld32(src + _VRAMHDL.posy) - ld32(s + RECT_T.top);
        if (pt != 0) {
            pos += ld32(pt + POINT_T.y);
        }
        if (pos < 0) {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - pos * ld32(src + _VRAMHDL.width));
            st32(r + MIX_RECT.height, ld32(src + _VRAMHDL.height) + pos < ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) ? ld32(src + _VRAMHDL.height) + pos : ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top));
        } else {
            st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + pos * ld32(dst + _VRAMHDL.width));
            st32(r + MIX_RECT.height, ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) - pos < ld32(src + _VRAMHDL.height) ? ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) - pos : ld32(src + _VRAMHDL.height));
        }
        if (ld32(r + MIX_RECT.height) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        pos = ld32(src + _VRAMHDL.posx) - ld32(s + RECT_T.left);
        if (pt != 0) {
            pos += ld32(pt + POINT_T.x);
        }
        if (pos < 0) {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - pos);
            st32(r + MIX_RECT.width, ld32(src + _VRAMHDL.width) + pos < ld32(s + RECT_T.right) - ld32(s + RECT_T.left) ? ld32(src + _VRAMHDL.width) + pos : ld32(s + RECT_T.right) - ld32(s + RECT_T.left));
        } else {
            st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + pos);
            st32(r + MIX_RECT.width, ld32(s + RECT_T.right) - ld32(s + RECT_T.left) - pos < ld32(src + _VRAMHDL.width) ? ld32(s + RECT_T.right) - ld32(s + RECT_T.left) - pos : ld32(src + _VRAMHDL.width));
        }
        if (ld32(r + MIX_RECT.width) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int cpyrectex(int r, int dst, int pt, int org, int src, int rct) {
        final int fp = enter(16);
        final int p = fp + 0;
        int width = 0;
        int height = 0;
        int dstwidth = 0;
        int dstheight = 0;
        if (dst == 0 || org == 0 || src == 0 || ld32(dst + _VRAMHDL.bpp) != ld32(org + _VRAMHDL.bpp) || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (pt != 0) {
            copy(p, pt, POINT_T.SIZEOF);
        } else {
            st32(p + POINT_T.x, 0);
            st32(p + POINT_T.y, 0);
        }
        st32(r + MIXRECTEX.srcpos, 0);
        if (rct != 0) {
            width = ld32(rct + RECT_T.right) < ld32(src + _VRAMHDL.width) ? ld32(rct + RECT_T.right) : ld32(src + _VRAMHDL.width);
            if (ld32(rct + RECT_T.left) >= 0) {
                st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) + ld32(rct + RECT_T.left));
                width -= ld32(rct + RECT_T.left);
            } else {
                st32(p + POINT_T.x, ld32(p + POINT_T.x) - ld32(rct + RECT_T.left));
            }
            height = ld32(rct + RECT_T.bottom) < ld32(src + _VRAMHDL.height) ? ld32(rct + RECT_T.bottom) : ld32(src + _VRAMHDL.height);
            if (ld32(rct + RECT_T.top) >= 0) {
                st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) + ld32(rct + RECT_T.top) * ld32(src + _VRAMHDL.width));
                height -= ld32(rct + RECT_T.top);
            } else {
                st32(p + POINT_T.y, ld32(p + POINT_T.y) - ld32(rct + RECT_T.top));
            }
        } else {
            width = ld32(src + _VRAMHDL.width);
            height = ld32(src + _VRAMHDL.height);
        }
        st32(r + MIXRECTEX.orgpos, 0);
        st32(r + MIXRECTEX.dstpos, 0);
        dstwidth = ld32(dst + _VRAMHDL.width) < ld32(org + _VRAMHDL.width) ? ld32(dst + _VRAMHDL.width) : ld32(org + _VRAMHDL.width);
        st32(r + MIXRECTEX.width, width + ld32(p + POINT_T.x) < dstwidth ? width + ld32(p + POINT_T.x) : dstwidth);
        if (ld32(p + POINT_T.x) > 0) {
            st32(r + MIXRECTEX.orgpos, ld32(r + MIXRECTEX.orgpos) + ld32(p + POINT_T.x));
            st32(r + MIXRECTEX.dstpos, ld32(r + MIXRECTEX.dstpos) + ld32(p + POINT_T.x));
            st32(r + MIXRECTEX.width, (ld32(r + MIXRECTEX.width) < dstwidth ? ld32(r + MIXRECTEX.width) : dstwidth) - ld32(p + POINT_T.x));
        } else {
            st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) - ld32(p + POINT_T.x));
        }
        if (ld32(r + MIXRECTEX.width) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        dstheight = ld32(dst + _VRAMHDL.height) < ld32(org + _VRAMHDL.height) ? ld32(dst + _VRAMHDL.height) : ld32(org + _VRAMHDL.height);
        st32(r + MIXRECTEX.height, height + ld32(p + POINT_T.y) < dstheight ? height + ld32(p + POINT_T.y) : dstheight);
        if (ld32(p + POINT_T.y) > 0) {
            st32(r + MIXRECTEX.orgpos, ld32(r + MIXRECTEX.orgpos) + ld32(p + POINT_T.y) * ld32(org + _VRAMHDL.width));
            st32(r + MIXRECTEX.dstpos, ld32(r + MIXRECTEX.dstpos) + ld32(p + POINT_T.y) * ld32(dst + _VRAMHDL.width));
            st32(r + MIXRECTEX.height, (ld32(r + MIXRECTEX.height) < dstheight ? ld32(r + MIXRECTEX.height) : dstheight) - ld32(p + POINT_T.y));
        } else {
            st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) - ld32(p + POINT_T.y) * ld32(src + _VRAMHDL.width));
        }
        if (ld32(r + MIXRECTEX.height) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int mixrectex(int r, int dst, int org, int rct, int src, int pt) {
        final int fp = enter(16);
        int pos = 0;
        final int s = fp + 0;
        int dstwidth = 0;
        int dstheight = 0;
        if (dst == 0 || org == 0 || src == 0 || ld32(dst + _VRAMHDL.bpp) != ld32(org + _VRAMHDL.bpp) || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        dstwidth = ld32(dst + _VRAMHDL.width) < ld32(org + _VRAMHDL.width) ? ld32(dst + _VRAMHDL.width) : ld32(org + _VRAMHDL.width);
        dstheight = ld32(dst + _VRAMHDL.height) < ld32(org + _VRAMHDL.height) ? ld32(dst + _VRAMHDL.height) : ld32(org + _VRAMHDL.height);
        st32(r + MIXRECTEX.srcpos, 0);
        if (rct == 0) {
            st32(s + RECT_T.left, 0);
            st32(s + RECT_T.top, 0);
            st32(s + RECT_T.right, dstwidth);
            st32(s + RECT_T.bottom, dstheight);
            st32(r + MIXRECTEX.orgpos, 0);
            st32(r + MIXRECTEX.dstpos, 0);
        } else {
            if (ld32(rct + RECT_T.bottom) <= 0 || ld32(rct + RECT_T.right) <= 0 || ld32(rct + RECT_T.left) >= dstwidth || ld32(rct + RECT_T.top) >= dstheight) {
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            st32(s + RECT_T.left, ld32(rct + RECT_T.left) > 0 ? ld32(rct + RECT_T.left) : 0);
            st32(s + RECT_T.top, ld32(rct + RECT_T.top) > 0 ? ld32(rct + RECT_T.top) : 0);
            st32(s + RECT_T.right, ld32(rct + RECT_T.right) < dstwidth ? ld32(rct + RECT_T.right) : dstwidth);
            st32(s + RECT_T.bottom, ld32(rct + RECT_T.bottom) < dstheight ? ld32(rct + RECT_T.bottom) : dstheight);
            if (ld32(s + RECT_T.top) >= ld32(s + RECT_T.bottom) || ld32(s + RECT_T.left) >= ld32(s + RECT_T.right)) {
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            st32(r + MIXRECTEX.orgpos, ld32(s + RECT_T.top) * ld32(org + _VRAMHDL.width));
            st32(r + MIXRECTEX.orgpos, ld32(r + MIXRECTEX.orgpos) + ld32(s + RECT_T.left));
            st32(r + MIXRECTEX.dstpos, ld32(s + RECT_T.top) * ld32(dst + _VRAMHDL.width));
            st32(r + MIXRECTEX.dstpos, ld32(r + MIXRECTEX.dstpos) + ld32(s + RECT_T.left));
        }
        pos = ld32(src + _VRAMHDL.posy) - ld32(s + RECT_T.top);
        if (pt != 0) {
            pos += ld32(pt + POINT_T.y);
        }
        if (pos < 0) {
            st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) - pos * ld32(src + _VRAMHDL.width));
            st32(r + MIXRECTEX.height, ld32(src + _VRAMHDL.height) + pos < ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) ? ld32(src + _VRAMHDL.height) + pos : ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top));
        } else {
            st32(r + MIXRECTEX.orgpos, ld32(r + MIXRECTEX.orgpos) + pos * ld32(org + _VRAMHDL.width));
            st32(r + MIXRECTEX.dstpos, ld32(r + MIXRECTEX.dstpos) + pos * ld32(dst + _VRAMHDL.width));
            st32(r + MIXRECTEX.height, ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) - pos < ld32(src + _VRAMHDL.height) ? ld32(s + RECT_T.bottom) - ld32(s + RECT_T.top) - pos : ld32(src + _VRAMHDL.height));
        }
        if (ld32(r + MIXRECTEX.height) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        pos = ld32(src + _VRAMHDL.posx) - ld32(s + RECT_T.left);
        if (pt != 0) {
            pos += ld32(pt + POINT_T.x);
        }
        if (pos < 0) {
            st32(r + MIXRECTEX.srcpos, ld32(r + MIXRECTEX.srcpos) - pos);
            st32(r + MIXRECTEX.width, ld32(src + _VRAMHDL.width) + pos < ld32(s + RECT_T.right) - ld32(s + RECT_T.left) ? ld32(src + _VRAMHDL.width) + pos : ld32(s + RECT_T.right) - ld32(s + RECT_T.left));
        } else {
            st32(r + MIXRECTEX.orgpos, ld32(r + MIXRECTEX.orgpos) + pos);
            st32(r + MIXRECTEX.dstpos, ld32(r + MIXRECTEX.dstpos) + pos);
            st32(r + MIXRECTEX.width, ld32(s + RECT_T.right) - ld32(s + RECT_T.left) - pos < ld32(src + _VRAMHDL.width) ? ld32(s + RECT_T.right) - ld32(s + RECT_T.left) - pos : ld32(src + _VRAMHDL.width));
        }
        if (ld32(r + MIXRECTEX.width) <= 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static void vramsub_cpy(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        do {
            Libc.memcpy(q, p, ld32(mr + MIX_RECT.width) * ld32(src + _VRAMHDL.xalign));
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_move(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        int align = 0;
        int r = 0;
        align = ld32(mr + MIX_RECT.width) * ld32(src + _VRAMHDL.xalign);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        if (ld32(src + _VRAMHDL.ptr) != ld32(dst + _VRAMHDL.ptr) || p >= q) {
            do {
                Libc.memcpy(q, p, align);
                p += ld32(src + _VRAMHDL.yalign);
                q += ld32(dst + _VRAMHDL.yalign);
            } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        } else {
            p += ld32(mr + MIX_RECT.height) * ld32(src + _VRAMHDL.yalign);
            q += ld32(mr + MIX_RECT.height) * ld32(dst + _VRAMHDL.yalign);
            do {
                p -= (ld32(src + _VRAMHDL.yalign) - align);
                q -= (ld32(dst + _VRAMHDL.yalign) - align);
                r = align;
                do {
                    p--;
                    q--;
                    st8(q, ldu8(p));
                } while (--r != 0);
            } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        }
    }

    public static void vramsub_cpyall(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        int height = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        height = ld32(mr + MIX_RECT.height);
        do {
            Libc.memcpy(q, p, ld32(mr + MIX_RECT.width) * ld32(src + _VRAMHDL.xalign));
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
        } while (--height != 0);
        if (ld32(src + _VRAMHDL.alpha) != 0 && ld32(dst + _VRAMHDL.alpha) != 0) {
            p = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
            q = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
            do {
                Libc.memcpy(q, p, ld32(mr + MIX_RECT.width));
                p += ld32(src + _VRAMHDL.width);
                q += ld32(dst + _VRAMHDL.width);
            } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        }
    }

    public static void vramsub_cpy2(int dst, int src, int alpha, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        r = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        do {
            Libc.memcpy(q, p, ld32(mr + MIX_RECT.width) * ld32(src + _VRAMHDL.xalign));
            Libc.memset(r, alpha, ld32(mr + MIX_RECT.width));
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
            r += ld32(dst + _VRAMHDL.width);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16(int dst, int src, int pat8, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = ldu8(pat8 + (posy & 7));
            posy++;
            pat <<= posx & 7;
            pat |= pat >>> 8;
            do {
                pat <<= 1;
                if ((pat & 0x100) != 0) {
                    st16(q, ldu16(p));
                    pat++;
                }
                p += 2;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16w16(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    st16(q, ldu16(p));
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 2;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16h16(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                Libc.memcpy(q, p, step);
            }
            posy++;
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex16(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int dat = 0;
                dat = ldu16(p);
                p += 2;
                if (dat != 0) {
                    st16(q, dat);
                }
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex16a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    int s1 = 0;
                    int s2 = 0;
                    int d = 0;
                    s1 = ldu16(p);
                    s2 = ldu16(q);
                    alpha += VRAMALPHABASE;
                    d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.B16MASK;
                    d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.G16MASK;
                    d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.R16MASK;
                    st16(q, d & 0xffff);
                }
                p += 2;
                q += 2;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex16a2(int dst, int src, int alpha64, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    int s1 = 0;
                    int s2 = 0;
                    int d = 0;
                    alpha = (alpha + VRAMALPHABASE) * alpha64;
                    s1 = ldu16(p);
                    s2 = ldu16(q);
                    d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & Vramhdl_h.B16MASK;
                    d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & Vramhdl_h.G16MASK;
                    d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & Vramhdl_h.R16MASK;
                    st16(q, d & 0xffff);
                }
                p += 2;
                q += 2;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexa16a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int b = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        b = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    int s1 = 0;
                    int s2 = 0;
                    int d = 0;
                    s1 = ldu16(p);
                    s2 = ldu16(q);
                    alpha += VRAMALPHABASE;
                    d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.B16MASK;
                    d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.G16MASK;
                    d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.R16MASK;
                    st16(q, d & 0xffff);
                    st8(b, Vrammix_h.VRAMALPHA);
                }
                p += 2;
                q += 2;
                b += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            b += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpya16(int dst, int src, int alpha256, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int s1 = 0;
                int s2 = 0;
                int d = 0;
                s1 = ldu16(p);
                s2 = ldu16(q);
                d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha256 >>> 8) & Vramhdl_h.B16MASK;
                d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha256 >>> 8) & Vramhdl_h.G16MASK;
                d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha256 >>> 8) & Vramhdl_h.R16MASK;
                st16(q, d & 0xffff);
                p += 2;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16w16(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        int s1 = 0;
                        int s2 = 0;
                        int d = 0;
                        s1 = ldu16(p);
                        s2 = ldu16(q);
                        alpha += VRAMALPHABASE;
                        d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.B16MASK;
                        d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.G16MASK;
                        d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.R16MASK;
                        st16(q, d & 0xffff);
                    }
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 2;
                q += 2;
                a += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16h16(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                x = ld32(mr + MIX_RECT.width);
                do {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        int s1 = 0;
                        int s2 = 0;
                        int d = 0;
                        s1 = ldu16(p);
                        s2 = ldu16(q);
                        alpha += VRAMALPHABASE;
                        d = (s2 & Vramhdl_h.B16MASK) + (((s1 & Vramhdl_h.B16MASK) - (s2 & Vramhdl_h.B16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.B16MASK;
                        d |= (s2 & Vramhdl_h.G16MASK) + (((s1 & Vramhdl_h.G16MASK) - (s2 & Vramhdl_h.G16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.G16MASK;
                        d |= (s2 & Vramhdl_h.R16MASK) + (((s1 & Vramhdl_h.R16MASK) - (s2 & Vramhdl_h.R16MASK)) * alpha >>> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.R16MASK;
                        st16(q, d & 0xffff);
                    }
                    p += 2;
                    q += 2;
                    a += 1;
                } while (--x != 0);
                p += (ld32(src + _VRAMHDL.yalign) - step);
                q += (ld32(dst + _VRAMHDL.yalign) - step);
                a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            } else {
                p += ld32(src + _VRAMHDL.yalign);
                q += ld32(dst + _VRAMHDL.yalign);
                a += ld32(src + _VRAMHDL.width);
            }
            posy++;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_mix16(int dst, int org, int src, int alpha64, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 2;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 2;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 2;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        do {
            x = ld32(mr + MIXRECTEX.width);
            do {
                int s1 = 0;
                int s2 = 0;
                int d = 0;
                s1 = ldu16(p);
                s2 = ldu16(q);
                d = (s1 & Vramhdl_h.B16MASK) + (((s2 & Vramhdl_h.B16MASK) - (s1 & Vramhdl_h.B16MASK)) * alpha64 >>> 6) & Vramhdl_h.B16MASK;
                d |= (s1 & Vramhdl_h.G16MASK) + (((s2 & Vramhdl_h.G16MASK) - (s1 & Vramhdl_h.G16MASK)) * alpha64 >>> 6) & Vramhdl_h.G16MASK;
                d |= (s1 & Vramhdl_h.R16MASK) + (((s2 & Vramhdl_h.R16MASK) - (s1 & Vramhdl_h.R16MASK)) * alpha64 >>> 6) & Vramhdl_h.R16MASK;
                st16(r, d & 0xffff);
                p += 2;
                q += 2;
                r += 2;
            } while (--x != 0);
            p += ostep;
            q += sstep;
            r += dstep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_mixcol16(int dst, int src, int color, int alpha64, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int tmp = 0;
        final int c16 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        tmp = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, tmp & Vramhdl_h.B16MASK);
        st32(c16 + 4, tmp & Vramhdl_h.G16MASK);
        st32(c16 + 8, tmp & Vramhdl_h.R16MASK);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int s = 0;
                int d = 0;
                s = ldu16(p);
                d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * alpha64 >>> 6) & Vramhdl_h.B16MASK;
                d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * alpha64 >>> 6) & Vramhdl_h.G16MASK;
                d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * alpha64 >>> 6) & Vramhdl_h.R16MASK;
                st16(q, d & 0xffff);
                p += 2;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_mixalpha16(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int tmp = 0;
        final int c16 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        tmp = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, tmp & Vramhdl_h.B16MASK);
        st32(c16 + 4, tmp & Vramhdl_h.G16MASK);
        st32(c16 + 8, tmp & Vramhdl_h.R16MASK);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int s = 0;
                int d = 0;
                int e = 0;
                int a = 0;
                s = ldu16(q);
                e = ldu16(p);
                e ^= 0xffff;
                a = e & 0x1f;
                if (a != 0) {
                    a++;
                }
                d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * a >> 5) & Vramhdl_h.B16MASK;
                a = e >>> 5 & 0x3f;
                if (a != 0) {
                    a++;
                }
                d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * a >> 6) & Vramhdl_h.G16MASK;
                a = e >>> 11 & 0x1f;
                if (a != 0) {
                    a++;
                }
                d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * a >> 5) & Vramhdl_h.R16MASK;
                st16(q, d & 0xffff);
                p += 2;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_gray16(int dst, int org, int src, int bmp, int delta, int mr) {
        int p = 0;
        int q = 0;
        int a = 0;
        int r = 0;
        int rm = 0;
        int x = 0;
        int y = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        if (bmp == 0 || ld32(bmp + _VRAMHDL.bpp) != 8) {
            return;
        }
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 2;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 2;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 2;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 2;
        xstep = (ld32(bmp + _VRAMHDL.width) << 10) / ld32(mr + MIXRECTEX.width);
        ystep = (ld32(bmp + _VRAMHDL.height) << 10) / ld32(mr + MIXRECTEX.height);
        y = 0;
        do {
            a = ld32(bmp + _VRAMHDL.ptr) + (y >> 10) * ld32(bmp + _VRAMHDL.yalign);
            rm = ld32(mr + MIXRECTEX.width);
            x = 0;
            do {
                int alpha = 0;
                alpha = ldu8(a + (x >> 10)) + delta + 1;
                if (alpha >= 256) {
                    st16(r, ldu16(q));
                } else if (alpha > 0) {
                    int s1 = 0;
                    int s2 = 0;
                    int d = 0;
                    s1 = ldu16(p);
                    s2 = ldu16(q);
                    d = (s1 & Vramhdl_h.B16MASK) + (((s2 & Vramhdl_h.B16MASK) - (s1 & Vramhdl_h.B16MASK)) * alpha >> 8) & Vramhdl_h.B16MASK;
                    d |= (s1 & Vramhdl_h.G16MASK) + (((s2 & Vramhdl_h.G16MASK) - (s1 & Vramhdl_h.G16MASK)) * alpha >> 8) & Vramhdl_h.G16MASK;
                    d |= (s1 & Vramhdl_h.R16MASK) + (((s2 & Vramhdl_h.R16MASK) - (s1 & Vramhdl_h.R16MASK)) * alpha >> 8) & Vramhdl_h.R16MASK;
                    st16(r, d & 0xffff);
                } else {
                    st16(r, ldu16(p));
                }
                p += 2;
                q += 2;
                r += 2;
                x += xstep;
            } while (--rm != 0);
            p += ostep;
            q += sstep;
            r += dstep;
            y += ystep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_zoom16(int dst, int src, int dot, int mr) {
        int pbase = 0;
        int p = 0;
        int qbase = 0;
        int q = 0;
        int x = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep2 = 0;
        int col = 0;
        pbase = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        qbase = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 2;
        do {
            p = pbase;
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep2 = xstep * 2;
                q = qbase;
                yy = ystep;
                col = ldu16(p);
                do {
                    xx = xstep;
                    do {
                        st16(q, col);
                        q += 2;
                    } while (--xx != 0);
                    q += ld32(dst + _VRAMHDL.yalign);
                    q -= xstep2;
                } while (--yy != 0);
                p += 2;
                qbase += xstep2;
                x -= xstep;
            } while (x != 0);
            pbase += ld32(src + _VRAMHDL.yalign);
            qbase += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_mosaic16(int dst, int src, int dot, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep2 = 0;
        int col = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        sstep = ld32(src + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 2;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 2;
        do {
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep2 = xstep * 2;
                r = q;
                yy = ystep;
                col = ldu16(p);
                do {
                    xx = xstep;
                    do {
                        st16(r, col);
                        r += 2;
                    } while (--xx != 0);
                    r += ld32(dst + _VRAMHDL.yalign);
                    r -= xstep2;
                } while (--yy != 0);
                p += xstep2;
                q += xstep2;
                x -= xstep;
            } while (x != 0);
            p += sstep;
            q += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_colex16(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int tmp = 0;
        final int c16 = fp + 0;
        int a = 0;
        tmp = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, tmp & Vramhdl_h.B16MASK);
        st32(c16 + 4, tmp & Vramhdl_h.G16MASK);
        st32(c16 + 8, tmp & Vramhdl_h.R16MASK);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        step = ld32(mr + MIX_RECT.width) * 2;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                a = ldu8(p);
                if (a != 0) {
                    int s = 0;
                    int d = 0;
                    a = Vrammix_h.VRAMALPHA - a;
                    s = ldu16(q);
                    d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * a >> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.B16MASK;
                    d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * a >> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.G16MASK;
                    d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * a >> Vrammix_h.VRAMALPHABIT) & Vramhdl_h.R16MASK;
                    st16(q, d & 0xffff);
                }
                p += 1;
                q += 2;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_cpyp24(int dst, int src, int pat8, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = ldu8(pat8 + (posy & 7));
            posy++;
            pat <<= posx & 7;
            pat |= pat >>> 8;
            do {
                pat <<= 1;
                if ((pat & 0x100) != 0) {
                    st8(q, ldu8(p));
                    st8(q + 1, ldu8(p + 1));
                    st8(q + 2, ldu8(p + 2));
                    pat++;
                }
                p += 3;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16w24(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    st8(q, ldu8(p));
                    st8(q + 1, ldu8(p + 1));
                    st8(q + 2, ldu8(p + 2));
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 3;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16h24(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                Libc.memcpy(q, p, step);
            }
            posy++;
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex24(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int r = 0;
                int g = 0;
                int b = 0;
                b = ldu8(p);
                g = ldu8(p + 1);
                r = ldu8(p + 2);
                p += 3;
                if (b != 0 || g != 0 || r != 0) {
                    st8(q, b);
                    st8(q + 1, g);
                    st8(q + 2, r);
                }
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex24a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                }
                p += 3;
                q += 3;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex24a2(int dst, int src, int alpha64, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha = (alpha + VRAMALPHABASE) * alpha64;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                }
                p += 3;
                q += 3;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexa24a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int b = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        b = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(b, Vrammix_h.VRAMALPHA);
                }
                p += 3;
                q += 3;
                b += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            b += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpya24(int dst, int src, int alpha256, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha256 >>> 8) & 0xff);
                st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha256 >>> 8) & 0xff);
                st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha256 >>> 8) & 0xff);
                p += 3;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16w24(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        alpha += VRAMALPHABASE;
                        st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    }
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 3;
                q += 3;
                a += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16h24(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                x = ld32(mr + MIX_RECT.width);
                do {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        alpha += VRAMALPHABASE;
                        st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    }
                    p += 3;
                    q += 3;
                    a += 1;
                } while (--x != 0);
                p += (ld32(src + _VRAMHDL.yalign) - step);
                q += (ld32(dst + _VRAMHDL.yalign) - step);
                a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            } else {
                p += ld32(src + _VRAMHDL.yalign);
                q += ld32(dst + _VRAMHDL.yalign);
                a += ld32(src + _VRAMHDL.width);
            }
            posy++;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_mix24(int dst, int org, int src, int alpha64, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 3;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 3;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 3;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        do {
            x = ld32(mr + MIXRECTEX.width);
            do {
                st8(r, ldu8(p) + ((ldu8(q) - ldu8(p)) * alpha64 >>> 6) & 0xff);
                st8(r + 1, ldu8(p + 1) + ((ldu8(q + 1) - ldu8(p + 1)) * alpha64 >>> 6) & 0xff);
                st8(r + 2, ldu8(p + 2) + ((ldu8(q + 2) - ldu8(p + 2)) * alpha64 >>> 6) & 0xff);
                p += 3;
                q += 3;
                r += 3;
            } while (--x != 0);
            p += ostep;
            q += sstep;
            r += dstep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_mixcol24(int dst, int src, int color, int alpha64, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        step = ld32(mr + MIX_RECT.width) * 3;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                st8(q, ld32(c24) + ((ldu8(p) - ld32(c24)) * alpha64 >>> 6) & 0xff);
                st8(q + 1, ld32(c24 + 4) + ((ldu8(p + 1) - ld32(c24 + 4)) * alpha64 >>> 6) & 0xff);
                st8(q + 2, ld32(c24 + 8) + ((ldu8(p + 2) - ld32(c24 + 8)) * alpha64 >>> 6) & 0xff);
                p += 3;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_mixalpha24(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 3;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int a = 0;
                a = ldu8(p);
                if (a != 0) {
                    a++;
                }
                st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * a >> 8) & 0xff);
                a = ldu8(p + 1);
                if (a != 0) {
                    a++;
                }
                st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * a >> 8) & 0xff);
                a = ldu8(p + 2);
                if (a != 0) {
                    a++;
                }
                st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * a >> 8) & 0xff);
                p += 3;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_gray24(int dst, int org, int src, int bmp, int delta, int mr) {
        int p = 0;
        int q = 0;
        int a = 0;
        int r = 0;
        int rm = 0;
        int x = 0;
        int y = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        if (bmp == 0 || ld32(bmp + _VRAMHDL.bpp) != 8) {
            return;
        }
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 3;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 3;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 3;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 3;
        xstep = (ld32(bmp + _VRAMHDL.width) << 10) / ld32(mr + MIXRECTEX.width);
        ystep = (ld32(bmp + _VRAMHDL.height) << 10) / ld32(mr + MIXRECTEX.height);
        y = 0;
        do {
            a = ld32(bmp + _VRAMHDL.ptr) + (y >> 10) * ld32(bmp + _VRAMHDL.yalign);
            rm = ld32(mr + MIXRECTEX.width);
            x = 0;
            do {
                int alpha = 0;
                alpha = ldu8(a + (x >> 10)) + delta + 1;
                if (alpha >= 256) {
                    st8(r, ldu8(q));
                    st8(r + 1, ldu8(q + 1));
                    st8(r + 2, ldu8(q + 2));
                } else if (alpha > 0) {
                    st8(r, ldu8(p) + ((ldu8(q) - ldu8(p)) * alpha >> 8) & 0xff);
                    st8(r + 1, ldu8(p + 1) + ((ldu8(q + 1) - ldu8(p + 1)) * alpha >> 8) & 0xff);
                    st8(r + 2, ldu8(p + 2) + ((ldu8(q + 2) - ldu8(p + 2)) * alpha >> 8) & 0xff);
                } else {
                    st8(r, ldu8(p));
                    st8(r + 1, ldu8(p + 1));
                    st8(r + 2, ldu8(p + 2));
                }
                p += 3;
                q += 3;
                r += 3;
                x += xstep;
            } while (--rm != 0);
            p += ostep;
            q += sstep;
            r += dstep;
            y += ystep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_zoom24(int dst, int src, int dot, int mr) {
        int pbase = 0;
        int p = 0;
        int qbase = 0;
        int q = 0;
        int x = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep3 = 0;
        pbase = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        qbase = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 3;
        do {
            p = pbase;
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep3 = xstep * 3;
                q = qbase;
                yy = ystep;
                do {
                    xx = xstep;
                    do {
                        st8(q, ldu8(p));
                        st8(q + 1, ldu8(p + 1));
                        st8(q + 2, ldu8(p + 2));
                        q += 3;
                    } while (--xx != 0);
                    q += ld32(dst + _VRAMHDL.yalign);
                    q -= xstep3;
                } while (--yy != 0);
                p += 3;
                qbase += xstep3;
                x -= xstep;
            } while (x != 0);
            pbase += ld32(src + _VRAMHDL.yalign);
            qbase += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_mosaic24(int dst, int src, int dot, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep3 = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        sstep = ld32(src + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 3;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 3;
        do {
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep3 = xstep * 3;
                r = q;
                yy = ystep;
                do {
                    xx = xstep;
                    do {
                        st8(r, ldu8(p));
                        st8(r + 1, ldu8(p + 1));
                        st8(r + 2, ldu8(p + 2));
                        r += 3;
                    } while (--xx != 0);
                    r += ld32(dst + _VRAMHDL.yalign);
                    r -= xstep3;
                } while (--yy != 0);
                p += xstep3;
                q += xstep3;
                x -= xstep;
            } while (x != 0);
            p += sstep;
            q += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_colex24(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        int a = 0;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(dst + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 3;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                a = ldu8(p);
                if (a != 0) {
                    a += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                }
                p += 1;
                q += 3;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_cpyp32(int dst, int src, int pat8, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = ldu8(pat8 + (posy & 7));
            posy++;
            pat <<= posx & 7;
            pat |= pat >>> 8;
            do {
                pat <<= 1;
                if ((pat & 0x100) != 0) {
                    st8(q, ldu8(p));
                    st8(q + 1, ldu8(p + 1));
                    st8(q + 2, ldu8(p + 2));
                    pat++;
                }
                p += 4;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16w32(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    st8(q, ldu8(p));
                    st8(q + 1, ldu8(p + 1));
                    st8(q + 2, ldu8(p + 2));
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 4;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyp16h32(int dst, int src, int pat16, int mr) {
        int p = 0;
        int q = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                Libc.memcpy(q, p, step);
            }
            posy++;
            p += ld32(src + _VRAMHDL.yalign);
            q += ld32(dst + _VRAMHDL.yalign);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex32(int dst, int src, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int r = 0;
                int g = 0;
                int b = 0;
                b = ldu8(p);
                g = ldu8(p + 1);
                r = ldu8(p + 2);
                p += 4;
                if (b != 0 || g != 0 || r != 0) {
                    st8(q, b);
                    st8(q + 1, g);
                    st8(q + 2, r);
                }
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex32a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                }
                p += 4;
                q += 4;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyex32a2(int dst, int src, int alpha64, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha = (alpha + VRAMALPHABASE) * alpha64;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT + 6) & 0xff);
                }
                p += 4;
                q += 4;
            } while (--x != 0);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexa32a(int dst, int src, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int b = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        b = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int alpha = 0;
                alpha = ldu8(a++);
                if (alpha != 0) {
                    alpha += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(b, Vrammix_h.VRAMALPHA);
                }
                p += 4;
                q += 4;
                b += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            b += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpya32(int dst, int src, int alpha256, int mr) {
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha256 >>> 8) & 0xff);
                st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha256 >>> 8) & 0xff);
                st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha256 >>> 8) & 0xff);
                p += 4;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16w32(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posx = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posx = ld32(mr + MIX_RECT.dstpos) % ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            int pat = 0;
            x = ld32(mr + MIX_RECT.width);
            pat = pat16;
            pat |= pat << 16;
            pat >>>= posx & 15;
            do {
                if ((pat & 1) != 0) {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        alpha += VRAMALPHABASE;
                        st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    }
                    pat |= 0x10000;
                }
                pat >>>= 1;
                p += 4;
                q += 4;
                a += 1;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
            a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_cpyexp16h32(int dst, int src, int pat16, int mr) {
        int p = 0;
        int a = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        int posy = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        a = ld32(src + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.srcpos);
        posy = ld32(mr + MIX_RECT.dstpos) / ld32(dst + _VRAMHDL.width);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            if ((pat16 & 1 << (posy & 15)) != 0) {
                x = ld32(mr + MIX_RECT.width);
                do {
                    int alpha = 0;
                    alpha = ldu8(a);
                    if (alpha != 0) {
                        alpha += VRAMALPHABASE;
                        st8(q, ldu8(q) + ((ldu8(p) - ldu8(q)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ldu8(p + 1) - ldu8(q + 1)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ldu8(p + 2) - ldu8(q + 2)) * alpha >>> Vrammix_h.VRAMALPHABIT) & 0xff);
                    }
                    p += 4;
                    q += 4;
                    a += 1;
                } while (--x != 0);
                p += (ld32(src + _VRAMHDL.yalign) - step);
                q += (ld32(dst + _VRAMHDL.yalign) - step);
                a += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            } else {
                p += ld32(src + _VRAMHDL.yalign);
                q += ld32(dst + _VRAMHDL.yalign);
                a += ld32(src + _VRAMHDL.width);
            }
            posy++;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_mix32(int dst, int org, int src, int alpha64, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 4;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 4;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 4;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        do {
            x = ld32(mr + MIXRECTEX.width);
            do {
                st8(r, ldu8(p) + ((ldu8(q) - ldu8(p)) * alpha64 >>> 6) & 0xff);
                st8(r + 1, ldu8(p + 1) + ((ldu8(q + 1) - ldu8(p + 1)) * alpha64 >>> 6) & 0xff);
                st8(r + 2, ldu8(p + 2) + ((ldu8(q + 2) - ldu8(p + 2)) * alpha64 >>> 6) & 0xff);
                p += 4;
                q += 4;
                r += 4;
            } while (--x != 0);
            p += ostep;
            q += sstep;
            r += dstep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_mixcol32(int dst, int src, int color, int alpha64, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        step = ld32(mr + MIX_RECT.width) * 4;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                st8(q, ld32(c24) + ((ldu8(p) - ld32(c24)) * alpha64 >>> 6) & 0xff);
                st8(q + 1, ld32(c24 + 4) + ((ldu8(p + 1) - ld32(c24 + 4)) * alpha64 >>> 6) & 0xff);
                st8(q + 2, ld32(c24 + 8) + ((ldu8(p + 2) - ld32(c24 + 8)) * alpha64 >>> 6) & 0xff);
                p += 4;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_mixalpha32(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * ld32(src + _VRAMHDL.xalign);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(src + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 4;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                int a = 0;
                a = ldu8(p);
                if (a != 0) {
                    a++;
                }
                st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * a >> 8) & 0xff);
                a = ldu8(p + 1);
                if (a != 0) {
                    a++;
                }
                st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * a >> 8) & 0xff);
                a = ldu8(p + 2);
                if (a != 0) {
                    a++;
                }
                st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * a >> 8) & 0xff);
                p += 4;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.yalign) - step);
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_gray32(int dst, int org, int src, int bmp, int delta, int mr) {
        int p = 0;
        int q = 0;
        int a = 0;
        int r = 0;
        int rm = 0;
        int x = 0;
        int y = 0;
        int ostep = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        if (bmp == 0 || ld32(bmp + _VRAMHDL.bpp) != 8) {
            return;
        }
        p = ld32(org + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.orgpos) * 4;
        q = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.srcpos) * 4;
        r = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIXRECTEX.dstpos) * 4;
        ostep = ld32(org + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        sstep = ld32(src + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(mr + MIXRECTEX.width) * 4;
        xstep = (ld32(bmp + _VRAMHDL.width) << 10) / ld32(mr + MIXRECTEX.width);
        ystep = (ld32(bmp + _VRAMHDL.height) << 10) / ld32(mr + MIXRECTEX.height);
        y = 0;
        do {
            a = ld32(bmp + _VRAMHDL.ptr) + (y >> 10) * ld32(bmp + _VRAMHDL.yalign);
            rm = ld32(mr + MIXRECTEX.width);
            x = 0;
            do {
                int alpha = 0;
                alpha = ldu8(a + (x >> 10)) + delta + 1;
                if (alpha >= 256) {
                    st8(r, ldu8(q));
                    st8(r + 1, ldu8(q + 1));
                    st8(r + 2, ldu8(q + 2));
                } else if (alpha > 0) {
                    st8(r, ldu8(p) + ((ldu8(q) - ldu8(p)) * alpha >> 8) & 0xff);
                    st8(r + 1, ldu8(p + 1) + ((ldu8(q + 1) - ldu8(p + 1)) * alpha >> 8) & 0xff);
                    st8(r + 2, ldu8(p + 2) + ((ldu8(q + 2) - ldu8(p + 2)) * alpha >> 8) & 0xff);
                } else {
                    st8(r, ldu8(p));
                    st8(r + 1, ldu8(p + 1));
                    st8(r + 2, ldu8(p + 2));
                }
                p += 4;
                q += 4;
                r += 4;
                x += xstep;
            } while (--rm != 0);
            p += ostep;
            q += sstep;
            r += dstep;
            y += ystep;
        } while (st32(mr + MIXRECTEX.height, ld32(mr + MIXRECTEX.height) - 1) != 0);
    }

    public static void vramsub_zoom32(int dst, int src, int dot, int mr) {
        int pbase = 0;
        int p = 0;
        int qbase = 0;
        int q = 0;
        int x = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep3 = 0;
        pbase = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        qbase = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 4;
        do {
            p = pbase;
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep3 = xstep * 4;
                q = qbase;
                yy = ystep;
                do {
                    xx = xstep;
                    do {
                        st8(q, ldu8(p));
                        st8(q + 1, ldu8(p + 1));
                        st8(q + 2, ldu8(p + 2));
                        q += 4;
                    } while (--xx != 0);
                    q += ld32(dst + _VRAMHDL.yalign);
                    q -= xstep3;
                } while (--yy != 0);
                p += 4;
                qbase += xstep3;
                x -= xstep;
            } while (x != 0);
            pbase += ld32(src + _VRAMHDL.yalign);
            qbase += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_mosaic32(int dst, int src, int dot, int mr) {
        int p = 0;
        int q = 0;
        int r = 0;
        int x = 0;
        int sstep = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int xstep3 = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        sstep = ld32(src + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 4;
        dstep = ld32(dst + _VRAMHDL.yalign) * dot - ld32(mr + MIX_RECT.width) * 4;
        do {
            ystep = ld32(mr + MIX_RECT.height) < dot ? ld32(mr + MIX_RECT.height) : dot;
            x = ld32(mr + MIX_RECT.width);
            do {
                xstep = x < dot ? x : dot;
                xstep3 = xstep * 4;
                r = q;
                yy = ystep;
                do {
                    xx = xstep;
                    do {
                        st8(r, ldu8(p));
                        st8(r + 1, ldu8(p + 1));
                        st8(r + 2, ldu8(p + 2));
                        r += 4;
                    } while (--xx != 0);
                    r += ld32(dst + _VRAMHDL.yalign);
                    r -= xstep3;
                } while (--yy != 0);
                p += xstep3;
                q += xstep3;
                x -= xstep;
            } while (x != 0);
            p += sstep;
            q += dstep;
            st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - ystep);
        } while (ld32(mr + MIX_RECT.height) != 0);
    }

    public static void vramsub_colex32(int dst, int src, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int x = 0;
        int step = 0;
        final int c24 = fp + 0;
        int a = 0;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        p = ld32(src + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * ld32(dst + _VRAMHDL.xalign);
        step = ld32(mr + MIX_RECT.width) * 4;
        do {
            x = ld32(mr + MIX_RECT.width);
            do {
                a = ldu8(p);
                if (a != 0) {
                    a += VRAMALPHABASE;
                    st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                    st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * a >> Vrammix_h.VRAMALPHABIT) & 0xff);
                }
                p += 1;
                q += 4;
            } while (--x != 0);
            p += (ld32(src + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.yalign) - step);
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    /**
     * サーフェスをバッファとして使う場合…
     * dst(posx, posy) <-src:rct
     */
    public static void vramcpy_cpy(int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        vramsub_cpy(dst, src, mr);
        leave(fp + 16);
    }

    public static void vramcpy_move(int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        vramsub_move(dst, src, mr);
        leave(fp + 16);
    }

    public static void vramcpy_cpyall(int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        vramsub_cpyall(dst, src, mr);
        leave(fp + 16);
    }

    public static void vramcpy_cpypat(int dst, int pt, int src, int rct, int pat8) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyp16(dst, src, pat8, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyp24(dst, src, pat8, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyp32(dst, src, pat8, mr);
        }
        leave(fp + 16);
    }

    public static void vramcpy_cpyex(int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex16(dst, src, mr);
            } else {
                vramsub_cpyex16a(dst, src, mr);
            }
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex24(dst, src, mr);
            } else {
                vramsub_cpyex24a(dst, src, mr);
            }
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex32(dst, src, mr);
            } else {
                vramsub_cpyex32a(dst, src, mr);
            }
        }
        leave(fp + 16);
    }

    public static void vramcpy_cpyexa(int dst, int pt, int src, int rct) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp) || ld32(dst + _VRAMHDL.alpha) == 0 || ld32(src + _VRAMHDL.alpha) == 0) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyexa16a(dst, src, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyexa24a(dst, src, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyexa32a(dst, src, mr);
        }
        leave(fp + 16);
    }

    public static void vramcpy_cpyalpha(int dst, int pt, int src, int rct, int alpha256) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (Integer.compareUnsigned(alpha256, 256) < 0) {
            alpha256 = 256 - alpha256;
        } else {
            alpha256 = 0;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpya16(dst, src, alpha256, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpya24(dst, src, alpha256, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpya32(dst, src, alpha256, mr);
        }
        leave(fp + 16);
    }

    public static void vramcpy_mix(int dst, int org, int pt, int src, int rct, int alpha64) {
        final int fp = enter(32);
        final int mr = fp + 0;
        if (cpyrectex(mr, dst, pt, org, src, rct) != Common_h.SUCCESS) {
            leave(fp + 32);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mix16(dst, org, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mix24(dst, org, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mix32(dst, org, src, alpha64, mr);
        }
        leave(fp + 32);
    }

    public static void vramcpy_mixcol(int dst, int pt, int src, int rct, int color, int alpha64) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mixcol16(dst, src, color, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mixcol24(dst, src, color, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mixcol32(dst, src, color, alpha64, mr);
        }
        leave(fp + 16);
    }

    public static void vramcpy_zoom(int dst, int pt, int src, int rct, int dot) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (dot <= 0) {
            vramsub_cpy(dst, src, mr);
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_zoom16(dst, src, dot, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_zoom24(dst, src, dot, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_zoom32(dst, src, dot, mr);
        }
        leave(fp + 16);
    }

    public static void vramcpy_mosaic(int dst, int pt, int src, int rct, int dot) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (cpyrect(mr, dst, pt, src, rct) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (dot <= 0) {
            vramsub_cpy(dst, src, mr);
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mosaic16(dst, src, dot, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mosaic24(dst, src, dot, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mosaic32(dst, src, dot, mr);
        }
        leave(fp + 16);
    }

    /**
     * サーフェスをウィンドウとして使う場合…
     * dst:rct <- src(posx, posy)
     */
    public static void vrammix_cpy(int dst, int rct, int src, int pt) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        vramsub_cpy(dst, src, mr);
        leave(fp + 16);
    }

    public static void vrammix_cpyall(int dst, int rct, int src, int pt) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        vramsub_cpyall(dst, src, mr);
        leave(fp + 16);
    }

    public static void vrammix_cpy2(int dst, int rct, int src, int pt, int alpha) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp) || ld32(dst + _VRAMHDL.alpha) == 0) {
            leave(fp + 16);
            return;
        }
        vramsub_cpy2(dst, src, alpha, mr);
        leave(fp + 16);
    }

    public static void vrammix_cpypat(int dst, int rct, int src, int pt, int pat8) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyp16(dst, src, pat8, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyp24(dst, src, pat8, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyp32(dst, src, pat8, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_cpypat16w(int dst, int rct, int src, int pt, int pat16) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyp16w16(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyp16w24(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyp16w32(dst, src, pat16, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_cpypat16h(int dst, int rct, int src, int pt, int pat16) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyp16h16(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyp16h24(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyp16h32(dst, src, pat16, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_cpyex(int dst, int rct, int src, int pt) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex16(dst, src, mr);
            } else {
                vramsub_cpyex16a(dst, src, mr);
            }
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex24(dst, src, mr);
            } else {
                vramsub_cpyex24a(dst, src, mr);
            }
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            if (ld32(src + _VRAMHDL.alpha) == 0) {
                vramsub_cpyex32(dst, src, mr);
            } else {
                vramsub_cpyex32a(dst, src, mr);
            }
        }
        leave(fp + 16);
    }

    public static void vrammix_cpyex2(int dst, int rct, int src, int pt, int alpha64) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(src + _VRAMHDL.alpha) == 0 || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyex16a2(dst, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyex24a2(dst, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyex32a2(dst, src, alpha64, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_cpyexpat16w(int dst, int rct, int src, int pt, int pat16) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(src + _VRAMHDL.alpha) == 0 || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyexp16w16(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyexp16w24(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyexp16w32(dst, src, pat16, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_cpyexpat16h(int dst, int rct, int src, int pt, int pat16) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(src + _VRAMHDL.alpha) == 0 || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_cpyexp16h16(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_cpyexp16h24(dst, src, pat16, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_cpyexp16h32(dst, src, pat16, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_mix(int dst, int org, int rct, int src, int pt, int alpha64) {
        final int fp = enter(32);
        final int mr = fp + 0;
        if (mixrectex(mr, dst, org, rct, src, pt) != Common_h.SUCCESS) {
            leave(fp + 32);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mix16(dst, org, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mix24(dst, org, src, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mix32(dst, org, src, alpha64, mr);
        }
        leave(fp + 32);
    }

    public static void vrammix_mixcol(int dst, int rct, int src, int pt, int color, int alpha64) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mixcol16(dst, src, color, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mixcol24(dst, src, color, alpha64, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mixcol32(dst, src, color, alpha64, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_mixalpha(int dst, int rct, int src, int pt, int color) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 16);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_mixalpha16(dst, src, color, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_mixalpha24(dst, src, color, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_mixalpha32(dst, src, color, mr);
        }
        leave(fp + 16);
    }

    public static void vrammix_graybmp(int dst, int org, int rct, int src, int pt, int bmp, int delta) {
        final int fp = enter(32);
        final int mr = fp + 0;
        if (mixrectex(mr, dst, org, rct, src, pt) != Common_h.SUCCESS) {
            leave(fp + 32);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_gray16(dst, org, src, bmp, delta, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_gray24(dst, org, src, bmp, delta, mr);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_gray32(dst, org, src, bmp, delta, mr);
        }
        leave(fp + 32);
    }

    public static void vrammix_colex(int dst, int rct, int src, int pt, int color) {
        final int fp = enter(16);
        final int mr = fp + 0;
        if (mixrect(mr, dst, rct, src, pt) != Common_h.SUCCESS || ld32(src + _VRAMHDL.bpp) != 8) {
            leave(fp + 16);
            return;
        }
        if (ld32(dst + _VRAMHDL.bpp) == 16) {
            vramsub_colex16(dst, src, color, mr);
        }
        if (ld32(dst + _VRAMHDL.bpp) == 24) {
            vramsub_colex24(dst, src, color, mr);
        }
        if (ld32(dst + _VRAMHDL.bpp) == 32) {
            vramsub_colex32(dst, src, color, mr);
        }
        leave(fp + 16);
    }

    public static void vramsub_resize16(int dst, int drct, int src, int srct) {
        int p = 0;
        int q = 0;
        int r = 0;
        int s = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int x = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(srct + MIX_RECT.srcpos) * 2;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(drct + MIX_RECT.dstpos) * 2;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(drct + MIX_RECT.width) * 2;
        xstep = (ld32(srct + MIX_RECT.width) << 10) / ld32(drct + MIX_RECT.width);
        ystep = (ld32(srct + MIX_RECT.height) << 10) / ld32(drct + MIX_RECT.height);
        yy = 0;
        do {
            xx = 0;
            r = p;
            r += (yy >> 10) * ld32(src + _VRAMHDL.yalign);
            x = ld32(drct + MIX_RECT.width);
            do {
                s = r + (xx >> 10) * 2;
                st16(q, ldu16(s));
                xx += xstep;
                q += 2;
            } while (--x != 0);
            yy += ystep;
            q += dstep;
        } while (st32(drct + MIX_RECT.height, ld32(drct + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_resize24(int dst, int drct, int src, int srct) {
        int p = 0;
        int q = 0;
        int r = 0;
        int s = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int x = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(srct + MIX_RECT.srcpos) * 3;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(drct + MIX_RECT.dstpos) * 3;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(drct + MIX_RECT.width) * 3;
        xstep = (ld32(srct + MIX_RECT.width) << 10) / ld32(drct + MIX_RECT.width);
        ystep = (ld32(srct + MIX_RECT.height) << 10) / ld32(drct + MIX_RECT.height);
        yy = 0;
        do {
            xx = 0;
            r = p;
            r += (yy >> 10) * ld32(src + _VRAMHDL.yalign);
            x = ld32(drct + MIX_RECT.width);
            do {
                s = r + (xx >> 10) * 3;
                st8(q, ldu8(s));
                st8(q + 1, ldu8(s + 1));
                st8(q + 2, ldu8(s + 2));
                xx += xstep;
                q += 3;
            } while (--x != 0);
            yy += ystep;
            q += dstep;
        } while (st32(drct + MIX_RECT.height, ld32(drct + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_resize32(int dst, int drct, int src, int srct) {
        int p = 0;
        int q = 0;
        int r = 0;
        int s = 0;
        int dstep = 0;
        int xstep = 0;
        int ystep = 0;
        int xx = 0;
        int yy = 0;
        int x = 0;
        p = ld32(src + _VRAMHDL.ptr) + ld32(srct + MIX_RECT.srcpos) * 4;
        q = ld32(dst + _VRAMHDL.ptr) + ld32(drct + MIX_RECT.dstpos) * 4;
        dstep = ld32(dst + _VRAMHDL.yalign) - ld32(drct + MIX_RECT.width) * 4;
        xstep = (ld32(srct + MIX_RECT.width) << 10) / ld32(drct + MIX_RECT.width);
        ystep = (ld32(srct + MIX_RECT.height) << 10) / ld32(drct + MIX_RECT.height);
        yy = 0;
        do {
            xx = 0;
            r = p;
            r += (yy >> 10) * ld32(src + _VRAMHDL.yalign);
            x = ld32(drct + MIX_RECT.width);
            do {
                s = r + (xx >> 10) * 4;
                st8(q, ldu8(s));
                st8(q + 1, ldu8(s + 1));
                st8(q + 2, ldu8(s + 2));
                xx += xstep;
                q += 4;
            } while (--x != 0);
            yy += ystep;
            q += dstep;
        } while (st32(drct + MIX_RECT.height, ld32(drct + MIX_RECT.height) - 1) != 0);
    }

    public static int cliprect(int hdl, int rct, int r) {
        final int fp = enter(16);
        final int rect = fp + 0;
        if (Vramhdl.vram_cliprect(rect, hdl, rct) != Common_h.SUCCESS) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        st32(r + MIX_RECT.srcpos, ld32(rect + RECT_T.top) * ld32(hdl + _VRAMHDL.width) + ld32(rect + RECT_T.left));
        st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.srcpos));
        st32(r + MIX_RECT.width, ld32(rect + RECT_T.right) - ld32(rect + RECT_T.left));
        st32(r + MIX_RECT.height, ld32(rect + RECT_T.bottom) - ld32(rect + RECT_T.top));
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static void vrammix_resize(int dst, int drct, int src, int srct) {
        final int fp = enter(32);
        final int drect = fp + 0;
        final int srect = fp + 16;
        if (cliprect(src, srct, srect) != Common_h.SUCCESS || cliprect(dst, drct, drect) != Common_h.SUCCESS) {
            leave(fp + 32);
            return;
        }
        if (ld32(dst + _VRAMHDL.bpp) != ld32(src + _VRAMHDL.bpp)) {
            leave(fp + 32);
            return;
        }
        if (ld32(src + _VRAMHDL.bpp) == 16) {
            vramsub_resize16(dst, drect, src, srect);
        }
        if (ld32(src + _VRAMHDL.bpp) == 24) {
            vramsub_resize24(dst, drect, src, srect);
        }
        if (ld32(src + _VRAMHDL.bpp) == 32) {
            vramsub_resize32(dst, drect, src, srect);
        }
        leave(fp + 32);
    }

    /**
     * ---- font
     */
    public static int txtrect(int dst, int fnt, int pt, int rct, int r) {
        int pos = 0;
        st32(r + MIX_RECT.srcpos, 0);
        st32(r + MIX_RECT.dstpos, ld32(pt + POINT_T.y) * ld32(dst + _VRAMHDL.width));
        st32(r + MIX_RECT.dstpos, ld32(r + MIX_RECT.dstpos) + ld32(pt + POINT_T.x));
        pos = ld32(pt + POINT_T.y) - ld32(rct + RECT_T.top);
        if (pos < 0) {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - pos * ld32(fnt + _FNTDAT.width));
            st32(r + MIX_RECT.height, ld32(fnt + _FNTDAT.height) + pos < ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top) ? ld32(fnt + _FNTDAT.height) + pos : ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top));
        } else {
            st32(r + MIX_RECT.height, ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top) - pos < ld32(fnt + _FNTDAT.height) ? ld32(rct + RECT_T.bottom) - ld32(rct + RECT_T.top) - pos : ld32(fnt + _FNTDAT.height));
        }
        if (ld32(r + MIX_RECT.height) <= 0) {
            return Common_h.FAILURE;
        }
        pos = ld32(pt + POINT_T.x) - ld32(rct + RECT_T.left);
        if (pos < 0) {
            st32(r + MIX_RECT.srcpos, ld32(r + MIX_RECT.srcpos) - pos);
            st32(r + MIX_RECT.width, ld32(fnt + _FNTDAT.width) + pos < ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left) ? ld32(fnt + _FNTDAT.width) + pos : ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left));
        } else {
            st32(r + MIX_RECT.width, ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left) - pos < ld32(fnt + _FNTDAT.width) ? ld32(rct + RECT_T.right) - ld32(rct + RECT_T.left) - pos : ld32(fnt + _FNTDAT.width));
        }
        if (ld32(r + MIX_RECT.width) <= 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static void vramsub_txt8p(int dst, int fnt, int color, int mr) {
        int p = 0;
        int q = 0;
        int alpha = 0;
        int cnt = 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    alpha = Integer.divideUnsigned(alpha * color, Fontmng_h.FDAT_DEPTH);
                    st8(q, alpha & 0xff);
                }
                q += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
    }

    public static void vramsub_txt16p(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int alpha = 0;
        int cnt = 0;
        int col16 = 0;
        final int c16 = fp + 0;
        col16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, col16 & Vramhdl_h.B16MASK);
        st32(c16 + 4, col16 & Vramhdl_h.G16MASK);
        st32(c16 + 8, col16 & Vramhdl_h.R16MASK);
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    alpha = Fontmng_h.FDAT_DEPTH - alpha;
                    if (alpha == 0) {
                        st16(q, col16 & 0xffff);
                    } else {
                        int d = 0;
                        int s = 0;
                        s = ldu16(q);
                        d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.B16MASK;
                        d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.G16MASK;
                        d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.R16MASK;
                        st16(q, d & 0xffff);
                    }
                }
                q += 2;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 2;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt16a(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        int col16 = 0;
        final int c16 = fp + 0;
        col16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, col16 & Vramhdl_h.B16MASK);
        st32(c16 + 4, col16 & Vramhdl_h.G16MASK);
        st32(c16 + 8, col16 & Vramhdl_h.R16MASK);
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    alpha = Fontmng_h.FDAT_DEPTH - alpha;
                    if (alpha == 0) {
                        st16(q, col16 & 0xffff);
                    } else {
                        int d = 0;
                        int s = 0;
                        s = ldu16(q);
                        d = ld32(c16) + (((s & Vramhdl_h.B16MASK) - ld32(c16)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.B16MASK;
                        d |= ld32(c16 + 4) + (((s & Vramhdl_h.G16MASK) - ld32(c16 + 4)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.G16MASK;
                        d |= ld32(c16 + 8) + (((s & Vramhdl_h.R16MASK) - ld32(c16 + 8)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & Vramhdl_h.R16MASK;
                        st16(q, d & 0xffff);
                    }
                    st8(a, Vrammix_h.VRAMALPHA);
                }
                q += 2;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 2;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt16e(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        int col16 = 0;
        final int c16 = fp + 0;
        col16 = (color & 0x0000f8) >> 3 | (color & 0x00fc00) >> 5 | (color & 0xf80000) >> 8;
        st32(c16, col16 & Vramhdl_h.B16MASK);
        st32(c16 + 4, col16 & Vramhdl_h.G16MASK);
        st32(c16 + 8, col16 & Vramhdl_h.R16MASK);
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 2;
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++) * Vrammix_h.VRAMALPHA / Fontmng_h.FDAT_DEPTH;
                if (alpha != 0) {
                    st16(q, col16 & 0xffff);
                    st8(a, alpha & 0xff);
                }
                q += 2;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 2;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt24p(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    if (alpha == Fontmng_h.FDAT_DEPTH) {
                        st8(q, ld32(c24) & 0xff);
                        st8(q + 1, ld32(c24 + 4) & 0xff);
                        st8(q + 2, ld32(c24 + 8) & 0xff);
                    } else {
                        alpha += FDATDEPTHBASE;
                        st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                    }
                }
                q += 3;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 3;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt24a(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    if (alpha == Fontmng_h.FDAT_DEPTH) {
                        st8(q, ld32(c24) & 0xff);
                        st8(q + 1, ld32(c24 + 4) & 0xff);
                        st8(q + 2, ld32(c24 + 8) & 0xff);
                    } else {
                        alpha += FDATDEPTHBASE;
                        st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                    }
                    st8(a, Vrammix_h.VRAMALPHA);
                }
                q += 3;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 3;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt24e(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 3;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++) * Vrammix_h.VRAMALPHA / Fontmng_h.FDAT_DEPTH;
                if (alpha != 0) {
                    st8(q, ld32(c24) & 0xff);
                    st8(q + 1, ld32(c24 + 4) & 0xff);
                    st8(q + 2, ld32(c24 + 8) & 0xff);
                    st8(a, alpha & 0xff);
                }
                q += 3;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 3;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt32p(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    if (alpha == Fontmng_h.FDAT_DEPTH) {
                        st8(q, ld32(c24) & 0xff);
                        st8(q + 1, ld32(c24 + 4) & 0xff);
                        st8(q + 2, ld32(c24 + 8) & 0xff);
                    } else {
                        alpha += FDATDEPTHBASE;
                        st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                    }
                }
                q += 4;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 4;
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt32a(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++);
                if (alpha != 0) {
                    if (alpha == Fontmng_h.FDAT_DEPTH) {
                        st8(q, ld32(c24) & 0xff);
                        st8(q + 1, ld32(c24 + 4) & 0xff);
                        st8(q + 2, ld32(c24 + 8) & 0xff);
                    } else {
                        alpha += FDATDEPTHBASE;
                        st8(q, ldu8(q) + ((ld32(c24) - ldu8(q)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 1, ldu8(q + 1) + ((ld32(c24 + 4) - ldu8(q + 1)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                        st8(q + 2, ldu8(q + 2) + ((ld32(c24 + 8) - ldu8(q + 2)) * alpha >>> Fontmng_h.FDAT_DEPTHBIT) & 0xff);
                    }
                    st8(a, Vrammix_h.VRAMALPHA);
                }
                q += 4;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 4;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_txt32e(int dst, int fnt, int color, int mr) {
        final int fp = enter(16);
        int p = 0;
        int q = 0;
        int a = 0;
        int alpha = 0;
        int cnt = 0;
        final int c24 = fp + 0;
        p = fnt + 1 * _FNTDAT.SIZEOF;
        p += ld32(mr + MIX_RECT.srcpos);
        q = ld32(dst + _VRAMHDL.ptr) + ld32(mr + MIX_RECT.dstpos) * 4;
        st32(c24, color & 0xff);
        st32(c24 + 4, color >>> 8 & 0xff);
        st32(c24 + 8, color >>> 16 & 0xff);
        a = ld32(dst + _VRAMHDL.alpha) + ld32(mr + MIX_RECT.dstpos);
        do {
            cnt = ld32(mr + MIX_RECT.width);
            do {
                alpha = ldu8(p++) * Vrammix_h.VRAMALPHA / Fontmng_h.FDAT_DEPTH;
                if (alpha != 0) {
                    st8(q, ld32(c24) & 0xff);
                    st8(q + 1, ld32(c24 + 4) & 0xff);
                    st8(q + 2, ld32(c24 + 8) & 0xff);
                    st8(a, alpha & 0xff);
                }
                q += 4;
                a += 1;
            } while (--cnt != 0);
            p += (ld32(fnt + _FNTDAT.width) - ld32(mr + MIX_RECT.width));
            q += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width)) * 4;
            a += (ld32(dst + _VRAMHDL.width) - ld32(mr + MIX_RECT.width));
        } while (st32(mr + MIX_RECT.height, ld32(mr + MIX_RECT.height) - 1) != 0);
        leave(fp + 16);
    }

    public static void vramsub_text(int dst, int fhdl, int str, int color, int pt, int rct, int func) {
        final int fp = enter(48);
        int leng = 0;
        final int buf = fp + 0;
        final int rect = fp + 4;
        int fnt = 0;
        final int mr = fp + 20;
        L1: {
            if (str == 0 || pt == 0 || func == 0 || Vramhdl.vram_cliprect(rect, dst, rct) != Common_h.SUCCESS) {
                break L1;
            }
            while (true) {
                leng = Milstr.milutf8_charsize(str);
                if (leng == 0) {
                    break;
                }
                Libc.memcpy(buf, str, leng * 1);
                st8(buf + leng, 0);
                str += leng;
                fnt = Fontmng.fontmng_get(fhdl, buf);
                if (fnt != 0) {
                    if (txtrect(dst, fnt, pt, rect, mr) == Common_h.SUCCESS) {
                        Fn.V_IIII(func).call(dst, fnt, color, mr);
                    }
                    st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + ld32(fnt + _FNTDAT.pitch));
                }
            }
        }
        leave(fp + 48);
        return;
    }

    public static void vrammix_text(int dst, int fhdl, int str, int color, int pt, int rct) {
        int func = 0;
        if (dst == 0) {
            return;
        }
        func = 0;
        if (ld32(dst + _VRAMHDL.bpp) == 8) {
            func = fp_vramsub_txt8p;
        }
        if (ld32(dst + _VRAMHDL.bpp) == 16) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt16a;
            } else {
                func = fp_vramsub_txt16p;
            }
        }
        if (ld32(dst + _VRAMHDL.bpp) == 24) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt24a;
            } else {
                func = fp_vramsub_txt24p;
            }
        }
        if (ld32(dst + _VRAMHDL.bpp) == 32) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt32a;
            } else {
                func = fp_vramsub_txt32p;
            }
        }
        vramsub_text(dst, fhdl, str, color, pt, rct, func);
    }

    public static void vrammix_textex(int dst, int fhdl, int str, int color, int pt, int rct) {
        int func = 0;
        if (dst == 0) {
            return;
        }
        func = 0;
        if (ld32(dst + _VRAMHDL.bpp) == 8) {
            func = fp_vramsub_txt8p;
        }
        if (ld32(dst + _VRAMHDL.bpp) == 16) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt16e;
            } else {
                func = fp_vramsub_txt16p;
            }
        }
        if (ld32(dst + _VRAMHDL.bpp) == 24) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt24e;
            } else {
                func = fp_vramsub_txt24p;
            }
        }
        if (ld32(dst + _VRAMHDL.bpp) == 32) {
            if (ld32(dst + _VRAMHDL.alpha) != 0) {
                func = fp_vramsub_txt32e;
            } else {
                func = fp_vramsub_txt32p;
            }
        }
        vramsub_text(dst, fhdl, str, color, pt, rct, func);
    }
}
