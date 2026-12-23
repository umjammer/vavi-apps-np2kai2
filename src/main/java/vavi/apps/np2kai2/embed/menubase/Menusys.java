// ported from np2kai: embed/menubase/menusys.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Rect;
import vavi.apps.np2kai2.embed.Vramhdl;
import vavi.apps.np2kai2.embed.Vrammix;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.sdl.Inputmng_h;
import vavi.apps.np2kai2.struct.ITEMSEA;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.MENUPOS;
import vavi.apps.np2kai2.struct.MENURES2;
import vavi.apps.np2kai2.struct.MENUSYS;
import vavi.apps.np2kai2.struct.MSYSITEM;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct._MENUHDL;
import vavi.apps.np2kai2.struct._MSYSWND;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menusys.c
 */
@SuppressWarnings("unused")
public final class Menusys {

    private Menusys() {}

    public static final int MEXIST_SYS = 1;
    public static final int MEXIST_MINIMIZE = 2;
    public static final int MEXIST_CLOSE = 4;
    public static final int MEXIST_ITEM = 8;

    public static final int menusys = alloc(MENUSYS.SIZEOF, 4);
    public static final int str_sysr = alloc(8, 4);
    public static final int str_sysm = alloc(5, 4);
    public static final int str_syss = alloc(5, 4);
    public static final int str_sysn = alloc(9, 4);
    public static final int str_sysx = alloc(9, 4);
    public static final int str_sysc = alloc(6, 4);
    public static final int s_exit = alloc(7 * MSYSITEM.SIZEOF, 4);
    public static final int s_root = alloc(2 * MSYSITEM.SIZEOF, 4);

    public static final int fp__itemsea = fn((Fn.I_II) Menusys::_itemsea);
    public static final int fp_bitemdraw = fn((Fn.V_III) Menusys::bitemdraw);
    public static final int fp_citemdraw = fn((Fn.V_III) Menusys::citemdraw);
    public static final int fp_defcmd = fn((Fn.V_I) Menusys::defcmd);
    public static final int fp_draw = fn((Fn.V_III) Menusys::draw);
    public static final int fp_seaempty = fn((Fn.I_II) Menusys::seaempty);

    /** initial values of the static data */
    public static void init_() {
        stz(str_sysr, "Restore");
        stz(str_sysm, "Move");
        stz(str_syss, "Size");
        stz(str_sysn, "Minimize");
        stz(str_sysx, "Maximize");
        stz(str_sysc, "Close");
        st32(s_exit + MSYSITEM.string, str_sysr);
        st16(s_exit + MSYSITEM.flag, Menubase_h.MENU_GRAY);
        st32(s_exit + 1 * MSYSITEM.SIZEOF + MSYSITEM.string, str_sysm);
        st16(s_exit + 1 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_GRAY);
        st32(s_exit + 2 * MSYSITEM.SIZEOF + MSYSITEM.string, str_syss);
        st16(s_exit + 2 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_GRAY);
        st32(s_exit + 3 * MSYSITEM.SIZEOF + MSYSITEM.string, str_sysn);
        st16(s_exit + 3 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_GRAY);
        st32(s_exit + 4 * MSYSITEM.SIZEOF + MSYSITEM.string, str_sysx);
        st16(s_exit + 4 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_GRAY);
        st16(s_exit + 5 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_SEPARATOR);
        st32(s_exit + 6 * MSYSITEM.SIZEOF + MSYSITEM.string, str_sysc);
        st16(s_exit + 6 * MSYSITEM.SIZEOF + MSYSITEM.id, Menubase_h.SID_CLOSE);
        st16(s_exit + 6 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menubase_h.MENU_DELETED);
        st32(s_root + MSYSITEM.child, s_exit);
        st16(s_root + MSYSITEM.flag, Menusys_h.MENUS_SYSTEM);
        st16(s_root + 1 * MSYSITEM.SIZEOF + MSYSITEM.id, Menubase_h.SID_CLOSE);
        st16(s_root + 1 * MSYSITEM.SIZEOF + MSYSITEM.flag, Menusys_h.MENUS_CLOSE | Menubase_h.MENU_DELETED);
    }

