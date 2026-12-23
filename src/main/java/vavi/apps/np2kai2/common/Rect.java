// ported from np2kai: common/rect.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct.UNIRECT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * rect.c
 */
@SuppressWarnings("unused")
public final class Rect {

    private Rect() {}

    public static int rect_in(int rect, int x, int y) {
        if (rect != 0 && ld32(rect + RECT_T.left) <= x && ld32(rect + RECT_T.right) > x && ld32(rect + RECT_T.top) <= y && ld32(rect + RECT_T.bottom) > y) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int rect_num(int rect, int cnt, int x, int y) {
        int i = 0;
        if (rect != 0) {
            for (i = 0; i < cnt; i++, rect += RECT_T.SIZEOF) {
                if (ld32(rect + RECT_T.left) <= x && x < ld32(rect + RECT_T.right) && ld32(rect + RECT_T.top) <= y && y < ld32(rect + RECT_T.bottom)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static int rect_isoverlap(int r1, int r2) {
        if (ld32(r1 + RECT_T.left) >= ld32(r2 + RECT_T.right) || ld32(r1 + RECT_T.right) <= ld32(r2 + RECT_T.left) || ld32(r1 + RECT_T.top) >= ld32(r2 + RECT_T.bottom) || ld32(r1 + RECT_T.bottom) <= ld32(r2 + RECT_T.top)) {
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void rect_enumout(int tag, int base, int arg, int outcb) {
        final int fp = enter(16);
        final int rect = fp + 0;
        if (tag != 0 && base != 0 && outcb != 0) {
            // base.top -> tag.top
            st32(rect + RECT_T.top, ld32(base + RECT_T.top));
            st32(rect + RECT_T.bottom, ld32(tag + RECT_T.top) < ld32(base + RECT_T.bottom) ? ld32(tag + RECT_T.top) : ld32(base + RECT_T.bottom));
            if (ld32(rect + RECT_T.top) < ld32(rect + RECT_T.bottom)) {
                st32(rect + RECT_T.left, ld32(base + RECT_T.left));
                st32(rect + RECT_T.right, ld32(base + RECT_T.right));
                Fn.V_II(outcb).call(arg, rect);
                st32(rect + RECT_T.top, ld32(rect + RECT_T.bottom));
            }
            // -> tag.bottom
            st32(rect + RECT_T.bottom, ld32(tag + RECT_T.bottom) < ld32(base + RECT_T.bottom) ? ld32(tag + RECT_T.bottom) : ld32(base + RECT_T.bottom));
            if (ld32(rect + RECT_T.top) < ld32(rect + RECT_T.bottom)) {
                st32(rect + RECT_T.left, ld32(base + RECT_T.left));
                st32(rect + RECT_T.right, ld32(tag + RECT_T.left) < ld32(base + RECT_T.right) ? ld32(tag + RECT_T.left) : ld32(base + RECT_T.right));
                if (ld32(rect + RECT_T.left) < ld32(rect + RECT_T.right)) {
                    Fn.V_II(outcb).call(arg, rect);
                }
                st32(rect + RECT_T.left, ld32(tag + RECT_T.right) > ld32(base + RECT_T.left) ? ld32(tag + RECT_T.right) : ld32(base + RECT_T.left));
                st32(rect + RECT_T.right, ld32(base + RECT_T.right));
                if (ld32(rect + RECT_T.left) < ld32(rect + RECT_T.right)) {
                    Fn.V_II(outcb).call(arg, rect);
                }
                st32(rect + RECT_T.top, ld32(rect + RECT_T.bottom));
            }
            // -> base.bottom
            st32(rect + RECT_T.bottom, ld32(base + RECT_T.bottom));
            if (ld32(rect + RECT_T.top) < ld32(rect + RECT_T.bottom)) {
                st32(rect + RECT_T.left, ld32(base + RECT_T.left));
                st32(rect + RECT_T.right, ld32(base + RECT_T.right));
                Fn.V_II(outcb).call(arg, rect);
            }
        }
        leave(fp + 16);
    }

    public static void rect_add(int dst, int src) {
        if (ld32(dst + RECT_T.left) > ld32(src + RECT_T.left)) {
            st32(dst + RECT_T.left, ld32(src + RECT_T.left));
        }
        if (ld32(dst + RECT_T.top) > ld32(src + RECT_T.top)) {
            st32(dst + RECT_T.top, ld32(src + RECT_T.top));
        }
        if (ld32(dst + RECT_T.right) < ld32(src + RECT_T.right)) {
            st32(dst + RECT_T.right, ld32(src + RECT_T.right));
        }
        if (ld32(dst + RECT_T.bottom) < ld32(src + RECT_T.bottom)) {
            st32(dst + RECT_T.bottom, ld32(src + RECT_T.bottom));
        }
    }

    public static void unionrect_rst(int unirct) {
        if (unirct != 0) {
            st32(unirct + UNIRECT.type, 0);
        }
    }

    public static void unionrect_add(int unirct, int rct) {
        int type = 0;
        int r = 0;
        L1: {
            if (unirct == 0) {
                break L1;
            }
            type = ld32(unirct + UNIRECT.type);
            if (type < 0) {
                break L1;
            }
            if (rct == 0) {
                type = -1;
            } else {
                r = unirct + UNIRECT.r;
                if (type++ == 0) {
                    copy(unirct + UNIRECT.r, rct, RECT_T.SIZEOF);
                } else {
                    if (ld32(r + RECT_T.left) > ld32(rct + RECT_T.left)) {
                        st32(r + RECT_T.left, ld32(rct + RECT_T.left));
                    }
                    if (ld32(r + RECT_T.top) > ld32(rct + RECT_T.top)) {
                        st32(r + RECT_T.top, ld32(rct + RECT_T.top));
                    }
                    if (ld32(r + RECT_T.right) < ld32(rct + RECT_T.right)) {
                        st32(r + RECT_T.right, ld32(rct + RECT_T.right));
                    }
                    if (ld32(r + RECT_T.bottom) < ld32(rct + RECT_T.bottom)) {
                        st32(r + RECT_T.bottom, ld32(rct + RECT_T.bottom));
                    }
                }
            }
            st32(unirct + UNIRECT.type, type);
        }
        return;
    }

    public static int unionrect_get(int unirct) {
        if (unirct != 0 && ld32(unirct + UNIRECT.type) > 0) {
            return unirct + UNIRECT.r;
        } else {
            return 0;
        }
    }
}