    /**
     * ---- regist
     */
    public static int seaempty(int vpItem, int vpArg) {
        if ((ldu16(vpItem + _MENUHDL.flag) & Menubase_h.MENU_DELETED) != 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int append1(int sys, int item) {
        final int fp = enter(64);
        int ret = 0;
        final int hdl = fp + 0;
        Libc.memset(hdl, 0, _MENUHDL.SIZEOF);
        st16(hdl + _MENUHDL.id, ldu16(item + MSYSITEM.id));
        st16(hdl + _MENUHDL.flag, ldu16(item + MSYSITEM.flag) & ~Menubase_h.MENU_DELETED);
        if (ld32(item + MSYSITEM.string) != 0) {
            Milstr.milutf8_ncpy(hdl + _MENUHDL.string, ld32(item + MSYSITEM.string), 32 / 1);
        }
        ret = Lstarray.listarray_enum(ld32(sys + MENUSYS.res), fp_seaempty, 0);
        if (ret != 0) {
            copy(ret, hdl, _MENUHDL.SIZEOF);
        } else {
            ret = Lstarray.listarray_append(ld32(sys + MENUSYS.res), hdl);
        }
        if (ret != 0) {
            if (ld32(sys + MENUSYS.lastres) != 0) {
                st32(ld32(sys + MENUSYS.lastres) + _MENUHDL.chain, ret);
            }
            st32(sys + MENUSYS.lastres, ret);
        }
        leave(fp + 64);
        return ret;
    }

    public static int appends(int sys, int item) {
        int ret = 0;
        int cur = 0;
        L1: {
            ret = append1(sys, item);
            cur = ret;
            while (true) {
                if (cur == 0) {
                    break L1;
                }
                if (ld32(item + MSYSITEM.child) != 0) {
                    st32(cur + _MENUHDL.child, appends(sys, ld32(item + MSYSITEM.child)));
                }
                if ((ldu16(item + MSYSITEM.flag) & Menubase_h.MENU_DELETED) != 0) {
                    break;
                }
                item += MSYSITEM.SIZEOF;
                st32(cur + _MENUHDL.next, append1(sys, item));
                cur = ld32(cur + _MENUHDL.next);
            }
            return ret;
        }
        return 0;
    }

    public static void draw(int dst, int rect, int arg) {
        int sys = 0;
        int cnt = 0;
        int wnd = 0;
        sys = menusys;
        wnd = sys + MENUSYS.wnd;
        cnt = ld32(sys + MENUSYS.depth);
        while (cnt-- != 0) {
            Vrammix.vrammix_cpy2(dst, rect, ld32(wnd + _MSYSWND.vram), 0, 2);
            wnd += _MSYSWND.SIZEOF;
        }
    }

    public static int getitem(int sys, int depth, int pos) {
        int ret = 0;
        L1: {
            if (Integer.compareUnsigned(depth, ld32(sys + MENUSYS.depth)) >= 0) {
                break L1;
            }
            ret = ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.menu);
            while (ret != 0) {
                if (pos == 0) {
                    if ((ldu16(ret + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                        return ret;
                    } else {
                        break;
                    }
                }
                pos--;
                ret = ld32(ret + _MENUHDL.next);
            }
        }
        return 0;
    }

    public static void wndclose(int sys, int depth) {
        int wnd = 0;
        st32(sys + MENUSYS.depth, depth);
        wnd = sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF;
        while (depth < Menusys_h.MENUSYS_MAX) {
            Menubase.menubase_clrrect(ld32(wnd + _MSYSWND.vram));
            Vramhdl.vram_destroy(ld32(wnd + _MSYSWND.vram));
            st32(wnd + _MSYSWND.vram, 0);
            wnd += _MSYSWND.SIZEOF;
            depth++;
        }
    }

    public static void bitemdraw(int vram, int menu, int flag) {
        final int fp = enter(16);
        int font = 0;
        final int pt = fp + 0;
        int color = 0;
        int pos = 0;
        int menutype = 0;
        font = ld32(Menubase.menubase + MENUBASE.font);
        menutype = ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK;
        if (menutype == 0) {
            Vramhdl.vram_filldat(vram, menu + _MENUHDL.rct, ld32(Menuvram.menucolor + 24));
            pos = 0;
            if (flag != 0) {
                pos = 1;
            }
            if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_GRAY) == 0) {
                color = ld32(Menuvram.menucolor + 28);
            } else {
                st32(pt + POINT_T.x, ld32(menu + _MENUHDL.rct + RECT_T.left) + pos + Menudeco_inc.MENUSYS_SXSYS + Menudeco_inc.MENU_DSTEXT);
                st32(pt + POINT_T.y, ld32(menu + _MENUHDL.rct + RECT_T.top) + pos + Menudeco_inc.MENUSYS_SYSYS + Menudeco_inc.MENU_DSTEXT);
                Vrammix.vrammix_text(vram, font, menu + _MENUHDL.string, ld32(Menuvram.menucolor + 36), pt, 0);
                color = ld32(Menuvram.menucolor + 32);
            }
            st32(pt + POINT_T.x, ld32(menu + _MENUHDL.rct + RECT_T.left) + pos + Menudeco_inc.MENUSYS_SXSYS);
            st32(pt + POINT_T.y, ld32(menu + _MENUHDL.rct + RECT_T.top) + pos + Menudeco_inc.MENUSYS_SYSYS);
            Vrammix.vrammix_text(vram, font, menu + _MENUHDL.string, color, pt, 0);
            if (flag != 0) {
                Menuvram.menuvram_box(vram, menu + _MENUHDL.rct, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4, flag == 2 ? 1 : 0);
            }
        }
        leave(fp + 16);
    }

    public static int wndopenbase(int sys) {
        final int fp = enter(32);
        int menu = 0;
        final int mrect = fp + 0;
        int vram = 0;
        int items = 0;
        int posx = 0;
        int rootflg = 0;
        int menutype = 0;
        int height = 0;
        final int pt = fp + 16;
        L1: {
            wndclose(sys, 0);
            rootflg = 0;
            menu = ld32(sys + MENUSYS.root);
            while (menu != 0) {
                // メニュー内容を調べる。
                if ((ldu16(menu + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                    switch (ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK) {
                    case Menusys_h.MENUS_POPUP:
                        break;
                    case Menusys_h.MENUS_SYSTEM:
                        rootflg |= MEXIST_SYS;
                        break;
                    case Menusys_h.MENUS_MINIMIZE:
                        rootflg |= MEXIST_MINIMIZE;
                        break;
                    case Menusys_h.MENUS_CLOSE:
                        rootflg |= MEXIST_CLOSE;
                        break;
                    default:
                        rootflg |= MEXIST_ITEM;
                        break;
                    }
                }
                menu = ld32(menu + _MENUHDL.next);
            }
            st32(mrect + RECT_T.left, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
            st32(mrect + RECT_T.top, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
            st32(mrect + RECT_T.right, ld32(Menubase.menubase + MENUBASE.width) - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER));
            st32(mrect + RECT_T.bottom, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + Menudeco_inc.MENUSYS_CYCAPTION);
            height = (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER) * 2 + Menudeco_inc.MENUSYS_CYCAPTION;
            if ((rootflg & MEXIST_ITEM) != 0) {
                height += Menudeco_inc.MENUSYS_BCAPTION * 3 + Menudeco_inc.MENUSYS_CYSYS;
                st32(mrect + RECT_T.left, ld32(mrect + RECT_T.left) + Menudeco_inc.MENUSYS_BCAPTION);
                st32(mrect + RECT_T.top, ld32(mrect + RECT_T.top) + Menudeco_inc.MENUSYS_BCAPTION);
                st32(mrect + RECT_T.right, ld32(mrect + RECT_T.right) - Menudeco_inc.MENUSYS_BCAPTION);
                st32(mrect + RECT_T.bottom, ld32(mrect + RECT_T.bottom) + Menudeco_inc.MENUSYS_BCAPTION);
            }
            vram = Menuvram.menuvram_create(ld32(Menubase.menubase + MENUBASE.width), height, ld32(Menubase.menubase + MENUBASE.bpp));
            st32(sys + MENUSYS.wnd + _MSYSWND.vram, vram);
            if (vram == 0) {
                break L1;
            }
            if ((ldu16(sys + MENUSYS.style) & Menusys_h.MENUSTYLE_BOTTOM) != 0) {
                st32(vram + _VRAMHDL.posy, 0 > ld32(Menubase.menuvram + _VRAMHDL.height) - height ? 0 : ld32(Menubase.menuvram + _VRAMHDL.height) - height);
            }
            Menuvram.menuvram_caption(vram, mrect, ldu16(sys + MENUSYS.icon), sys + MENUSYS.title);
            Menubase.menubase_setrect(vram, 0);
            menu = ld32(sys + MENUSYS.root);
            st32(sys + MENUSYS.wnd + _MSYSWND.menu, menu);
            st32(sys + MENUSYS.wnd + _MSYSWND.focus, -1);
            st32(sys + MENUSYS.depth, ld32(sys + MENUSYS.depth) + 1);
            items = 0;
            posx = Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + Menudeco_inc.MENUSYS_BCAPTION;
            while (menu != 0) {
                if ((ldu16(menu + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                    menutype = ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK;
                    if (menutype == Menusys_h.MENUS_POPUP) {
                    } else if (menutype == Menusys_h.MENUS_SYSTEM) {
                        st32(menu + _MENUHDL.rct + RECT_T.left, ld32(mrect + RECT_T.left) + Menudeco_inc.MENU_PXCAPTION);
                        st32(menu + _MENUHDL.rct + RECT_T.right, ld32(menu + _MENUHDL.rct + RECT_T.left));
                        st32(menu + _MENUHDL.rct + RECT_T.top, ld32(mrect + RECT_T.top) + Menudeco_inc.MENU_PYCAPTION);
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, ld32(menu + _MENUHDL.rct + RECT_T.top));
                        if (ldu16(sys + MENUSYS.icon) != 0) {
                            st32(menu + _MENUHDL.rct + RECT_T.right, ld32(menu + _MENUHDL.rct + RECT_T.right) + Menudeco_inc.MENUSYS_SZICON);
                            st32(menu + _MENUHDL.rct + RECT_T.bottom, ld32(menu + _MENUHDL.rct + RECT_T.bottom) + Menudeco_inc.MENUSYS_SZICON);
                        }
                    } else if (menutype == Menusys_h.MENUS_MINIMIZE) {
                        st32(menu + _MENUHDL.rct + RECT_T.right, ld32(mrect + RECT_T.right) - Menudeco_inc.MENU_PXCAPTION);
                        if ((rootflg & MEXIST_CLOSE) != 0) {
                            st32(menu + _MENUHDL.rct + RECT_T.right, ld32(menu + _MENUHDL.rct + RECT_T.right) - (Menudeco_inc.MENUSYS_CXCLOSE + Menudeco_inc.MENU_LINE * 2));
                        }
                        st32(menu + _MENUHDL.rct + RECT_T.left, ld32(menu + _MENUHDL.rct + RECT_T.right) - Menudeco_inc.MENUSYS_CXCLOSE);
                        st32(menu + _MENUHDL.rct + RECT_T.top, ld32(mrect + RECT_T.top) + (Menudeco_inc.MENUSYS_CYCAPTION - Menudeco_inc.MENUSYS_CYCLOSE) / 2);
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, ld32(menu + _MENUHDL.rct + RECT_T.top) + Menudeco_inc.MENUSYS_CYCLOSE);
                        Menuvram.menuvram_minimizebtn(vram, menu + _MENUHDL.rct, 0);
                    } else if (menutype == Menusys_h.MENUS_CLOSE) {
                        st32(menu + _MENUHDL.rct + RECT_T.right, ld32(mrect + RECT_T.right) - Menudeco_inc.MENU_PXCAPTION);
                        st32(menu + _MENUHDL.rct + RECT_T.left, ld32(menu + _MENUHDL.rct + RECT_T.right) - Menudeco_inc.MENUSYS_CXCLOSE);
                        st32(menu + _MENUHDL.rct + RECT_T.top, ld32(mrect + RECT_T.top) + (Menudeco_inc.MENUSYS_CYCAPTION - Menudeco_inc.MENUSYS_CYCLOSE) / 2);
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, ld32(menu + _MENUHDL.rct + RECT_T.top) + Menudeco_inc.MENUSYS_CYCLOSE);
                        Menuvram.menuvram_closebtn(vram, menu + _MENUHDL.rct, 0);
                    } else {
                        st32(menu + _MENUHDL.rct + RECT_T.left, posx);
                        st32(menu + _MENUHDL.rct + RECT_T.top, ld32(mrect + RECT_T.bottom) + Menudeco_inc.MENUSYS_BCAPTION);
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, ld32(menu + _MENUHDL.rct + RECT_T.top) + Menudeco_inc.MENUSYS_CYSYS);
                        Fontmng.fontmng_getsize(ld32(Menubase.menubase + MENUBASE.font), menu + _MENUHDL.string, pt);
                        posx += Menudeco_inc.MENUSYS_SXSYS + ld32(pt + POINT_T.x) + Menudeco_inc.MENUSYS_LXSYS;
                        if (posx >= ld32(Menubase.menubase + MENUBASE.width) - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + Menudeco_inc.MENUSYS_BCAPTION)) {
                            break;
                        }
                        st32(menu + _MENUHDL.rct + RECT_T.right, posx);
                        bitemdraw(vram, menu, 0);
                    }
                }
                items++;
                menu = ld32(menu + _MENUHDL.next);
            }
            st32(sys + MENUSYS.wnd + _MSYSWND.items, items);
            leave(fp + 32);
            return Common_h.SUCCESS;
        }
        leave(fp + 32);
        return Common_h.FAILURE;
    }

    public static void citemdraw2(int vram, int menu, int mvc, int pos) {
        final int fp = enter(16);
        int res = 0;
        final int pt = fp + 0;
        res = Menures.menures_sys;
        if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_CHECKED) != 0) {
            st32(pt + POINT_T.x, ld32(menu + _MENUHDL.rct + RECT_T.left) + Menudeco_inc.MENUSYS_SXITEM + pos);
            st32(pt + POINT_T.y, ld32(menu + _MENUHDL.rct + RECT_T.top) + pos);
            Menuvram.menuvram_res3put(vram, res, pt, mvc);
        }
        if (ld32(menu + _MENUHDL.child) != 0) {
            st32(pt + POINT_T.x, ld32(menu + _MENUHDL.rct + RECT_T.right) - Menudeco_inc.MENUSYS_SXITEM - ld32(res + 1 * MENURES2.SIZEOF + MENURES2.width) + pos);
            st32(pt + POINT_T.y, ld32(menu + _MENUHDL.rct + RECT_T.top) + pos);
            Menuvram.menuvram_res3put(vram, res + 1 * MENURES2.SIZEOF, pt, mvc);
        }
        leave(fp + 16);
    }

    public static void citemdraw(int vram, int menu, int flag) {
        final int fp = enter(16);
        final int pt = fp + 0;
        int font = 0;
        int left = 0;
        int right = 0;
        int top = 0;
        int txtcol = 0;
        Vramhdl.vram_filldat(vram, menu + _MENUHDL.rct, flag != 0 ? 0x000080 : 0xc0c0c0);
        if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_SEPARATOR) != 0) {
            left = ld32(menu + _MENUHDL.rct + RECT_T.left) + Menudeco_inc.MENUSYS_SXSEP;
            right = ld32(menu + _MENUHDL.rct + RECT_T.right) - Menudeco_inc.MENUSYS_LXSEP;
            top = ld32(menu + _MENUHDL.rct + RECT_T.top) + Menudeco_inc.MENUSYS_SYSEP;
            Menuvram.menuvram_linex(vram, left, top, right, Menuvram_h.MVC_SHADOW);
            Menuvram.menuvram_linex(vram, left, top + Menudeco_inc.MENU_LINE, right, Menuvram_h.MVC_HILIGHT);
        } else {
            left = ld32(menu + _MENUHDL.rct + RECT_T.left) + Menudeco_inc.MENUSYS_SXITEM + Menudeco_inc.MENUSYS_CXCHECK;
            top = ld32(menu + _MENUHDL.rct + RECT_T.top) + Menudeco_inc.MENUSYS_SYITEM;
            font = ld32(Menubase.menubase + MENUBASE.font);
            if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_GRAY) == 0) {
                txtcol = flag != 0 ? Menuvram_h.MVC_CURTEXT : Menuvram_h.MVC_TEXT;
            } else {
                if (flag == 0) {
                    st32(pt + POINT_T.x, left + Menudeco_inc.MENU_DSTEXT);
                    st32(pt + POINT_T.y, top + Menudeco_inc.MENU_DSTEXT);
                    Vrammix.vrammix_text(vram, font, menu + _MENUHDL.string, ld32(Menuvram.menucolor + 36), pt, 0);
                    citemdraw2(vram, menu, Menuvram_h.MVC_GRAYTEXT2, 1);
                }
                txtcol = Menuvram_h.MVC_GRAYTEXT1;
            }
            st32(pt + POINT_T.x, left);
            st32(pt + POINT_T.y, top);
            Vrammix.vrammix_text(vram, font, menu + _MENUHDL.string, ld32(Menuvram.menucolor + txtcol * 4), pt, 0);
            citemdraw2(vram, menu, txtcol, 0);
        }
        leave(fp + 16);
    }

    public static int childopn(int sys, int depth, int pos) {
        final int fp = enter(32);
        int menu = 0;
        final int parent = fp + 0;
        int dir = 0;
        int width = 0;
        int height = 0;
        int items = 0;
        int wnd = 0;
        int drawitems = 0;
        final int pt = fp + 16;
        L1: {
            menu = getitem(sys, depth, pos);
            if (menu == 0 || ld32(menu + _MENUHDL.child) == 0) {
                break L1;
            }
            wnd = sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF;
            if ((ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK) == Menusys_h.MENUS_POPUP) {
                st32(parent + RECT_T.left, ld32(sys + MENUSYS.popupx));
                st32(parent + RECT_T.top, ld32(sys + MENUSYS.popupy) > ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.height) ? ld32(sys + MENUSYS.popupy) : ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.height));
                st32(parent + RECT_T.right, ld32(parent + RECT_T.left));
                st32(parent + RECT_T.bottom, ld32(parent + RECT_T.top));
                dir = 0;
            } else {
                st32(parent + RECT_T.left, ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posx) + ld32(menu + _MENUHDL.rct + RECT_T.left));
                st32(parent + RECT_T.top, ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posy) + ld32(menu + _MENUHDL.rct + RECT_T.top));
                st32(parent + RECT_T.right, ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posx) + ld32(menu + _MENUHDL.rct + RECT_T.right));
                st32(parent + RECT_T.bottom, ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posy) + ld32(menu + _MENUHDL.rct + RECT_T.bottom));
                dir = depth + 1;
            }
            if (depth >= Menusys_h.MENUSYS_MAX - 1) {
                break L1;
            }
            wnd += _MSYSWND.SIZEOF;
            width = 0;
            height = Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER;
            items = 0;
            drawitems = 0;
            menu = ld32(menu + _MENUHDL.child);
            st32(wnd + _MSYSWND.menu, menu);
            while (menu != 0) {
                if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_DISABLE) == 0) {
                    st32(menu + _MENUHDL.rct + RECT_T.left, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
                    st32(menu + _MENUHDL.rct + RECT_T.top, height);
                    if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_SEPARATOR) != 0) {
                        if (height > ld32(Menubase.menubase + MENUBASE.height) - Menudeco_inc.MENUSYS_CYSEP - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER)) {
                            break;
                        }
                        height += Menudeco_inc.MENUSYS_CYSEP;
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, height);
                    } else {
                        if (height > ld32(Menubase.menubase + MENUBASE.height) - Menudeco_inc.MENUSYS_CYITEM - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER)) {
                            break;
                        }
                        height += Menudeco_inc.MENUSYS_CYITEM;
                        st32(menu + _MENUHDL.rct + RECT_T.bottom, height);
                        Fontmng.fontmng_getsize(ld32(Menubase.menubase + MENUBASE.font), menu + _MENUHDL.string, pt);
                        if (width < ld32(pt + POINT_T.x)) {
                            width = ld32(pt + POINT_T.x);
                        }
                    }
                }
                items++;
                menu = ld32(menu + _MENUHDL.next);
            }
            width += (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + Menudeco_inc.MENUSYS_SXITEM) * 2 + Menudeco_inc.MENUSYS_CXCHECK + Menudeco_inc.MENUSYS_CXNEXT;
            if (width >= ld32(Menubase.menubase + MENUBASE.width)) {
                width = ld32(Menubase.menubase + MENUBASE.width);
            }
            height += Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER;
            st32(wnd + _MSYSWND.vram, Menuvram.menuvram_create(width, height, ld32(Menubase.menubase + MENUBASE.bpp)));
            if (ld32(wnd + _MSYSWND.vram) == 0) {
                break L1;
            }
            if (dir == 1) {
                if (ld32(parent + RECT_T.top) < height || ld32(parent + RECT_T.bottom) < ld32(Menubase.menubase + MENUBASE.height) - height) {
                    st32(parent + RECT_T.top, ld32(parent + RECT_T.bottom));
                } else {
                    st32(parent + RECT_T.top, ld32(parent + RECT_T.top) - height);
                }
            } else if (dir >= 2) {
                if (ld32(parent + RECT_T.left) < width || ld32(parent + RECT_T.right) < ld32(Menubase.menubase + MENUBASE.width) - width) {
                    st32(parent + RECT_T.left, ld32(parent + RECT_T.right));
                } else {
                    st32(parent + RECT_T.left, ld32(parent + RECT_T.left) - width);
                }
                if (ld32(parent + RECT_T.top) > ld32(Menubase.menubase + MENUBASE.height) - height && ld32(parent + RECT_T.bottom) >= height) {
                    st32(parent + RECT_T.top, ld32(parent + RECT_T.bottom) - height);
                }
            }
            st32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posx, ld32(parent + RECT_T.left) < ld32(Menubase.menubase + MENUBASE.width) - width ? ld32(parent + RECT_T.left) : ld32(Menubase.menubase + MENUBASE.width) - width);
            st32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posy, ld32(parent + RECT_T.top) < ld32(Menubase.menubase + MENUBASE.height) - height ? ld32(parent + RECT_T.top) : ld32(Menubase.menubase + MENUBASE.height) - height);
            st32(wnd + _MSYSWND.items, items);
            st32(wnd + _MSYSWND.focus, -1);
            st32(sys + MENUSYS.depth, ld32(sys + MENUSYS.depth) + 1);
            menu = ld32(wnd + _MSYSWND.menu);
            drawitems = items;
            while (drawitems-- != 0) {
                if ((ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_DISABLE) == 0) {
                    st32(menu + _MENUHDL.rct + RECT_T.right, width - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER));
                    citemdraw(ld32(wnd + _MSYSWND.vram), menu, 0);
                }
                menu = ld32(menu + _MENUHDL.next);
            }
            Menubase.menubase_setrect(ld32(wnd + _MSYSWND.vram), 0);
            leave(fp + 32);
            return Common_h.SUCCESS;
        }
        leave(fp + 32);
        return Common_h.FAILURE;
    }

    public static int openpopup(int sys) {
        int menu = 0;
        int pos = 0;
        if (ld32(sys + MENUSYS.depth) == 1) {
            pos = 0;
            menu = ld32(sys + MENUSYS.root);
            while (menu != 0) {
                if ((ldu16(menu + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                    if ((ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK) == Menusys_h.MENUS_POPUP) {
                        st32(sys + MENUSYS.wnd + _MSYSWND.focus, pos);
                        childopn(sys, 0, pos);
                        return 1;
                    }
                }
                menu = ld32(menu + _MENUHDL.next);
                pos++;
            }
        }
        return 0;
    }

    public static void itemdraw(int sys, int depth, int pos, int flag) {
        int menu = 0;
        int vram = 0;
        int drawfn = 0;
        menu = getitem(sys, depth, pos);
        if (menu != 0) {
            vram = ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.vram);
            drawfn = depth != 0 ? fp_citemdraw : fp_bitemdraw;
            Fn.V_III(drawfn).call(vram, menu, flag);
            Menubase.menubase_setrect(vram, menu + _MENUHDL.rct);
        }
    }

    public static void getposinfo(int sys, int pos, int x, int y) {
        final int fp = enter(16);
        final int rct = fp + 0;
        int cnt = 0;
        int wnd = 0;
        int menu = 0;
        cnt = ld32(sys + MENUSYS.depth);
        wnd = sys + MENUSYS.wnd + cnt * _MSYSWND.SIZEOF;
        while (cnt-- != 0) {
            wnd -= _MSYSWND.SIZEOF;
            if (ld32(wnd + _MSYSWND.vram) != 0) {
                Vramhdl.vram_getrect(ld32(wnd + _MSYSWND.vram), rct);
                if (Rect.rect_in(rct, x, y) != 0) {
                    x -= ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posx);
                    y -= ld32(ld32(wnd + _MSYSWND.vram) + _VRAMHDL.posy);
                    break;
                }
            }
        }
        if (cnt >= 0) {
            st32(pos + MENUPOS.depth, cnt);
            st32(pos + MENUPOS.wnd, wnd);
            menu = ld32(wnd + _MSYSWND.menu);
            cnt = 0;
            while (menu != 0 && cnt < ld32(wnd + _MSYSWND.items)) {
                if ((ldu16(menu + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                    if (Rect.rect_in(menu + _MENUHDL.rct, x, y) != 0) {
                        st32(pos + MENUPOS.pos, cnt);
                        st32(pos + MENUPOS.menu, menu);
                        leave(fp + 16);
                        return;
                    }
                }
                cnt++;
                menu = ld32(menu + _MENUHDL.next);
            }
        } else {
            st32(pos + MENUPOS.depth, -1);
            st32(pos + MENUPOS.wnd, 0);
        }
        st32(pos + MENUPOS.pos, -1);
        st32(pos + MENUPOS.menu, 0);
        leave(fp + 16);
    }

    public static void defcmd(int id) {
    }

    public static int menusys_create(int item, int cmd, int icon, int title) {
        int ret = 0;
        int r = 0;
        int hdl = 0;
        L1: {
            ret = menusys;
            Libc.memset(ret, 0, MENUSYS.SIZEOF);
            st16(ret + MENUSYS.icon, icon);
            if (cmd == 0) {
                cmd = fp_defcmd;
            }
            st32(ret + MENUSYS.cmd, cmd);
            if (title != 0) {
                Milstr.milutf8_ncpy(ret + MENUSYS.title, title, 128 / 1);
            }
            r = Lstarray.listarray_new(_MENUHDL.SIZEOF, 32);
            if (r == 0) {
                break L1;
            }
            st32(ret + MENUSYS.res, r);
            hdl = appends(ret, s_root);
            if (hdl == 0) {
                break L1;
            }
            st32(ret + MENUSYS.root, hdl);
            if (item != 0) {
                while (ld32(hdl + _MENUHDL.next) != 0) {
                    hdl = ld32(hdl + _MENUHDL.next);
                }
                st32(hdl + _MENUHDL.next, appends(ret, item));
            }
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void menusys_destroy() {
        int sys = 0;
        sys = menusys;
        wndclose(sys, 0);
        if (ld32(sys + MENUSYS.res) != 0) {
            Lstarray.listarray_destroy(ld32(sys + MENUSYS.res));
        }
    }

    public static int menusys_open(int x, int y) {
        int sys = 0;
        L1: {
            sys = menusys;
            if (Menubase.menubase_open(1) != Common_h.SUCCESS) {
                break L1;
            }
            st32(sys + MENUSYS.opened, 0);
            st32(sys + MENUSYS.lastdepth, -1);
            st32(sys + MENUSYS.lastpos, -1);
            if (wndopenbase(sys) != Common_h.SUCCESS) {
                break L1;
            }
            st32(sys + MENUSYS.popupx, x);
            st32(sys + MENUSYS.popupy, y);
            st32(sys + MENUSYS.opened, openpopup(sys));
            Menubase.menubase_draw(fp_draw, sys);
            return Common_h.SUCCESS;
        }
        Menubase.menubase_close();
        return Common_h.FAILURE;
    }

    public static void menusys_close() {
        int sys = 0;
        sys = menusys;
        wndclose(sys, 0);
    }

    public static void menusys_moving(int x, int y, int btn) {
        final int fp = enter(16);
        int sys = 0;
        final int cur = fp + 0;
        int topwnd = 0;
        sys = menusys;
        getposinfo(sys, cur, x, y);
        // メニューを閉じる〜
        if (ld32(cur + MENUPOS.depth) < 0) {
            if (btn == 2) {
                Menubase.menubase_close();
                leave(fp + 16);
                return;
            }
        }
        topwnd = ld32(sys + MENUSYS.depth) - 1;
        if (ld32(cur + MENUPOS.menu) != 0) {
            if (ld32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus) != ld32(cur + MENUPOS.pos)) {
                if (ld32(sys + MENUSYS.opened) != 0) {
                    if (ld32(cur + MENUPOS.depth) != topwnd) {
                        wndclose(sys, ld32(cur + MENUPOS.depth) + 1);
                    }
                    if ((ldu16(ld32(cur + MENUPOS.menu) + _MENUHDL.flag) & Menubase_h.MENU_GRAY) == 0 && ld32(ld32(cur + MENUPOS.menu) + _MENUHDL.child) != 0) {
                        childopn(sys, ld32(cur + MENUPOS.depth), ld32(cur + MENUPOS.pos));
                    }
                }
                itemdraw(sys, ld32(cur + MENUPOS.depth), ld32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus), 0);
                itemdraw(sys, ld32(cur + MENUPOS.depth), ld32(cur + MENUPOS.pos), 2 - ld32(sys + MENUSYS.opened));
                st32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus, ld32(cur + MENUPOS.pos));
            }
            if ((ldu16(ld32(cur + MENUPOS.menu) + _MENUHDL.flag) & Menubase_h.MENU_GRAY) == 0) {
                if (btn == 1) {
                    if (ld32(sys + MENUSYS.opened) == 0 && ld32(cur + MENUPOS.depth) == 0 && ld32(ld32(cur + MENUPOS.menu) + _MENUHDL.child) != 0) {
                        wndclose(sys, 1);
                        itemdraw(sys, 0, ld32(cur + MENUPOS.pos), 1);
                        childopn(sys, 0, ld32(cur + MENUPOS.pos));
                        st32(sys + MENUSYS.opened, 1);
                    }
                } else if (btn == 2) {
                    if (ldu16(ld32(cur + MENUPOS.menu) + _MENUHDL.id) != 0 && (ldu16(ld32(cur + MENUPOS.menu) + _MENUHDL.flag) & Menubase_h.MENU_NOSEND) == 0) {
                        Menubase.menubase_close();
                        Fn.V_I(ld32(sys + MENUSYS.cmd)).call(ldu16(ld32(cur + MENUPOS.menu) + _MENUHDL.id));
                        leave(fp + 16);
                        return;
                    }
                }
            }
        } else {
            if (btn == 1 && ld32(cur + MENUPOS.depth) == 0) {
                wndclose(sys, 1);
                itemdraw(sys, 0, ld32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus), 0);
                st32(sys + MENUSYS.opened, openpopup(sys));
            } else if (ld32(cur + MENUPOS.depth) != topwnd) {
                st32(cur + MENUPOS.depth, topwnd);
                st32(cur + MENUPOS.pos, -1);
                st32(cur + MENUPOS.wnd, sys + MENUSYS.wnd + ld32(cur + MENUPOS.depth) * _MSYSWND.SIZEOF);
                if (ld32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus) != ld32(cur + MENUPOS.pos)) {
                    itemdraw(sys, ld32(cur + MENUPOS.depth), ld32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus), 0);
                    st32(ld32(cur + MENUPOS.wnd) + _MSYSWND.focus, ld32(cur + MENUPOS.pos));
                }
            }
        }
        Menubase.menubase_draw(fp_draw, sys);
        leave(fp + 16);
    }

    public static void focusmove(int sys, int depth, int dir) {
        int wnd = 0;
        int menu = 0;
        int pos = 0;
        int target = 0;
        int tarpos = 0;
        wnd = sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF;
        target = 0;
        tarpos = 0;
        pos = 0;
        menu = ld32(wnd + _MSYSWND.menu);
        while (menu != 0) {
            if (pos == ld32(wnd + _MSYSWND.focus)) {
                if (dir < 0 && target != 0) {
                    break;
                }
            } else if ((ldu16(menu + _MENUHDL.flag) & Menusys_h.MENUS_CTRLMASK) <= Menusys_h.MENUS_SYSTEM && (ldu16(menu + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_GRAY | Menubase_h.MENU_SEPARATOR)) == 0) {
                if (dir < 0) {
                    target = menu;
                    tarpos = pos;
                } else {
                    if (pos < ld32(wnd + _MSYSWND.focus)) {
                        if (target == 0) {
                            target = menu;
                            tarpos = pos;
                        }
                    } else {
                        target = menu;
                        tarpos = pos;
                        break;
                    }
                }
            }
            pos++;
            menu = ld32(menu + _MENUHDL.next);
        }
        if (target == 0) {
            return;
        }
        itemdraw(sys, depth, ld32(wnd + _MSYSWND.focus), 0);
        itemdraw(sys, depth, tarpos, 2 - ld32(sys + MENUSYS.opened));
        st32(wnd + _MSYSWND.focus, tarpos);
        // TRACEOUT(("focus = %d", tarpos));
        if (depth == 0) {
            if (ld32(sys + MENUSYS.opened) != 0) {
                wndclose(sys, 1);
                childopn(sys, 0, tarpos);
            }
        } else {
            if (depth != ld32(sys + MENUSYS.depth) - 1) {
                wndclose(sys, depth + 1);
            }
        }
    }

    public static void focusenter(int sys, int depth, int exec) {
        int menu = 0;
        int wnd = 0;
        wnd = sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF;
        menu = getitem(sys, depth, ld32(wnd + _MSYSWND.focus));
        if (menu != 0 && (ldu16(menu + _MENUHDL.flag) & Menubase_h.MENU_GRAY) == 0 && ld32(menu + _MENUHDL.child) != 0) {
            if (depth == 0) {
                wndclose(sys, 1);
                itemdraw(sys, 0, ld32(wnd + _MSYSWND.focus), 1);
                st32(sys + MENUSYS.opened, 1);
            }
            childopn(sys, depth, ld32(wnd + _MSYSWND.focus));
        } else if (exec != 0) {
            if (menu != 0 && ldu16(menu + _MENUHDL.id) != 0) {
                Menubase.menubase_close();
                Fn.V_I(ld32(sys + MENUSYS.cmd)).call(ldu16(menu + _MENUHDL.id));
            }
        } else {
            focusmove(sys, 0, 1);
        }
    }

    public static void menusys_key(int key) {
        int sys = 0;
        int topwnd = 0;
        sys = menusys;
        topwnd = ld32(sys + MENUSYS.depth) - 1;
        if (topwnd == 0) {
            if ((key & Inputmng_h.NP2_KEY_LEFT) != 0) {
                focusmove(sys, 0, -1);
            }
            if ((key & Inputmng_h.NP2_KEY_RIGHT) != 0) {
                focusmove(sys, 0, 1);
            }
            if ((key & Inputmng_h.NP2_KEY_DOWN) != 0) {
                focusenter(sys, 0, 1 == 0 ? 1 : 0);
            }
            if ((key & Inputmng_h.KEY_ENTER) != 0) {
                focusenter(sys, 0, 1 == 1 ? 1 : 0);
            }
        } else {
            if ((key & Inputmng_h.NP2_KEY_UP) != 0) {
                focusmove(sys, topwnd, -1);
            }
            if ((key & Inputmng_h.NP2_KEY_DOWN) != 0) {
                focusmove(sys, topwnd, 1);
            }
            if ((key & Inputmng_h.NP2_KEY_LEFT) != 0) {
                if (topwnd >= 2) {
                    wndclose(sys, topwnd);
                } else {
                    focusmove(sys, 0, -1);
                }
            }
            if ((key & Inputmng_h.NP2_KEY_RIGHT) != 0) {
                focusenter(sys, topwnd, 1 == 0 ? 1 : 0);
            }
            if ((key & Inputmng_h.KEY_ENTER) != 0) {
                focusenter(sys, topwnd, 1 == 1 ? 1 : 0);
            }
        }
        Menubase.menubase_draw(fp_draw, sys);
    }

    public static int _itemsea(int vpItem, int vpArg) {
        if (ldu16(vpItem + _MENUHDL.id) == ldu16(vpArg + ITEMSEA.id)) {
            st32(vpArg + ITEMSEA.ret, vpItem);
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int itemsea(int sys, int id) {
        final int fp = enter(16);
        final int sea = fp + 0;
        st32(sea + ITEMSEA.ret, 0);
        st16(sea + ITEMSEA.id, id);
        Lstarray.listarray_enum(ld32(sys + MENUSYS.res), fp__itemsea, sea);
        return leave(fp + 16, ld32(sea + ITEMSEA.ret));
    }

    public static void menusys_setflag(int id, int flag, int mask) {
        int sys = 0;
        int itm = 0;
        int depth = 0;
        int pos = 0;
        int focus = 0;
        L1: {
            sys = menusys;
            itm = itemsea(sys, id);
            if (itm == 0) {
                break L1;
            }
            flag = flag ^ ldu16(itm + _MENUHDL.flag);
            flag = flag & mask;
            if (flag == 0) {
                break L1;
            }
            st16(itm + _MENUHDL.flag, ldu16(itm + _MENUHDL.flag) ^ flag);
            // リドローが必要？
            depth = 0;
            while (depth < ld32(sys + MENUSYS.depth)) {
                itm = ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.menu);
                pos = 0;
                while (itm != 0) {
                    if (ldu16(itm + _MENUHDL.id) == id) {
                        if ((ldu16(itm + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                            focus = 0;
                            if (ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.focus) == pos) {
                                focus = 2 - ld32(sys + MENUSYS.opened);
                            }
                            itemdraw(sys, depth, pos, focus);
                            Menubase.menubase_draw(fp_draw, sys);
                            break L1;
                        }
                    }
                    pos++;
                    itm = ld32(itm + _MENUHDL.next);
                }
                depth++;
            }
        }
        return;
    }

    public static void menusys_settxt(int id, int arg) {
        int sys = 0;
        int itm = 0;
        int depth = 0;
        int pos = 0;
        int focus = 0;
        L1: {
            sys = menusys;
            itm = itemsea(sys, id);
            if (itm == 0) {
                break L1;
            }
            if (arg != 0) {
                Milstr.milutf8_ncpy(itm + _MENUHDL.string, arg, 32 / 1);
            } else {
                st8(itm + _MENUHDL.string, 0);
            }
            // リドローが必要？ (ToDo: 再オープンすべし)
            depth = 0;
            while (depth < ld32(sys + MENUSYS.depth)) {
                itm = ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.menu);
                pos = 0;
                while (itm != 0) {
                    if (ldu16(itm + _MENUHDL.id) == id) {
                        if ((ldu16(itm + _MENUHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_SEPARATOR)) == 0) {
                            focus = 0;
                            if (ld32(sys + MENUSYS.wnd + depth * _MSYSWND.SIZEOF + _MSYSWND.focus) == pos) {
                                focus = 2 - ld32(sys + MENUSYS.opened);
                            }
                            itemdraw(sys, depth, pos, focus);
                            Menubase.menubase_draw(fp_draw, sys);
                            break L1;
                        }
                    }
                    pos++;
                    itm = ld32(itm + _MENUHDL.next);
                }
                depth++;
            }
        }
        return;
    }

    public static int menusys_msg(int ctrl, int id, int arg) {
        int ret = 0;
        int sys = 0;
        int itm = 0;
        L1: {
            ret = 0;
            sys = menusys;
            itm = itemsea(sys, id);
            if (itm == 0) {
                break L1;
            }
            switch (ctrl) {
            case Menusys_h.SMSG_SETHIDE:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_DISABLE) != 0 ? 1 : 0;
                menusys_setflag(id, arg != 0 ? Menubase_h.MENU_DISABLE : 0, Menubase_h.MENU_DISABLE);
                break;
            case Menusys_h.SMSG_GETHIDE:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_DISABLE) != 0 ? 1 : 0;
                break;
            case Menusys_h.SMSG_SETENABLE:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? 0 : 1;
                menusys_setflag(id, arg != 0 ? 0 : Menubase_h.MENU_GRAY, Menubase_h.MENU_GRAY);
                break;
            case Menusys_h.SMSG_GETENABLE:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? 0 : 1;
                break;
            case Menusys_h.SMSG_SETCHECK:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_CHECKED) != 0 ? 1 : 0;
                menusys_setflag(id, arg != 0 ? Menubase_h.MENU_CHECKED : 0, Menubase_h.MENU_CHECKED);
                break;
            case Menusys_h.SMSG_GETCHECK:
                ret = (ldu16(itm + _MENUHDL.flag) & Menubase_h.MENU_CHECKED) != 0 ? 1 : 0;
                break;
            case Menusys_h.SMSG_SETTEXT:
                menusys_settxt(id, arg);
                break;
            }
        }
        return ret;
    }

    public static void menusys_setstyle(int style) {
        st16(menusys + MENUSYS.style, style);
    }
}
