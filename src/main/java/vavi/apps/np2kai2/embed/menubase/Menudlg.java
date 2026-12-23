// ported from np2kai: embed/menubase/menudlg.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Rect;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.Vramhdl;
import vavi.apps.np2kai2.embed.Vrammix;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.struct.DLGLIST;
import vavi.apps.np2kai2.struct.DLGSLD;
import vavi.apps.np2kai2.struct.DLGTAB;
import vavi.apps.np2kai2.struct.DLGTEXT;
import vavi.apps.np2kai2.struct.DLGVRAM;
import vavi.apps.np2kai2.struct.ITEMEXPRM;
import vavi.apps.np2kai2.struct.MDCB1;
import vavi.apps.np2kai2.struct.MDCB2;
import vavi.apps.np2kai2.struct.MDCB3;
import vavi.apps.np2kai2.struct.MDCB4;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.struct.MENURES2;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct.RECT_U;
import vavi.apps.np2kai2.struct._DLGHDL;
import vavi.apps.np2kai2.struct._DLGHDL_anon;
import vavi.apps.np2kai2.struct._DLGPRM;
import vavi.apps.np2kai2.struct._MENUDLG;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menudlg.c
 */
@SuppressWarnings("unused")
public final class Menudlg {

    private Menudlg() {}

    public static final int DLCUR_OUT = -1;
    public static final int DLCUR_INLIST = 0;
    public static final int DLCUR_UP = 1;
    public static final int DLCUR_INBAR = 2;
    public static final int DLCUR_DOWN = 3;
    public static final int DLCUR_PGUP = 4;
    public static final int DLCUR_PGDN = 5;
    public static final int DLCUR_INCUR = 6;

    public static final int menudlg = alloc(_MENUDLG.SIZEOF, 4);
    public static final int dlgcre = alloc(60, 4);
    public static final int dlgpaint = alloc(60, 4);
    public static final int dlgsetval = alloc(32, 4);
    public static final int dlgclick = alloc(32, 4);
    public static final int dlgmov = alloc(20, 4);
    public static final int dlgrel = alloc(20, 4);

    public static final int fp__cre = fn((Fn.I_III) Menudlg::_cre);
    public static final int fp__cre_settext = fn((Fn.I_III) Menudlg::_cre_settext);
    public static final int fp__moverel = fn((Fn.V_III) Menudlg::_moverel);
    public static final int fp__setval = fn((Fn.V_III) Menudlg::_setval);
    public static final int fp_dc_cb = fn((Fn.I_II) Menudlg::dc_cb);
    public static final int fp_dc_cb2 = fn((Fn.I_II) Menudlg::dc_cb2);
    public static final int fp_defproc = fn((Fn.I_III) Menudlg::defproc);
    public static final int fp_delicon = fn((Fn.I_II) Menudlg::delicon);
    public static final int fp_dlgbase_create = fn((Fn.I_III) Menudlg::dlgbase_create);
    public static final int fp_dlgbase_move = fn((Fn.V_IIIII) Menudlg::dlgbase_move);
    public static final int fp_dlgbase_onclick = fn((Fn.V_IIII) Menudlg::dlgbase_onclick);
    public static final int fp_dlgbase_paint = fn((Fn.V_II) Menudlg::dlgbase_paint);
    public static final int fp_dlgbox_paint = fn((Fn.V_II) Menudlg::dlgbox_paint);
    public static final int fp_dlgbtn_move = fn((Fn.V_IIIII) Menudlg::dlgbtn_move);
    public static final int fp_dlgbtn_onclick = fn((Fn.V_IIII) Menudlg::dlgbtn_onclick);
    public static final int fp_dlgbtn_paint = fn((Fn.V_II) Menudlg::dlgbtn_paint);
    public static final int fp_dlgbtn_rel = fn((Fn.V_III) Menudlg::dlgbtn_rel);
    public static final int fp_dlgcheck_onclick = fn((Fn.V_IIII) Menudlg::dlgcheck_onclick);
    public static final int fp_dlgcheck_paint = fn((Fn.V_II) Menudlg::dlgcheck_paint);
    public static final int fp_dlgcheck_setval = fn((Fn.V_III) Menudlg::dlgcheck_setval);
    public static final int fp_dlgclose_move = fn((Fn.V_IIIII) Menudlg::dlgclose_move);
    public static final int fp_dlgclose_onclick = fn((Fn.V_IIII) Menudlg::dlgclose_onclick);
    public static final int fp_dlgclose_paint = fn((Fn.V_II) Menudlg::dlgclose_paint);
    public static final int fp_dlgclose_rel = fn((Fn.V_III) Menudlg::dlgclose_rel);
    public static final int fp_dlgedit_paint = fn((Fn.V_II) Menudlg::dlgedit_paint);
    public static final int fp_dlgframe_paint = fn((Fn.V_II) Menudlg::dlgframe_paint);
    public static final int fp_dlgicon_create = fn((Fn.I_III) Menudlg::dlgicon_create);
    public static final int fp_dlgicon_paint = fn((Fn.V_II) Menudlg::dlgicon_paint);
    public static final int fp_dlgline_paint = fn((Fn.V_II) Menudlg::dlgline_paint);
    public static final int fp_dlglist_create = fn((Fn.I_III) Menudlg::dlglist_create);
    public static final int fp_dlglist_move = fn((Fn.V_IIIII) Menudlg::dlglist_move);
    public static final int fp_dlglist_onclick = fn((Fn.V_IIII) Menudlg::dlglist_onclick);
    public static final int fp_dlglist_paint = fn((Fn.V_II) Menudlg::dlglist_paint);
    public static final int fp_dlglist_rel = fn((Fn.V_III) Menudlg::dlglist_rel);
    public static final int fp_dlglist_setval = fn((Fn.V_III) Menudlg::dlglist_setval);
    public static final int fp_dlgradio_onclick = fn((Fn.V_IIII) Menudlg::dlgradio_onclick);
    public static final int fp_dlgradio_paint = fn((Fn.V_II) Menudlg::dlgradio_paint);
    public static final int fp_dlgradio_setval = fn((Fn.V_III) Menudlg::dlgradio_setval);
    public static final int fp_dlgslider_create = fn((Fn.I_III) Menudlg::dlgslider_create);
    public static final int fp_dlgslider_move = fn((Fn.V_IIIII) Menudlg::dlgslider_move);
    public static final int fp_dlgslider_onclick = fn((Fn.V_IIII) Menudlg::dlgslider_onclick);
    public static final int fp_dlgslider_paint = fn((Fn.V_II) Menudlg::dlgslider_paint);
    public static final int fp_dlgslider_rel = fn((Fn.V_III) Menudlg::dlgslider_rel);
    public static final int fp_dlgslider_setval = fn((Fn.V_III) Menudlg::dlgslider_setval);
    public static final int fp_dlgtablist_create = fn((Fn.I_III) Menudlg::dlgtablist_create);
    public static final int fp_dlgtablist_onclick = fn((Fn.V_IIII) Menudlg::dlgtablist_onclick);
    public static final int fp_dlgtablist_paint = fn((Fn.V_II) Menudlg::dlgtablist_paint);
    public static final int fp_dlgtablist_setval = fn((Fn.V_III) Menudlg::dlgtablist_setval);
    public static final int fp_dlgtext_paint = fn((Fn.V_II) Menudlg::dlgtext_paint);
    public static final int fp_dlgvram_create = fn((Fn.I_III) Menudlg::dlgvram_create);
    public static final int fp_dlgvram_paint = fn((Fn.V_II) Menudlg::dlgvram_paint);
    public static final int fp_draw = fn((Fn.V_III) Menudlg::draw);
    public static final int fp_drsv_cb = fn((Fn.I_II) Menudlg::drsv_cb);
    public static final int fp_dsbyid = fn((Fn.I_II) Menudlg::dsbyid);
    public static final int fp_getcenter = fn((Fn.V_III) Menudlg::getcenter);
    public static final int fp_getleft = fn((Fn.V_III) Menudlg::getleft);
    public static final int fp_getright = fn((Fn.V_III) Menudlg::getright);
    public static final int fp_hps_cb = fn((Fn.I_II) Menudlg::hps_cb);
    public static final int fp_mddph_cb = fn((Fn.I_II) Menudlg::mddph_cb);
    public static final int fp_mdds_cb = fn((Fn.I_II) Menudlg::mdds_cb);
    public static final int fp_seaprmempty = fn((Fn.I_II) Menudlg::seaprmempty);

    /** initial values of the static data */
    public static void init_() {
        init32(dlgcre, fp_dlgbase_create, fp__cre, fp__cre_settext, fp_dlglist_create, fp_dlgslider_create, fp_dlgtablist_create, fp__cre_settext, fp__cre_settext, fp__cre_settext, fp__cre_settext, fp__cre_settext, fp_dlgicon_create, fp_dlgvram_create, fp__cre, fp__cre);
        init32(dlgpaint, fp_dlgbase_paint, fp_dlgclose_paint, fp_dlgbtn_paint, fp_dlglist_paint, fp_dlgslider_paint, fp_dlgtablist_paint, fp_dlgradio_paint, fp_dlgcheck_paint, fp_dlgframe_paint, fp_dlgedit_paint, fp_dlgtext_paint, fp_dlgicon_paint, fp_dlgvram_paint, fp_dlgline_paint, fp_dlgbox_paint);
        init32(dlgsetval, fp__setval, fp__setval, fp__setval, fp_dlglist_setval, fp_dlgslider_setval, fp_dlgtablist_setval, fp_dlgradio_setval, fp_dlgcheck_setval);
        init32(dlgclick, fp_dlgbase_onclick, fp_dlgclose_onclick, fp_dlgbtn_onclick, fp_dlglist_onclick, fp_dlgslider_onclick, fp_dlgtablist_onclick, fp_dlgradio_onclick, fp_dlgcheck_onclick);
        init32(dlgmov, fp_dlgbase_move, fp_dlgclose_move, fp_dlgbtn_move, fp_dlglist_move, fp_dlgslider_move);
        init32(dlgrel, fp__moverel, fp_dlgclose_rel, fp_dlgbtn_rel, fp_dlglist_rel, fp_dlgslider_rel);
    }

    public static int seaprmempty(int vpItem, int vpArg) {
        if (ld32(vpItem + _DLGPRM.next) == -1) {
            Menuicon.menuicon_unlock(ld32(vpItem + _DLGPRM.icon));
            st32(vpItem + _DLGPRM.icon, 0);
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int resappend(int dlg, int str) {
        int prm = 0;
        prm = Lstarray.listarray_enum(ld32(dlg + _MENUDLG.res), fp_seaprmempty, 0);
        if (prm == 0) {
            prm = Lstarray.listarray_append(ld32(dlg + _MENUDLG.res), 0);
        }
        if (prm != 0) {
            st32(prm + _DLGPRM.next, 0);
            st16(prm + _DLGPRM.width, 0);
            st16(prm + _DLGPRM.num, 0);
            st32(prm + _DLGPRM.icon, 0);
            st8(prm + _DLGPRM.str, 0);
            if (str != 0) {
                Milstr.milutf8_ncpy(prm + _DLGPRM.str, str, 96 / 1);
            }
        }
        return prm;
    }

    public static void resattachicon(int dlg, int prm, int icon, int width, int height) {
        if (prm != 0) {
            Menuicon.menuicon_unlock(ld32(prm + _DLGPRM.icon));
            st16(prm + _DLGPRM.num, icon);
            st32(prm + _DLGPRM.icon, Menuicon.menuicon_lock(icon, width, height, ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.bpp)));
        }
    }

    public static int ressea(int hdl, int pos) {
        int prm = 0;
        if (pos >= 0) {
            prm = ld32(hdl + _DLGHDL.prm);
            while (prm != 0) {
                if (pos == 0) {
                    return prm;
                }
                pos--;
                prm = ld32(prm + _DLGPRM.next);
            }
        }
        return 0;
    }

    public static int dsbyid(int vpItem, int vpArg) {
        if (ldu16(vpItem + _DLGHDL.id) == (vpArg & 0xffff)) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int dlghdlsea(int dlg, int id) {
        return Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_dsbyid, id);
    }

    public static int gettextsz(int hdl, int sz) {
        int prm = 0;
        L1: {
            prm = ld32(hdl + _DLGHDL.prm);
            if (prm == 0) {
                break L1;
            }
            copy(sz, hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt, POINT_T.SIZEOF);
            if (ld32(prm + _DLGPRM.icon) != 0) {
                if (ld32(sz + POINT_T.x) != 0) {
                    st32(sz + POINT_T.x, ld32(sz + POINT_T.x) + 2);
                }
                st32(sz + POINT_T.x, ld32(sz + POINT_T.x) + ld32(sz + POINT_T.y));
            }
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void getleft(int pt, int rect, int sz) {
        st32(pt + POINT_T.x, ld32(rect + RECT_T.left));
        st32(pt + POINT_T.y, ld32(rect + RECT_T.top));
    }

    public static void getcenter(int pt, int rect, int sz) {
        st32(pt + POINT_T.x, ld32(rect + RECT_T.left));
        st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + (ld32(rect + RECT_T.right) - ld32(rect + RECT_T.left) - ld32(sz + POINT_T.x) >> 1));
        st32(pt + POINT_T.y, ld32(rect + RECT_T.top));
    }

    public static void getright(int pt, int rect, int sz) {
        st32(pt + POINT_T.x, ld32(rect + RECT_T.right) - ld32(sz + POINT_T.x) - Menudeco_inc.MENU_DSTEXT);
        st32(pt + POINT_T.y, ld32(rect + RECT_T.top));
    }

    public static void getmid(int pt, int rect, int sz) {
        st32(pt + POINT_T.x, ld32(rect + RECT_T.left));
        st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + (ld32(rect + RECT_T.right) - ld32(rect + RECT_T.left) - ld32(sz + POINT_T.x) >> 1));
        st32(pt + POINT_T.y, ld32(rect + RECT_T.top));
        st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + (ld32(rect + RECT_T.bottom) - ld32(rect + RECT_T.top) - ld32(sz + POINT_T.y) >> 1));
    }

    public static int _cre_settext(int dlg, int hdl, int arg) {
        int str = 0;
        str = arg;
        if (str == 0) {
            str = Strres.str_null;
        }
        st32(hdl + _DLGHDL.prm, resappend(dlg, str));
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font, ld32(dlg + _MENUDLG.font));
        Fontmng.fontmng_getsize(ld32(dlg + _MENUDLG.font), str, hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt);
        return Common_h.SUCCESS;
    }

    public static void dlg_text(int dlg, int hdl, int pt, int rect) {
        final int fp = enter(16);
        int icon = 0;
        int string = 0;
        int color = 0;
        final int fp_ = fp + 0;
        final int p = fp + 8;
        if (ld32(hdl + _DLGHDL.prm) == 0) {
            leave(fp + 16);
            return;
        }
        copy(fp_, pt, POINT_T.SIZEOF);
        icon = ld32(ld32(hdl + _DLGHDL.prm) + _DLGPRM.icon);
        if (icon != 0) {
            if (ld32(icon + _VRAMHDL.alpha) != 0) {
                Vrammix.vramcpy_cpyex(ld32(dlg + _MENUDLG.vram), fp_, icon, 0);
            } else {
                Vrammix.vramcpy_cpy(ld32(dlg + _MENUDLG.vram), fp_, icon, 0);
            }
            st32(fp_ + POINT_T.x, ld32(fp_ + POINT_T.x) + ld32(icon + _VRAMHDL.width));
            st32(fp_ + POINT_T.x, ld32(fp_ + POINT_T.x) + 2);
        }
        string = ld32(hdl + _DLGHDL.prm) + _DLGPRM.str;
        if (string != 0) {
            if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) == 0) {
                color = Menuvram_h.MVC_TEXT;
            } else {
                st32(p + POINT_T.x, ld32(fp_ + POINT_T.x) + Menudeco_inc.MENU_DSTEXT);
                st32(p + POINT_T.y, ld32(fp_ + POINT_T.y) + Menudeco_inc.MENU_DSTEXT);
                Vrammix.vrammix_text(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font), string, ld32(Menuvram.menucolor + 36), p, rect);
                color = Menuvram_h.MVC_GRAYTEXT1;
            }
            Vrammix.vrammix_text(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font), string, ld32(Menuvram.menucolor + color * 4), fp_, rect);
        }
        leave(fp + 16);
    }

    /**
     * ---- base
     */
    public static int dlgbase_create(int dlg, int hdl, int arg) {
        final int fp = enter(16);
        final int rct = fp + 0;
        L1: {
            st32(rct + RECT_T.right, ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left) - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER) * 2);
            st32(hdl + _DLGHDL.vram, Vramhdl.vram_create(ld32(rct + RECT_T.right), Menudeco_inc.MENUDLG_CYCAPTION, 1 == 0 ? 1 : 0, ld32(Menubase.menubase + MENUBASE.bpp)));
            if (ld32(hdl + _DLGHDL.vram) == 0) {
                break L1;
            }
            st32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.posx, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
            st32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.posy, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
            st32(rct + RECT_T.left, 0);
            st32(rct + RECT_T.top, 0);
            st32(rct + RECT_T.bottom, Menudeco_inc.MENUDLG_CYCAPTION);
            Menuvram.menuvram_caption(ld32(hdl + _DLGHDL.vram), rct, Menuicon_h.MICON_NULL, arg);
            leave(fp + 16);
            return Common_h.SUCCESS;
        }
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static void dlgbase_paint(int dlg, int hdl) {
        int title = 0;
        title = 0;
        if (ld32(hdl + _DLGHDL.prm) != 0) {
            title = ld32(hdl + _DLGHDL.prm) + _DLGPRM.str;
        }
        Menuvram.menuvram_base(ld32(dlg + _MENUDLG.vram));
        Vrammix.vrammix_cpy(ld32(dlg + _MENUDLG.vram), 0, ld32(hdl + _DLGHDL.vram), 0);
        Menubase.menubase_setrect(ld32(dlg + _MENUDLG.vram), 0);
    }

    public static void dlgbase_onclick(int dlg, int hdl, int x, int y) {
        final int fp = enter(16);
        final int rct = fp + 0;
        Vramhdl.vram_getrect(ld32(hdl + _DLGHDL.vram), rct);
        st32(dlg + _MENUDLG.dragflg, Rect.rect_in(rct, x, y));
        st32(dlg + _MENUDLG.lastx, x);
        st32(dlg + _MENUDLG.lasty, y);
        leave(fp + 16);
    }

    public static void dlgbase_move(int dlg, int hdl, int x, int y, int focus) {
        if (ld32(dlg + _MENUDLG.dragflg) != 0) {
            x -= ld32(dlg + _MENUDLG.lastx);
            y -= ld32(dlg + _MENUDLG.lasty);
            if (x != 0 || y != 0) {
                Menubase.menubase_clrrect(ld32(dlg + _MENUDLG.vram));
                st32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posx, ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posx) + x);
                st32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posy, ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posy) + y);
                Menubase.menubase_setrect(ld32(dlg + _MENUDLG.vram), 0);
            }
        }
    }

    /**
     * ---- close
     */
    public static void dlgclose_paint(int dlg, int hdl) {
        Menuvram.menuvram_closebtn(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(hdl + _DLGHDL.val) != 0 ? 1 : 0);
    }

    public static void dlgclose_onclick(int dlg, int hdl, int x, int y) {
        st32(hdl + _DLGHDL.val, 1);
        drawctrls(dlg, hdl);
    }

    public static void dlgclose_move(int dlg, int hdl, int x, int y, int focus) {
        if (ld32(hdl + _DLGHDL.val) != focus) {
            st32(hdl + _DLGHDL.val, focus);
            drawctrls(dlg, hdl);
        }
    }

    public static void dlgclose_rel(int dlg, int hdl, int focus) {
        if (focus != 0) {
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_CLOSE, 0, 0);
        }
    }

    /**
     * ---- button
     */
    public static void dlgbtn_paint(int dlg, int hdl) {
        final int fp = enter(16);
        final int sz = fp + 0;
        final int pt = fp + 8;
        int c = 0;
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(Menuvram.menucolor + 40));
        if (ld32(hdl + _DLGHDL.val) == 0) {
            c = Menuvram_h.MVC_HILIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_LIGHT << 8 | Menuvram_h.MVC_SHADOW << 12;
        } else {
            c = Menuvram_h.MVC_DARK | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_SHADOW << 8 | Menuvram_h.MVC_SHADOW << 12;
        }
        Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, c);
        if (gettextsz(hdl, sz) == Common_h.SUCCESS) {
            getmid(pt, hdl + _DLGHDL.rect, sz);
            if (ld32(hdl + _DLGHDL.val) != 0) {
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_DSTEXT);
                st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_DSTEXT);
            }
            dlg_text(dlg, hdl, pt, hdl + _DLGHDL.rect);
        }
        leave(fp + 16);
    }

    public static void dlgbtn_onclick(int dlg, int hdl, int x, int y) {
        st32(hdl + _DLGHDL.val, 1);
        drawctrls(dlg, hdl);
    }

    public static void dlgbtn_move(int dlg, int hdl, int x, int y, int focus) {
        if (ld32(hdl + _DLGHDL.val) != focus) {
            st32(hdl + _DLGHDL.val, focus);
            drawctrls(dlg, hdl);
        }
    }

    public static void dlgbtn_rel(int dlg, int hdl, int focus) {
        if (ld32(hdl + _DLGHDL.val) != 0) {
            st32(hdl + _DLGHDL.val, 0);
            drawctrls(dlg, hdl);
        }
        if (focus != 0) {
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
        }
    }

    /**
     * ---- list
     */
    public static int dlglist_setfont(int hdl, int font) {
        final int fp = enter(16);
        // 後でスクロールバーの調整をすべし
        int ret = 0;
        final int pt = fp + 0;
        ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.font);
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.font, font);
        Fontmng.fontmng_getsize(font, Menures.mstr_fontcheck, pt);
        if (ld32(pt + POINT_T.y) <= 0 || ld32(pt + POINT_T.y) >= 65536) {
            st32(pt + POINT_T.y, 16);
        }
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize, (short) ld32(pt + POINT_T.y));
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax, (short) (ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) / ld32(pt + POINT_T.y)));
        leave(fp + 16);
        return ret;
    }

    public static void dlglist_reset(int dlg, int hdl) {
        int dp = 0;
        int next = 0;
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), 0, 0xffffff);
        dp = ld32(hdl + _DLGHDL.prm);
        while (dp != 0) {
            next = ld32(dp + _DLGPRM.next);
            st32(dp + _DLGPRM.next, -1);
            dp = next;
        }
        st32(hdl + _DLGHDL.prm, 0);
        st32(hdl + _DLGHDL.prmcnt, 0);
        st32(hdl + _DLGHDL.val, -1);
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar, 0);
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos, 0);
    }

    public static int dlglist_create(int dlg, int hdl, int arg) {
        int width = 0;
        int height = 0;
        L1: {
            width = ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left) - Menudeco_inc.MENU_LINE * 4;
            height = ld32(hdl + _DLGHDL.rect + RECT_T.bottom) - ld32(hdl + _DLGHDL.rect + RECT_T.top) - Menudeco_inc.MENU_LINE * 4;
            st32(hdl + _DLGHDL.vram, Vramhdl.vram_create(width, height, 1 == 0 ? 1 : 0, ld32(Menubase.menubase + MENUBASE.bpp)));
            if (ld32(hdl + _DLGHDL.vram) == 0) {
                break L1;
            }
            st32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.posx, ld32(hdl + _DLGHDL.rect + RECT_T.left) + Menudeco_inc.MENU_LINE * 2);
            st32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.posy, ld32(hdl + _DLGHDL.rect + RECT_T.top) + Menudeco_inc.MENU_LINE * 2);
            dlglist_setfont(hdl, ld32(dlg + _MENUDLG.font));
            dlglist_reset(dlg, hdl);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void dlglist_paint(int dlg, int hdl) {
        Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_DARK << 8 | Menuvram_h.MVC_LIGHT << 12);
        Vrammix.vrammix_cpy(ld32(dlg + _MENUDLG.vram), 0, ld32(hdl + _DLGHDL.vram), 0);
    }

    public static void dlglist_drawitem(int hdl, int prm, int focus, int pt, int rct) {
        final int fp = enter(16);
        int icon = 0;
        final int fp_ = fp + 0;
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), rct, ld32(Menuvram.menucolor + (focus != 0 ? Menuvram_h.MVC_CURBACK : Menuvram_h.MVC_HILIGHT) * 4));
        st32(fp_ + POINT_T.x, ld32(pt + POINT_T.x));
        st32(fp_ + POINT_T.y, ld32(pt + POINT_T.y));
        icon = ld32(prm + _DLGPRM.icon);
        if (icon != 0) {
            if (ld32(icon + _VRAMHDL.alpha) != 0) {
                Vrammix.vramcpy_cpyex(ld32(hdl + _DLGHDL.vram), fp_, icon, 0);
            } else {
                Vrammix.vramcpy_cpy(ld32(hdl + _DLGHDL.vram), fp_, icon, 0);
            }
            st32(fp_ + POINT_T.x, ld32(fp_ + POINT_T.x) + ld32(icon + _VRAMHDL.width));
            st32(fp_ + POINT_T.x, ld32(fp_ + POINT_T.x) + 2);
        }
        Vrammix.vrammix_text(ld32(hdl + _DLGHDL.vram), ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.font), prm + _DLGPRM.str, ld32(Menuvram.menucolor + (focus != 0 ? Menuvram_h.MVC_CURTEXT : Menuvram_h.MVC_TEXT) * 4), fp_, rct);
        leave(fp + 16);
    }

    public static int dlglist_drawsub(int hdl, int pos, int focus) {
        final int fp = enter(32);
        int prm = 0;
        final int pt = fp + 0;
        final int rct = fp + 8;
        prm = ressea(hdl, pos);
        if (prm == 0) {
            return leave(fp + 32, 1 == 0 ? 1 : 0);
        }
        pos -= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos);
        if (pos < 0) {
            return leave(fp + 32, 1 == 0 ? 1 : 0);
        }
        st32(pt + POINT_T.x, 0);
        st32(pt + POINT_T.y, pos * lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
        if (ld32(pt + POINT_T.y) >= ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height)) {
            return leave(fp + 32, 1 == 0 ? 1 : 0);
        }
        st32(rct + RECT_T.left, 0);
        st32(rct + RECT_T.top, ld32(pt + POINT_T.y));
        st32(rct + RECT_T.right, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width));
        if (ld32(hdl + _DLGHDL.prmcnt) > lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax)) {
            st32(rct + RECT_T.right, ld32(rct + RECT_T.right) - Menudeco_inc.MENUDLG_CXVSCR);
        }
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
        dlglist_drawitem(hdl, prm, focus, pt, rct);
        return leave(fp + 32, 1 == 1 ? 1 : 0);
    }

    public static void dlglist_setbtn(int hdl, int flg) {
        final int fp = enter(32);
        final int rct = fp + 0;
        final int pt = fp + 16;
        int mvc4 = 0;
        int res = 0;
        res = Menures.menures_scrbtn;
        st32(rct + RECT_T.right, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width));
        st32(rct + RECT_T.left, ld32(rct + RECT_T.right) - Menudeco_inc.MENUDLG_CXVSCR);
        if ((flg & 2) == 0) {
            st32(rct + RECT_T.top, 0);
        } else {
            st32(rct + RECT_T.top, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR);
            if (ld32(rct + RECT_T.top) < Menudeco_inc.MENUDLG_CYVSCR) {
                st32(rct + RECT_T.top, Menudeco_inc.MENUDLG_CYVSCR);
            }
            res += MENURES2.SIZEOF;
        }
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + Menudeco_inc.MENUDLG_CYVSCR);
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), rct, ld32(Menuvram.menucolor + 40));
        if ((flg & 1) != 0) {
            mvc4 = Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_SHADOW << 4 | Menuvram_h.MVC_LIGHT << 8 | Menuvram_h.MVC_LIGHT << 12;
        } else {
            mvc4 = Menuvram_h.MVC_LIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12;
        }
        Menuvram.menuvram_box2(ld32(hdl + _DLGHDL.vram), rct, mvc4);
        st32(pt + POINT_T.x, ld32(rct + RECT_T.left) + Menudeco_inc.MENU_LINE * 2);
        st32(pt + POINT_T.y, ld32(rct + RECT_T.top) + Menudeco_inc.MENU_LINE * 2);
        if ((flg & 1) != 0) {
            st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_DSTEXT);
            st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_DSTEXT);
        }
        Menuvram.menuvram_res3put(ld32(hdl + _DLGHDL.vram), res, pt, Menuvram_h.MVC_TEXT);
        leave(fp + 32);
    }

    public static void dlglist_drawall(int hdl) {
        final int fp = enter(32);
        int prm = 0;
        final int pt = fp + 0;
        final int rct = fp + 8;
        int pos = 0;
        st32(rct + RECT_T.left, 0);
        st32(rct + RECT_T.top, 0 - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos) * lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
        st32(rct + RECT_T.right, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width));
        if (ld32(hdl + _DLGHDL.prmcnt) > lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax)) {
            st32(rct + RECT_T.right, ld32(rct + RECT_T.right) - Menudeco_inc.MENUDLG_CXVSCR);
        }
        prm = ld32(hdl + _DLGHDL.prm);
        pos = 0;
        while (prm != 0) {
            if (ld32(rct + RECT_T.top) >= ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height)) {
                break;
            }
            if (ld32(rct + RECT_T.top) >= 0) {
                st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
                st32(pt + POINT_T.x, 0);
                st32(pt + POINT_T.y, ld32(rct + RECT_T.top));
                dlglist_drawitem(hdl, prm, pos == ld32(hdl + _DLGHDL.val) ? 1 : 0, pt, rct);
            }
            prm = ld32(prm + _DLGPRM.next);
            pos++;
            st32(rct + RECT_T.top, ld32(rct + RECT_T.top) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
        }
        st32(rct + RECT_T.bottom, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height));
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), rct, ld32(Menuvram.menucolor + 4));
        leave(fp + 32);
    }

    public static int dlglist_barpos(int hdl) {
        int ret = 0;
        ret = ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR * 2;
        ret -= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar);
        ret *= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos);
        ret /= ld32(hdl + _DLGHDL.prmcnt) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax);
        return ret;
    }

    public static void dlglist_drawbar(int hdl) {
        final int fp = enter(16);
        final int rct = fp + 0;
        st32(rct + RECT_T.right, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width));
        st32(rct + RECT_T.left, ld32(rct + RECT_T.right) - Menudeco_inc.MENUDLG_CXVSCR);
        st32(rct + RECT_T.top, Menudeco_inc.MENUDLG_CYVSCR);
        st32(rct + RECT_T.bottom, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR);
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), rct, ld32(Menuvram.menucolor + 20));
        st32(rct + RECT_T.top, ld32(rct + RECT_T.top) + dlglist_barpos(hdl));
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar));
        Vramhdl.vram_filldat(ld32(hdl + _DLGHDL.vram), rct, ld32(Menuvram.menucolor + 40));
        Menuvram.menuvram_box2(ld32(hdl + _DLGHDL.vram), rct, Menuvram_h.MVC_LIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12);
        leave(fp + 16);
    }

    public static int dlglist_append(int dlg, int hdl, int arg) {
        int r = 0;
        int sto = 0;
        int barsize = 0;
        r = 1 == 0 ? 1 : 0;
        sto = hdl + _DLGHDL.prm;
        while (ld32(sto) != 0) {
            sto = ld32(sto) + _DLGPRM.next;
        }
        st32(sto, resappend(dlg, arg));
        if (ld32(sto) != 0) {
            r = dlglist_drawsub(hdl, ld32(hdl + _DLGHDL.prmcnt), 1 == 0 ? 1 : 0);
            st32(hdl + _DLGHDL.prmcnt, ld32(hdl + _DLGHDL.prmcnt) + 1);
            if (ld32(hdl + _DLGHDL.prmcnt) > lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax)) {
                barsize = ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR * 2;
                if (barsize >= 8) {
                    barsize *= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax);
                    barsize /= ld32(hdl + _DLGHDL.prmcnt);
                    barsize = barsize > 6 ? barsize : 6;
                    if (lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar) == 0) {
                        dlglist_drawall(hdl);
                        dlglist_setbtn(hdl, 0);
                        dlglist_setbtn(hdl, 2);
                    }
                    st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar, (short) barsize);
                    dlglist_drawbar(hdl);
                }
            }
        }
        return r;
    }

    public static int dlglist_setex(int dlg, int hdl, int arg) {
        int dp = 0;
        int cnt = 0;
        if (arg == 0 || ldu16(arg + ITEMEXPRM.pos) >= ld32(hdl + _DLGHDL.prmcnt)) {
            return 1 == 0 ? 1 : 0;
        }
        cnt = ldu16(arg + ITEMEXPRM.pos);
        dp = ld32(hdl + _DLGHDL.prm);
        while (cnt != 0 && dp != 0) {
            cnt--;
            dp = ld32(dp + _DLGPRM.next);
        }
        if (dp == 0) {
            return 1 == 0 ? 1 : 0;
        }
        resattachicon(dlg, dp, ldu16(arg + ITEMEXPRM.icon), lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize), lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize));
        Milstr.milutf8_ncpy(dp + _DLGPRM.str, ld32(arg + ITEMEXPRM.str), 96 / 1);
        return dlglist_drawsub(hdl, ldu16(arg + ITEMEXPRM.pos), ldu16(arg + ITEMEXPRM.pos) == ld32(hdl + _DLGHDL.val) ? 1 : 0);
    }

    public static int dlglist_getpos(int hdl, int y) {
        int val = 0;
        val = y / lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.fontsize) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos);
        if (Integer.compareUnsigned(val, ld32(hdl + _DLGHDL.prmcnt)) < 0) {
            return val;
        } else {
            return -1;
        }
    }

    public static int dlglist_getpc(int hdl, int x, int y) {
        L1: {
            if (Integer.compareUnsigned(x, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width)) >= 0) {
                break L1;
            }
            if (Integer.compareUnsigned(y, ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height)) >= 0) {
                break L1;
            }
            if (ld32(hdl + _DLGHDL.prmcnt) < lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax) || x < ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.width) - Menudeco_inc.MENUDLG_CXVSCR) {
                return DLCUR_INLIST;
            } else if (y < Menudeco_inc.MENUDLG_CYVSCR) {
                return DLCUR_UP;
            } else if (y >= ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR) {
                return DLCUR_DOWN;
            }
            y -= Menudeco_inc.MENUDLG_CYVSCR;
            y -= dlglist_barpos(hdl);
            if (y < 0) {
                return DLCUR_PGUP;
            } else if (y < lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar)) {
                return DLCUR_INBAR;
            } else {
                return DLCUR_PGDN;
            }
        }
        return DLCUR_OUT;
    }

    public static void dlglist_setval(int dlg, int hdl, int val) {
        int r = 0;
        if (Integer.compareUnsigned(val, ld32(hdl + _DLGHDL.prmcnt)) >= 0) {
            val = -1;
        }
        if (val != ld32(hdl + _DLGHDL.val)) {
            r = dlglist_drawsub(hdl, ld32(hdl + _DLGHDL.val), 1 == 0 ? 1 : 0);
            r = r | dlglist_drawsub(hdl, val, 1 == 1 ? 1 : 0);
            st32(hdl + _DLGHDL.val, val);
            if (r != 0) {
                drawctrls(dlg, hdl);
            }
        }
    }

    public static void dlglist_setbasepos(int dlg, int hdl, int pos) {
        int displimit = 0;
        if (pos < 0) {
            pos = 0;
        } else {
            displimit = ld32(hdl + _DLGHDL.prmcnt) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax);
            if (displimit < 0) {
                displimit = 0;
            }
            if (pos > displimit) {
                pos = displimit;
            }
        }
        if (lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos) != pos) {
            st16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos, (short) pos);
            dlglist_drawall(hdl);
            dlglist_drawbar(hdl);
        }
    }

    public static void dlglist_onclick(int dlg, int hdl, int x, int y) {
        int flg = 0;
        int val = 0;
        x -= Menudeco_inc.MENU_LINE * 2;
        y -= Menudeco_inc.MENU_LINE * 2;
        flg = dlglist_getpc(hdl, x, y);
        st32(dlg + _MENUDLG.dragflg, flg);
        switch (flg) {
        case DLCUR_INLIST:
            val = dlglist_getpos(hdl, y);
            if (val == ld32(hdl + _DLGHDL.val) && val != -1) {
                st32(dlg + _MENUDLG.dragflg, DLCUR_INCUR);
            }
            dlglist_setval(dlg, hdl, val);
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
            break;
        case 1:
        case 3:
            dlglist_setbtn(hdl, flg);
            dlglist_setbasepos(dlg, hdl, lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos) + flg - 2);
            drawctrls(dlg, hdl);
            break;
        case DLCUR_INBAR:
            y -= Menudeco_inc.MENUDLG_CYVSCR;
            y -= dlglist_barpos(hdl);
            if (Integer.compareUnsigned(y, lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar)) < 0) {
                st32(dlg + _MENUDLG.lasty, y);
            } else {
                st32(dlg + _MENUDLG.lasty, -1);
            }
            break;
        case DLCUR_PGUP:
            dlglist_setbasepos(dlg, hdl, lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax));
            drawctrls(dlg, hdl);
            break;
        case DLCUR_PGDN:
            dlglist_setbasepos(dlg, hdl, lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos) + lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax));
            drawctrls(dlg, hdl);
            break;
        }
    }

    public static void dlglist_move(int dlg, int hdl, int x, int y, int focus) {
        int flg = 0;
        int val = 0;
        int height = 0;
        x -= Menudeco_inc.MENU_LINE * 2;
        y -= Menudeco_inc.MENU_LINE * 2;
        flg = dlglist_getpc(hdl, x, y);
        switch (ld32(dlg + _MENUDLG.dragflg)) {
        case DLCUR_INLIST:
        case DLCUR_INCUR:
            if (flg == DLCUR_INLIST) {
                val = dlglist_getpos(hdl, y);
                if (val != ld32(hdl + _DLGHDL.val)) {
                    st32(dlg + _MENUDLG.dragflg, DLCUR_INLIST);
                    dlglist_setval(dlg, hdl, val);
                    Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
                }
            }
            break;
        case 1:
        case 3:
            dlglist_setbtn(hdl, ld32(dlg + _MENUDLG.dragflg) - (ld32(dlg + _MENUDLG.dragflg) == flg ? 0 : 1));
            drawctrls(dlg, hdl);
            break;
        case DLCUR_INBAR:
            if (ld32(dlg + _MENUDLG.lasty) >= 0) {
                y -= Menudeco_inc.MENUDLG_CYVSCR;
                y -= ld32(dlg + _MENUDLG.lasty);
                height = ld32(ld32(hdl + _DLGHDL.vram) + _VRAMHDL.height) - Menudeco_inc.MENUDLG_CYVSCR * 2;
                height -= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.scrollbar);
                if (y < 0) {
                    y = 0;
                } else if (y > height) {
                    y = height;
                }
                y *= ld32(hdl + _DLGHDL.prmcnt) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.dispmax);
                y /= height;
                dlglist_setbasepos(dlg, hdl, y);
                drawctrls(dlg, hdl);
            }
            break;
        }
    }

    public static void dlglist_rel(int dlg, int hdl, int focus) {
        switch (ld32(dlg + _MENUDLG.dragflg)) {
        case 1:
        case 3:
            dlglist_setbtn(hdl, ld32(dlg + _MENUDLG.dragflg) - 1);
            drawctrls(dlg, hdl);
            break;
        case DLCUR_INCUR:
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 1);
            break;
        }
    }

    /**
     * ---- slider
     */
    public static void dlgslider_setflag(int hdl) {
        int size = 0;
        int type = 0;
        if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
            size = ld32(hdl + _DLGHDL.rect + RECT_T.bottom) - ld32(hdl + _DLGHDL.rect + RECT_T.top);
        } else {
            size = ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left);
        }
        if (size < 13) {
            type = 0 + (9 << 8) + (5 << 16);
        } else if (size < 21) {
            type = 1 + (13 << 8) + (7 << 16);
        } else {
            type = 2 + (21 << 8) + (11 << 16);
        }
        st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.type, type & 0xff);
        if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh, type >>> 16 & 0xff);
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv, type >>> 8 & 0xff);
        } else {
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh, type >>> 8 & 0xff);
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv, type >>> 16 & 0xff);
        }
    }

    public static int dlgslider_setpos(int hdl, int val) {
        int range = 0;
        int width = 0;
        int dir = 0;
        range = lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.maxval) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval);
        if (range != 0) {
            dir = range > 0 ? 1 : -1;
            val -= lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval);
            val *= dir;
            range *= dir;
            if (val < 0) {
                val = 0;
            } else if (val >= range) {
                val = range;
            }
            st32(hdl + _DLGHDL.val, lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval) + val * dir);
            if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
                width = ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left);
                width -= ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh);
            } else {
                width = ld32(hdl + _DLGHDL.rect + RECT_T.bottom) - ld32(hdl + _DLGHDL.rect + RECT_T.top);
                width -= ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv);
            }
            if (width > 0 || range != 0) {
                val *= width;
                val /= range;
            } else {
                val = 0;
            }
        } else {
            val = 0;
        }
        return val;
    }

    public static int dlgslider_create(int dlg, int hdl, int arg) {
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval, (short) arg);
        st16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.maxval, arg >> 16);
        st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving, 0);
        dlgslider_setflag(hdl);
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos, dlgslider_setpos(hdl, 0));
        return Common_h.SUCCESS;
    }

    public static void dlgslider_paint(int dlg, int hdl) {
        final int fp = enter(48);
        int flag = 0;
        int ptr = 0;
        final int rct = fp + 0;
        final int pt = fp + 16;
        final int src = fp + 24;
        flag = ldu16(hdl + _DLGHDL.flag);
        switch (flag & Menudlg_h.MSS_POSMASK) {
        case Menudlg_h.MSS_BOTH:
            ptr = 1;
            break;
        case Menudlg_h.MSS_TOP:
            ptr = 2;
            break;
        default:
            ptr = 0;
            break;
        }
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(Menuvram.menucolor + 24));
        if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
            st32(rct + RECT_U.r + RECT_T.left, ld32(hdl + _DLGHDL.rect + RECT_T.left));
            st32(rct + RECT_U.r + RECT_T.right, ld32(hdl + _DLGHDL.rect + RECT_T.right));
            st32(rct + RECT_U.r + RECT_T.top, ld32(hdl + _DLGHDL.rect + RECT_T.top) + ptr + ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv) / 2 - Menudeco_inc.MENU_LINE * 2);
            st32(rct + RECT_U.r + RECT_T.bottom, ld32(rct + RECT_U.r + RECT_T.top) + Menudeco_inc.MENU_LINE * 4);
            Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), rct + RECT_U.r, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_DARK << 8 | Menuvram_h.MVC_LIGHT << 12);
            st32(pt + POINT_T.x, ld32(hdl + _DLGHDL.rect + RECT_T.left) + ld32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos));
            st32(pt + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top));
        } else {
            st32(rct + RECT_U.r + RECT_T.left, ld32(hdl + _DLGHDL.rect + RECT_T.left) + ptr + ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh) / 2 - Menudeco_inc.MENU_LINE * 2);
            st32(rct + RECT_U.r + RECT_T.right, ld32(rct + RECT_U.r + RECT_T.left) + Menudeco_inc.MENU_LINE * 4);
            st32(rct + RECT_U.r + RECT_T.top, ld32(hdl + _DLGHDL.rect + RECT_T.top));
            st32(rct + RECT_U.r + RECT_T.bottom, ld32(hdl + _DLGHDL.rect + RECT_T.bottom));
            Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), rct + RECT_U.r, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_DARK << 8 | Menuvram_h.MVC_LIGHT << 12);
            st32(pt + POINT_T.x, ld32(hdl + _DLGHDL.rect + RECT_T.left));
            st32(pt + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top) + ld32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos));
            ptr += 3;
        }
        ptr *= 2;
        if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 || ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving) != 0) {
            ptr++;
        }
        st32(src + MENURES2.width, ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh));
        st32(src + MENURES2.height, ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv));
        st32(src + MENURES2.pat, Menures.menures_slddat + ldu16(Menures.menures_sldpos + ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.type) * 24 + ptr * 2));
        Menuvram.menuvram_res2put(ld32(dlg + _MENUDLG.vram), src, pt);
        leave(fp + 48);
    }

    public static void dlgslider_setval(int dlg, int hdl, int val) {
        int pos = 0;
        pos = dlgslider_setpos(hdl, val);
        if (ld32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos) != pos) {
            st32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos, pos);
            drawctrls(dlg, hdl);
        }
    }

    public static void dlgslider_onclick(int dlg, int hdl, int x, int y) {
        int width = 0;
        int range = 0;
        int dir = 0;
        if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
            width = ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh);
        } else {
            width = ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv);
            x = y;
        }
        x -= ld32(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.pos);
        if (x >= -1 && x <= width) {
            st32(dlg + _MENUDLG.dragflg, x);
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving, 1);
            drawctrls(dlg, hdl);
        } else {
            st32(dlg + _MENUDLG.dragflg, -1);
            dir = x > 0 ? 1 : 0;
            range = lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.maxval) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval);
            if (range < 0) {
                range = 0 - range;
                dir ^= 1;
            }
            if (range < 16) {
                range = 16;
            }
            range >>= 4;
            if (dir == 0) {
                range = 0 - range;
            }
            dlgslider_setval(dlg, hdl, ld32(hdl + _DLGHDL.val) + range);
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
        }
    }

    public static void dlgslider_move(int dlg, int hdl, int x, int y, int focus) {
        int range = 0;
        int width = 0;
        int dir = 0;
        if (ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving) != 0) {
            range = lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.maxval) - lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval);
            if (range != 0) {
                dir = range > 0 ? 1 : -1;
                range *= dir;
                if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSS_VERT) == 0) {
                    width = ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left);
                    width -= ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldh);
                } else {
                    width = ld32(hdl + _DLGHDL.rect + RECT_T.bottom) - ld32(hdl + _DLGHDL.rect + RECT_T.top);
                    width -= ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.sldv);
                    x = y;
                }
                x -= ld32(dlg + _MENUDLG.dragflg);
                if (x < 0 || width <= 0) {
                    x = 0;
                } else if (x >= width) {
                    x = range;
                } else {
                    x *= range;
                    x += width >> 1;
                    x /= width;
                }
                x = lds16(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.minval) + x * dir;
                dlgslider_setval(dlg, hdl, x);
                Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
            }
        }
    }

    public static void dlgslider_rel(int dlg, int hdl, int focus) {
        if (ldu8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving) != 0) {
            st8(hdl + _DLGHDL.c + _DLGHDL_anon.ds + DLGSLD.moving, 0);
            drawctrls(dlg, hdl);
        }
    }

    /**
     * ---- tablist
     */
    public static int dlgtablist_setfont(int hdl, int font) {
        final int fp = enter(16);
        int ret = 0;
        final int pt = fp + 0;
        int prm = 0;
        ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font);
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font, font);
        Fontmng.fontmng_getsize(font, Menures.mstr_fontcheck, pt);
        if (ld32(pt + POINT_T.y) <= 0 || ld32(pt + POINT_T.y) >= 65536) {
            st32(pt + POINT_T.y, 16);
        }
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.fontsize, ld32(pt + POINT_T.y));
        prm = ld32(hdl + _DLGHDL.prm);
        while (prm != 0) {
            Fontmng.fontmng_getsize(ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font), prm + _DLGPRM.str, pt);
            st16(prm + _DLGPRM.width, ld32(pt + POINT_T.x) & 0xffff);
            prm = ld32(prm + _DLGPRM.next);
        }
        leave(fp + 16);
        return ret;
    }

    public static int dlgtablist_create(int dlg, int hdl, int arg) {
        final int fp = enter(16);
        final int rct = fp + 0;
        st32(rct + RECT_T.right, ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left));
        st32(hdl + _DLGHDL.val, -1);
        dlgtablist_setfont(hdl, ld32(dlg + _MENUDLG.font));
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static void dlgtablist_paint(int dlg, int hdl) {
        final int fp = enter(32);
        int dst = 0;
        int prm = 0;
        final int pt = fp + 0;
        final int rct = fp + 8;
        int posx = 0;
        int lx = 0;
        int cnt = 0;
        int tabey = 0;
        int tabdy = 0;
        dst = ld32(dlg + _MENUDLG.vram);
        copy(rct, hdl + _DLGHDL.rect, RECT_T.SIZEOF);
        Vramhdl.vram_filldat(dst, rct, ld32(Menuvram.menucolor + 24));
        tabey = ld32(rct + RECT_T.top) + ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.fontsize) + Menudeco_inc.MENUDLG_SYTAB + Menudeco_inc.MENUDLG_TYTAB + Menudeco_inc.MENUDLG_EYTAB;
        st32(rct + RECT_T.top, tabey);
        Menuvram.menuvram_box2(dst, rct, Menuvram_h.MVC_HILIGHT | Menuvram_h.MVC_DARK << 4 | Menuvram_h.MVC_LIGHT << 8 | Menuvram_h.MVC_SHADOW << 12);
        posx = ld32(hdl + _DLGHDL.rect + RECT_T.left) + Menudeco_inc.MENU_LINE * 2;
        prm = ld32(hdl + _DLGHDL.prm);
        cnt = ld32(hdl + _DLGHDL.val);
        while (prm != 0) {
            if (cnt != 0) {
                st32(pt + POINT_T.x, posx);
                st32(pt + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top) + Menudeco_inc.MENUDLG_SYTAB);
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabey, Menuvram_h.MVC_HILIGHT);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE);
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, Menuvram_h.MVC_HILIGHT);
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabey, Menuvram_h.MVC_LIGHT);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE);
                lx = ld32(pt + POINT_T.x) + ldu16(prm + _DLGPRM.width) + Menudeco_inc.MENUDLG_TXTAB * 2;
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y), lx, Menuvram_h.MVC_HILIGHT);
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, lx, Menuvram_h.MVC_LIGHT);
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, Menuvram_h.MVC_DARK);
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabey, Menuvram_h.MVC_SHADOW);
                lx++;
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabey, Menuvram_h.MVC_DARK);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENUDLG_TXTAB);
                st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + Menudeco_inc.MENUDLG_TYTAB);
                Vrammix.vrammix_text(dst, ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font), prm + _DLGPRM.str, ld32(Menuvram.menucolor + 28), pt, 0);
            }
            cnt--;
            posx += ldu16(prm + _DLGPRM.width) + Menudeco_inc.MENU_LINE * 4 + Menudeco_inc.MENUDLG_TXTAB * 2;
            prm = ld32(prm + _DLGPRM.next);
        }
        posx = ld32(hdl + _DLGHDL.rect + RECT_T.left);
        prm = ld32(hdl + _DLGHDL.prm);
        cnt = ld32(hdl + _DLGHDL.val);
        while (prm != 0) {
            if (cnt == 0) {
                st32(pt + POINT_T.x, posx);
                st32(pt + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top));
                if (posx == ld32(hdl + _DLGHDL.rect + RECT_T.left)) {
                    tabdy = tabey + 2;
                } else {
                    tabdy = tabey + 1;
                    Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), tabdy, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE * 2, Menuvram_h.MVC_STATIC);
                }
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabdy, Menuvram_h.MVC_HILIGHT);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE);
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, Menuvram_h.MVC_HILIGHT);
                Menuvram.menuvram_liney(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabdy, Menuvram_h.MVC_LIGHT);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENU_LINE);
                lx = ld32(pt + POINT_T.x) + ldu16(prm + _DLGPRM.width) + Menudeco_inc.MENU_LINE * 4 + Menudeco_inc.MENUDLG_TXTAB * 2;
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y), lx, Menuvram_h.MVC_HILIGHT);
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, lx, Menuvram_h.MVC_LIGHT);
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), tabey, lx, Menuvram_h.MVC_STATIC);
                Menuvram.menuvram_linex(dst, ld32(pt + POINT_T.x), tabey + Menudeco_inc.MENU_LINE, lx, Menuvram_h.MVC_STATIC);
                tabdy = tabey + 1;
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, Menuvram_h.MVC_DARK);
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabdy, Menuvram_h.MVC_SHADOW);
                lx++;
                Menuvram.menuvram_liney(dst, lx, ld32(pt + POINT_T.y) + Menudeco_inc.MENU_LINE * 2, tabdy, Menuvram_h.MVC_DARK);
                st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + (Menudeco_inc.MENUDLG_TXTAB + Menudeco_inc.MENU_LINE * 2));
                st32(pt + POINT_T.y, ld32(pt + POINT_T.y) + Menudeco_inc.MENUDLG_TYTAB);
                Vrammix.vrammix_text(dst, ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font), prm + _DLGPRM.str, ld32(Menuvram.menucolor + 28), pt, 0);
                break;
            }
            cnt--;
            posx += ldu16(prm + _DLGPRM.width) + Menudeco_inc.MENU_LINE * 4 + Menudeco_inc.MENUDLG_TXTAB * 2;
            prm = ld32(prm + _DLGPRM.next);
        }
        leave(fp + 32);
    }

    public static void dlgtablist_setval(int dlg, int hdl, int val) {
        if (ld32(hdl + _DLGHDL.val) != val) {
            st32(hdl + _DLGHDL.val, val);
            drawctrls(dlg, hdl);
        }
    }

    public static void dlgtablist_append(int dlg, int hdl, int arg) {
        final int fp = enter(16);
        int res = 0;
        int sto = 0;
        final int pt = fp + 0;
        sto = hdl + _DLGHDL.prm;
        while (ld32(sto) != 0) {
            sto = ld32(sto) + _DLGPRM.next;
        }
        res = resappend(dlg, arg);
        if (res != 0) {
            st32(sto, res);
            Fontmng.fontmng_getsize(ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font), arg, pt);
            st16(res + _DLGPRM.width, ld32(pt + POINT_T.x) & 0xffff);
            st32(hdl + _DLGHDL.prmcnt, ld32(hdl + _DLGHDL.prmcnt) + 1);
        }
        leave(fp + 16);
    }

    public static void dlgtablist_onclick(int dlg, int hdl, int x, int y) {
        int prm = 0;
        int pos = 0;
        if (y < ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.fontsize) + Menudeco_inc.MENUDLG_SYTAB + Menudeco_inc.MENUDLG_TYTAB + Menudeco_inc.MENUDLG_EYTAB) {
            pos = 0;
            prm = ld32(hdl + _DLGHDL.prm);
            while (prm != 0) {
                x -= Menudeco_inc.MENU_LINE * 4;
                if (x < 0) {
                    break;
                }
                x -= ldu16(prm + _DLGPRM.width) + Menudeco_inc.MENUDLG_TXTAB * 2;
                if (x < 0) {
                    dlgtablist_setval(dlg, hdl, pos);
                    Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
                    break;
                }
                pos++;
                prm = ld32(prm + _DLGPRM.next);
            }
        }
    }

    /**
     * ---- edit
     */
    public static void dlgedit_paint(int dlg, int hdl) {
        final int fp = enter(32);
        final int rct = fp + 0;
        final int pt = fp + 16;
        int string = 0;
        L1: {
            copy(rct, hdl + _DLGHDL.rect, RECT_T.SIZEOF);
            Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), rct, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_DARK << 8 | Menuvram_h.MVC_LIGHT << 12);
            st32(rct + RECT_T.left, ld32(rct + RECT_T.left) + Menudeco_inc.MENU_LINE * 2);
            st32(rct + RECT_T.top, ld32(rct + RECT_T.top) + Menudeco_inc.MENU_LINE * 2);
            st32(rct + RECT_T.right, ld32(rct + RECT_T.right) - Menudeco_inc.MENU_LINE * 2);
            st32(rct + RECT_T.bottom, ld32(rct + RECT_T.bottom) - Menudeco_inc.MENU_LINE * 2);
            Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), rct, ld32(Menuvram.menucolor + ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? Menuvram_h.MVC_STATIC : Menuvram_h.MVC_HILIGHT) * 4));
            if (ld32(hdl + _DLGHDL.prm) == 0) {
                break L1;
            }
            string = ld32(hdl + _DLGHDL.prm) + _DLGPRM.str;
            if (string == 0) {
                break L1;
            }
            st32(pt + POINT_T.x, ld32(rct + RECT_T.left) + Menudeco_inc.MENU_LINE);
            st32(pt + POINT_T.y, ld32(rct + RECT_T.top) + Menudeco_inc.MENU_LINE);
            Vrammix.vrammix_text(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font), string, ld32(Menuvram.menucolor + 28), pt, rct);
        }
        leave(fp + 32);
        return;
    }

    /**
     * ---- frame
     */
    public static void dlgframe_paint(int dlg, int hdl) {
        final int fp = enter(32);
        final int rct = fp + 0;
        final int pt = fp + 16;
        st32(rct + RECT_T.left, ld32(hdl + _DLGHDL.rect + RECT_T.left));
        st32(rct + RECT_T.top, ld32(hdl + _DLGHDL.rect + RECT_T.top) + Menudeco_inc.MENUDLG_SYFRAME);
        st32(rct + RECT_T.right, ld32(hdl + _DLGHDL.rect + RECT_T.right));
        st32(rct + RECT_T.bottom, ld32(hdl + _DLGHDL.rect + RECT_T.bottom));
        Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), rct, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12);
        st32(rct + RECT_T.left, ld32(rct + RECT_T.left) + Menudeco_inc.MENUDLG_SXFRAME);
        st32(rct + RECT_T.top, ld32(hdl + _DLGHDL.rect + RECT_T.top));
        st32(rct + RECT_T.right, ld32(rct + RECT_T.left) + Menudeco_inc.MENUDLG_PXFRAME * 2 + ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.x));
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.y) + Menudeco_inc.MENU_DSTEXT);
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), rct, ld32(Menuvram.menucolor + 24));
        if (ld32(hdl + _DLGHDL.prm) != 0) {
            st32(pt + POINT_T.x, ld32(rct + RECT_T.left) + Menudeco_inc.MENUDLG_PXFRAME);
            st32(pt + POINT_T.y, ld32(rct + RECT_T.top));
            dlg_text(dlg, hdl, pt, rct);
        }
        leave(fp + 32);
    }

    public static void dlgradio_paint(int dlg, int hdl) {
        final int fp = enter(16);
        final int pt = fp + 0;
        int src = 0;
        int pat = 0;
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(Menuvram.menucolor + 24));
        st32(pt + POINT_T.x, ld32(hdl + _DLGHDL.rect + RECT_T.left));
        st32(pt + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top));
        src = Menures.menures_radio;
        pat = (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? 1 : 0;
        Menuvram.menuvram_res2put(ld32(dlg + _MENUDLG.vram), src + pat * MENURES2.SIZEOF, pt);
        if (ld32(hdl + _DLGHDL.val) != 0) {
            Menuvram.menuvram_res3put(ld32(dlg + _MENUDLG.vram), src + 2 * MENURES2.SIZEOF, pt, (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? Menuvram_h.MVC_GRAYTEXT1 : Menuvram_h.MVC_TEXT);
        }
        st32(pt + POINT_T.x, ld32(pt + POINT_T.x) + Menudeco_inc.MENUDLG_SXRADIO);
        dlg_text(dlg, hdl, pt, hdl + _DLGHDL.rect);
        leave(fp + 16);
    }

    public static int drsv_cb(int vpItem, int vpArg) {
        int item = 0;
        item = vpItem;
        if (ld32(item + _DLGHDL.type) == Menudlg_h.DLGTYPE_RADIO && ld32(item + _DLGHDL.val) != 0 && ldu16(item + _DLGHDL.group) == ldu16(vpArg + MDCB1.group)) {
            st32(item + _DLGHDL.val, 0);
            drawctrls(ld32(vpArg + MDCB1.dlg), item);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void dlgradio_setval(int dlg, int hdl, int val) {
        final int fp = enter(16);
        final int mdcb = fp + 0;
        if (ld32(hdl + _DLGHDL.val) != val) {
            if (val != 0) {
                st32(mdcb + MDCB1.dlg, dlg);
                st16(mdcb + MDCB1.group, ldu16(hdl + _DLGHDL.group));
                Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_drsv_cb, mdcb);
            }
            st32(hdl + _DLGHDL.val, val);
            drawctrls(dlg, hdl);
        }
        leave(fp + 16);
    }

    public static void dlgradio_onclick(int dlg, int hdl, int x, int y) {
        if (x < ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.x) + Menudeco_inc.MENUDLG_SXRADIO) {
            dlgradio_setval(dlg, hdl, 1);
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
        }
    }

    /**
     * ---- check
     */
    public static void dlgcheck_paint(int dlg, int hdl) {
        final int fp = enter(32);
        final int pt = fp + 0;
        final int rct = fp + 8;
        int basecol = 0;
        int txtcol = 0;
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(Menuvram.menucolor + 24));
        st32(rct + RECT_T.left, ld32(hdl + _DLGHDL.rect + RECT_T.left));
        st32(rct + RECT_T.top, ld32(hdl + _DLGHDL.rect + RECT_T.top));
        st32(rct + RECT_T.right, ld32(rct + RECT_T.left) + Menudeco_inc.MENUDLG_CXCHECK);
        st32(rct + RECT_T.bottom, ld32(rct + RECT_T.top) + Menudeco_inc.MENUDLG_CYCHECK);
        if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) == 0) {
            basecol = Menuvram_h.MVC_HILIGHT;
            txtcol = Menuvram_h.MVC_TEXT;
        } else {
            basecol = Menuvram_h.MVC_STATIC;
            txtcol = Menuvram_h.MVC_GRAYTEXT1;
        }
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), rct, ld32(Menuvram.menucolor + basecol * 4));
        Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), rct, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_DARK << 8 | Menuvram_h.MVC_LIGHT << 12);
        if (ld32(hdl + _DLGHDL.val) != 0) {
            st32(pt + POINT_T.x, ld32(rct + RECT_T.left) + Menudeco_inc.MENU_LINE * 2);
            st32(pt + POINT_T.y, ld32(rct + RECT_T.top) + Menudeco_inc.MENU_LINE * 2);
            Menuvram.menuvram_res3put(ld32(dlg + _MENUDLG.vram), Menures.menures_check, pt, txtcol);
        }
        st32(pt + POINT_T.x, ld32(rct + RECT_T.left) + Menudeco_inc.MENUDLG_SXCHECK);
        st32(pt + POINT_T.y, ld32(rct + RECT_T.top));
        dlg_text(dlg, hdl, pt, hdl + _DLGHDL.rect);
        leave(fp + 32);
    }

    public static void dlgcheck_setval(int dlg, int hdl, int val) {
        if (ld32(hdl + _DLGHDL.val) != val) {
            st32(hdl + _DLGHDL.val, val);
            drawctrls(dlg, hdl);
        }
    }

    public static void dlgcheck_onclick(int dlg, int hdl, int x, int y) {
        if (x < ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.x) + Menudeco_inc.MENUDLG_SXCHECK) {
            dlgcheck_setval(dlg, hdl, ld32(hdl + _DLGHDL.val) == 0 ? 1 : 0);
            Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_COMMAND, ldu16(hdl + _DLGHDL.id), 0);
        }
    }

    /**
     * ---- text
     */
    public static void dlgtext_paint(int dlg, int hdl) {
        final int fp = enter(16);
        final int sz = fp + 0;
        final int pt = fp + 8;
        int getpt = 0;
        Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, ld32(Menuvram.menucolor + 24));
        if (gettextsz(hdl, sz) == Common_h.SUCCESS) {
            switch (ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MST_POSMASK) {
            case Menudlg_h.MST_LEFT:
            default:
                getpt = fp_getleft;
                break;
            case Menudlg_h.MST_CENTER:
                getpt = fp_getcenter;
                break;
            case Menudlg_h.MST_RIGHT:
                getpt = fp_getright;
                break;
            }
            Fn.V_III(getpt).call(pt, hdl + _DLGHDL.rect, sz);
            dlg_text(dlg, hdl, pt, hdl + _DLGHDL.rect);
        }
        leave(fp + 16);
    }

    public static void dlgtext_itemset(int dlg, int hdl, int str) {
        if (ld32(hdl + _DLGHDL.prm) != 0) {
            if (str == 0) {
                str = Strres.str_null;
            }
            Milstr.milutf8_ncpy(ld32(hdl + _DLGHDL.prm) + _DLGPRM.str, str, 96 / 1);
            Fontmng.fontmng_getsize(ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font), str, hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt);
        }
    }

    public static void dlgtext_iconset(int dlg, int hdl, int arg) {
        if (ld32(hdl + _DLGHDL.prm) != 0) {
            resattachicon(dlg, ld32(hdl + _DLGHDL.prm), arg & 0xffff, ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.y), ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.pt + POINT_T.y));
        }
    }

    /**
     * ---- icon/vram
     */
    public static void iconpaint(int dlg, int hdl, int src) {
        final int fp = enter(16);
        final int r = fp + 0;
        int bgcol = 0;
        st32(r + RECT_U.p + POINT_T.x, ld32(hdl + _DLGHDL.rect + RECT_T.left));
        st32(r + RECT_U.p + POINT_T.y, ld32(hdl + _DLGHDL.rect + RECT_T.top));
        bgcol = ld32(Menuvram.menucolor + 24);
        if (src != 0) {
            if (ld32(src + _VRAMHDL.alpha) != 0) {
                st32(r + RECT_U.r + RECT_T.right, ld32(r + RECT_U.r + RECT_T.left) + ld32(src + _VRAMHDL.width));
                st32(r + RECT_U.r + RECT_T.bottom, ld32(r + RECT_U.r + RECT_T.top) + ld32(src + _VRAMHDL.height));
                Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), r + RECT_U.r, bgcol);
                Vrammix.vramcpy_cpyex(ld32(dlg + _MENUDLG.vram), r + RECT_U.p, src, 0);
            } else {
                Vrammix.vramcpy_cpy(ld32(dlg + _MENUDLG.vram), r + RECT_U.p, src, 0);
            }
        } else {
            Vramhdl.vram_filldat(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, bgcol);
        }
        leave(fp + 16);
    }

    public static int dlgicon_create(int dlg, int hdl, int arg) {
        st32(hdl + _DLGHDL.prm, resappend(dlg, 0));
        resattachicon(dlg, ld32(hdl + _DLGHDL.prm), arg & 0xffff, ld32(hdl + _DLGHDL.rect + RECT_T.right) - ld32(hdl + _DLGHDL.rect + RECT_T.left), ld32(hdl + _DLGHDL.rect + RECT_T.bottom) - ld32(hdl + _DLGHDL.rect + RECT_T.top));
        return Common_h.SUCCESS;
    }

    public static void dlgicon_paint(int dlg, int hdl) {
        int prm = 0;
        prm = ld32(hdl + _DLGHDL.prm);
        if (prm != 0) {
            iconpaint(dlg, hdl, ld32(prm + _DLGPRM.icon));
        }
    }

    public static int dlgvram_create(int dlg, int hdl, int arg) {
        st32(hdl + _DLGHDL.c + _DLGHDL_anon.dv + DLGVRAM.vram, arg);
        return Common_h.SUCCESS;
    }

    public static void dlgvram_paint(int dlg, int hdl) {
        iconpaint(dlg, hdl, ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dv + DLGVRAM.vram));
    }

    /**
     * ---- line
     */
    public static void dlgline_paint(int dlg, int hdl) {
        if ((ldu16(hdl + _DLGHDL.flag) & Menudlg_h.MSL_VERT) == 0) {
            Menuvram.menuvram_linex(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.rect + RECT_T.left), ld32(hdl + _DLGHDL.rect + RECT_T.top), ld32(hdl + _DLGHDL.rect + RECT_T.right), Menuvram_h.MVC_SHADOW);
            Menuvram.menuvram_linex(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.rect + RECT_T.left), ld32(hdl + _DLGHDL.rect + RECT_T.top) + Menudeco_inc.MENU_LINE, ld32(hdl + _DLGHDL.rect + RECT_T.right), Menuvram_h.MVC_HILIGHT);
        } else {
            Menuvram.menuvram_liney(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.rect + RECT_T.left), ld32(hdl + _DLGHDL.rect + RECT_T.top), ld32(hdl + _DLGHDL.rect + RECT_T.bottom), Menuvram_h.MVC_SHADOW);
            Menuvram.menuvram_liney(ld32(dlg + _MENUDLG.vram), ld32(hdl + _DLGHDL.rect + RECT_T.left) + Menudeco_inc.MENU_LINE, ld32(hdl + _DLGHDL.rect + RECT_T.top), ld32(hdl + _DLGHDL.rect + RECT_T.bottom), Menuvram_h.MVC_HILIGHT);
        }
    }

    /**
     * ---- box
     */
    public static void dlgbox_paint(int dlg, int hdl) {
        Menuvram.menuvram_box2(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect, Menuvram_h.MVC_SHADOW | Menuvram_h.MVC_HILIGHT << 4 | Menuvram_h.MVC_HILIGHT << 8 | Menuvram_h.MVC_SHADOW << 12);
    }

    /**
     * ---- procs
     */
    public static int _cre(int dlg, int hdl, int arg) {
        return Common_h.SUCCESS;
    }

    public static void _setval(int dlg, int hdl, int val) {
    }

    public static void _moverel(int dlg, int hdl, int focus) {
    }

    /**
     * ---- draw
     */
    public static void draw(int dst, int rect, int arg) {
        int dlg = 0;
        dlg = arg;
        Vrammix.vrammix_cpy2(dst, rect, ld32(dlg + _MENUDLG.vram), 0, 2);
    }

    public static int dc_cb(int vpItem, int vpArg) {
        int hdl = 0;
        int mdcb = 0;
        L1: {
            hdl = vpItem;
            mdcb = vpArg;
            if (hdl == ld32(mdcb + MDCB2.hdl)) {
                st32(mdcb + MDCB2.hdl, 0);
            }
            if (ld32(mdcb + MDCB2.hdl) != 0 || (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_DISABLE) != 0) {
                break L1;
            }
            if (Rect.rect_isoverlap(mdcb + MDCB2.rect, hdl + _DLGHDL.rect) != 0) {
                st16(hdl + _DLGHDL.flag, ldu16(hdl + _DLGHDL.flag) | Menubase_h.MENU_REDRAW);
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int dc_cb2(int vpItem, int vpArg) {
        int dlg = 0;
        int hdl = 0;
        hdl = vpItem;
        dlg = vpArg;
        if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_REDRAW) != 0) {
            st16(hdl + _DLGHDL.flag, ldu16(hdl + _DLGHDL.flag) & ~Menubase_h.MENU_REDRAW);
            if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_DISABLE) == 0 && Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 60 / 4) < 0) {
                Fn.V_II(ld32(dlgpaint + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl);
                Menubase.menubase_setrect(ld32(dlg + _MENUDLG.vram), hdl + _DLGHDL.rect);
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void drawctrls(int dlg, int hdl) {
        final int fp = enter(32);
        final int mdcb = fp + 0;
        L1: {
            if (hdl != 0) {
                if ((ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_DISABLE) != 0) {
                    break L1;
                }
                copy(mdcb + MDCB2.rect, hdl + _DLGHDL.rect, RECT_T.SIZEOF);
            } else {
                st32(mdcb + MDCB2.rect + RECT_T.left, 0);
                st32(mdcb + MDCB2.rect + RECT_T.top, 0);
                st32(mdcb + MDCB2.rect + RECT_T.right, ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.width));
                st32(mdcb + MDCB2.rect + RECT_T.bottom, ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.height));
            }
            st32(mdcb + MDCB2.dlg, dlg);
            st32(mdcb + MDCB2.hdl, hdl);
            Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_dc_cb, mdcb);
            if (ld32(dlg + _MENUDLG.locked) == 0) {
                Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_dc_cb2, dlg);
                Menubase.menubase_draw(fp_draw, dlg);
            }
        }
        leave(fp + 32);
        return;
    }

    public static void drawlock(int lock) {
        int dlg = 0;
        dlg = menudlg;
        if (lock != 0) {
            st32(dlg + _MENUDLG.locked, ld32(dlg + _MENUDLG.locked) + 1);
        } else {
            st32(dlg + _MENUDLG.locked, ld32(dlg + _MENUDLG.locked) - 1);
            if (ld32(dlg + _MENUDLG.locked) == 0) {
                Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_dc_cb2, dlg);
                Menubase.menubase_draw(fp_draw, dlg);
            }
        }
    }

    public static int defproc(int msg, int id, int param) {
        if (msg == Menudlg_h.DLGMSG_CLOSE) {
            Menubase.menubase_close();
        }
        return 0;
    }

    public static int menudlg_create(int width, int height, int str, int proc) {
        int mb = 0;
        int dlg = 0;
        L1: {
            dlg = menudlg;
            if (Menubase.menubase_open(2) != Common_h.SUCCESS) {
                break L1;
            }
            Libc.memset(dlg, 0, _MENUDLG.SIZEOF);
            if (width <= 0 || height <= 0) {
                break L1;
            }
            width += (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER) * 2;
            height += (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER) * 2 + Menudeco_inc.MENUDLG_CYCAPTION + Menudeco_inc.MENUDLG_BORDER;
            mb = Menubase.menubase;
            st32(dlg + _MENUDLG.font, ld32(mb + MENUBASE.font));
            st32(dlg + _MENUDLG.vram, Vramhdl.vram_create(width, height, 1 == 0 ? 1 : 0, ld32(mb + MENUBASE.bpp)));
            if (ld32(dlg + _MENUDLG.vram) == 0) {
                break L1;
            }
            st32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posx, ld32(mb + MENUBASE.width) - width >> 1);
            st32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posy, ld32(mb + MENUBASE.height) - height >> 1);
            st32(dlg + _MENUDLG.dlg, Lstarray.listarray_new(_DLGHDL.SIZEOF, 32));
            if (ld32(dlg + _MENUDLG.dlg) == 0) {
                break L1;
            }
            st32(dlg + _MENUDLG.res, Lstarray.listarray_new(_DLGPRM.SIZEOF, 32));
            if (ld32(dlg + _MENUDLG.res) == 0) {
                break L1;
            }
            if (menudlg_append(Menudlg_h.DLGTYPE_BASE, Menubase_h.SID_CAPTION, 0, str, 0, 0, width, height) != Common_h.SUCCESS) {
                break L1;
            }
            if (menudlg_append(Menudlg_h.DLGTYPE_CLOSE, Menubase_h.SID_CLOSE, 0, 0, width - (Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER) - (Menudeco_inc.MENUDLG_CXCLOSE + Menudeco_inc.MENUDLG_PXCAPTION), Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + (Menudeco_inc.MENUDLG_CYCAPTION - Menudeco_inc.MENUDLG_CYCLOSE) / 2, Menudeco_inc.MENUDLG_CXCLOSE, Menudeco_inc.MENUDLG_CYCLOSE) != Common_h.SUCCESS) {
                break L1;
            }
            st32(dlg + _MENUDLG.sx, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER);
            st32(dlg + _MENUDLG.sy, Menudeco_inc.MENU_FBORDER + Menudeco_inc.MENU_BORDER + (Menudeco_inc.MENUDLG_CYCAPTION + Menudeco_inc.MENUDLG_BORDER));
            if (proc == 0) {
                proc = fp_defproc;
            }
            st32(dlg + _MENUDLG.proc, proc);
            st32(dlg + _MENUDLG.locked, 0);
            drawlock(1 == 1 ? 1 : 0);
            Fn.I_III(proc).call(Menudlg_h.DLGMSG_CREATE, 0, 0);
            drawctrls(dlg, 0);
            drawlock(1 == 0 ? 1 : 0);
            return Common_h.SUCCESS;
        }
        Menubase.menubase_close();
        return Common_h.FAILURE;
    }

    public static int mdds_cb(int vpItem, int vpArg) {
        Vramhdl.vram_destroy(ld32(vpItem + _DLGHDL.vram));
        return 1 == 0 ? 1 : 0;
    }

    public static int delicon(int vpItem, int vpArg) {
        Menuicon.menuicon_unlock(ld32(vpItem + _DLGPRM.icon));
        return 1 == 0 ? 1 : 0;
    }

    public static void menudlg_destroy() {
        int dlg = 0;
        dlg = menudlg;
        if (ld32(dlg + _MENUDLG.closing) != 0) {
            return;
        }
        st32(dlg + _MENUDLG.closing, 1);
        Fn.I_III(ld32(dlg + _MENUDLG.proc)).call(Menudlg_h.DLGMSG_DESTROY, 0, 0);
        Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_mdds_cb, 0);
        Menubase.menubase_clrrect(ld32(dlg + _MENUDLG.vram));
        Vramhdl.vram_destroy(ld32(dlg + _MENUDLG.vram));
        st32(dlg + _MENUDLG.vram, 0);
        Lstarray.listarray_destroy(ld32(dlg + _MENUDLG.dlg));
        st32(dlg + _MENUDLG.dlg, 0);
        Lstarray.listarray_enum(ld32(dlg + _MENUDLG.res), fp_delicon, 0);
        Lstarray.listarray_destroy(ld32(dlg + _MENUDLG.res));
        st32(dlg + _MENUDLG.res, 0);
    }

    public static int menudlg_appends(int res, int count) {
        int r = 0;
        r = Common_h.SUCCESS;
        while (count-- != 0) {
            r |= menudlg_append(ld32(res + MENUPRM.type), ldu16(res + MENUPRM.id), ldu16(res + MENUPRM.flg), ld32(res + MENUPRM.arg), ld32(res + MENUPRM.posx), ld32(res + MENUPRM.posy), ld32(res + MENUPRM.width), ld32(res + MENUPRM.height));
            res += MENUPRM.SIZEOF;
        }
        return r;
    }

    public static int menudlg_append(int type, int id, int flg, int arg, int posx, int posy, int width, int height) {
        final int fp = enter(64);
        int dlg = 0;
        int hdl = 0;
        final int dhdl = fp + 0;
        L1: {
            dlg = menudlg;
            if ((flg & Menubase_h.MENU_TABSTOP) != 0) {
                st16(dlg + _MENUDLG.group, ldu16(dlg + _MENUDLG.group) + 1 & 0xffff);
            }
            switch (type) {
            case Menudlg_h.DLGTYPE_LTEXT:
                type = Menudlg_h.DLGTYPE_TEXT;
                flg = flg & ~Menudlg_h.MST_POSMASK;
                flg = flg | Menudlg_h.MST_LEFT;
                break;
            case Menudlg_h.DLGTYPE_CTEXT:
                type = Menudlg_h.DLGTYPE_TEXT;
                flg = flg & ~Menudlg_h.MST_POSMASK;
                flg = flg | Menudlg_h.MST_CENTER;
                break;
            case Menudlg_h.DLGTYPE_RTEXT:
                type = Menudlg_h.DLGTYPE_TEXT;
                flg = flg & ~Menudlg_h.MST_POSMASK;
                flg = flg | Menudlg_h.MST_RIGHT;
                break;
            }
            Libc.memset(dhdl, 0, _DLGHDL.SIZEOF);
            st32(dhdl + _DLGHDL.type, type);
            st16(dhdl + _DLGHDL.id, id);
            st16(dhdl + _DLGHDL.flag, flg);
            st16(dhdl + _DLGHDL.page, ldu16(dlg + _MENUDLG.page));
            st16(dhdl + _DLGHDL.group, ldu16(dlg + _MENUDLG.group));
            st32(dhdl + _DLGHDL.rect + RECT_T.left, ld32(dlg + _MENUDLG.sx) + posx);
            st32(dhdl + _DLGHDL.rect + RECT_T.top, ld32(dlg + _MENUDLG.sy) + posy);
            st32(dhdl + _DLGHDL.rect + RECT_T.right, ld32(dhdl + _DLGHDL.rect + RECT_T.left) + width);
            st32(dhdl + _DLGHDL.rect + RECT_T.bottom, ld32(dhdl + _DLGHDL.rect + RECT_T.top) + height);
            st32(dhdl + _DLGHDL.prm, 0);
            st32(dhdl + _DLGHDL.prmcnt, 0);
            st32(dhdl + _DLGHDL.val, 0);
            if (Integer.compareUnsigned(type, 60 / 4) >= 0 || Fn.I_III(ld32(dlgcre + type * 4)).call(dlg, dhdl, arg) != 0) {
                break L1;
            }
            drawlock(1 == 1 ? 1 : 0);
            hdl = Lstarray.listarray_append(ld32(dlg + _MENUDLG.dlg), dhdl);
            drawctrls(dlg, hdl);
            drawlock(1 == 0 ? 1 : 0);
            leave(fp + 64);
            return Common_h.SUCCESS;
        }
        leave(fp + 64);
        return Common_h.FAILURE;
    }

    public static int hps_cb(int vpItem, int vpArg) {
        int hdl = 0;
        int mdcb = 0;
        hdl = vpItem;
        mdcb = vpArg;
        if ((ldu16(hdl + _DLGHDL.flag) & (Menubase_h.MENU_DISABLE | Menubase_h.MENU_GRAY)) == 0 && Rect.rect_in(hdl + _DLGHDL.rect, ld32(mdcb + MDCB3.x), ld32(mdcb + MDCB3.y)) != 0) {
            st32(mdcb + MDCB3.ret, hdl);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int hdlpossea(int dlg, int x, int y) {
        final int fp = enter(16);
        final int mdcb = fp + 0;
        st32(mdcb + MDCB3.x, x);
        st32(mdcb + MDCB3.y, y);
        st32(mdcb + MDCB3.ret, 0);
        Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_hps_cb, mdcb);
        return leave(fp + 16, ld32(mdcb + MDCB3.ret));
    }

    public static void menudlg_moving(int x, int y, int btn) {
        int dlg = 0;
        int hdl = 0;
        int focus = 0;
        drawlock(1 == 1 ? 1 : 0);
        dlg = menudlg;
        x -= ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posx);
        y -= ld32(ld32(dlg + _MENUDLG.vram) + _VRAMHDL.posy);
        if (ld32(dlg + _MENUDLG.btn) == 0) {
            if (btn == 1) {
                hdl = hdlpossea(dlg, x, y);
                if (hdl != 0) {
                    x -= ld32(hdl + _DLGHDL.rect + RECT_T.left);
                    y -= ld32(hdl + _DLGHDL.rect + RECT_T.top);
                    st32(dlg + _MENUDLG.btn, 1);
                    st16(dlg + _MENUDLG.lastid, ldu16(hdl + _DLGHDL.id));
                    if (Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 32 / 4) < 0) {
                        Fn.V_IIII(ld32(dlgclick + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl, x, y);
                    }
                }
            }
        } else {
            hdl = dlghdlsea(dlg, ldu16(dlg + _MENUDLG.lastid));
            if (hdl != 0) {
                focus = Rect.rect_in(hdl + _DLGHDL.rect, x, y);
                x -= ld32(hdl + _DLGHDL.rect + RECT_T.left);
                y -= ld32(hdl + _DLGHDL.rect + RECT_T.top);
                if (Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 20 / 4) < 0) {
                    Fn.V_IIIII(ld32(dlgmov + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl, x, y, focus);
                }
                if (btn == 2) {
                    st32(dlg + _MENUDLG.btn, 0);
                    if (Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 20 / 4) < 0) {
                        Fn.V_III(ld32(dlgrel + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl, focus);
                    }
                }
            }
        }
        drawlock(1 == 0 ? 1 : 0);
    }

    /**
     * ---- ctrl
     */
    public static int menudlg_msg(int ctrl, int id, int arg) {
        int ret = 0;
        int dlg = 0;
        int hdl = 0;
        int flg = 0;
        L1: {
            ret = 0;
            dlg = menudlg;
            hdl = dlghdlsea(dlg, id);
            if (hdl == 0) {
                break L1;
            }
            drawlock(1 == 1 ? 1 : 0);
            switch (ctrl) {
            case Menudlg_h.DMSG_SETHIDE:
                ret = (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_DISABLE) != 0 ? 1 : 0;
                flg = arg != 0 ? Menubase_h.MENU_DISABLE : 0;
                if (((ldu16(hdl + _DLGHDL.flag) ^ flg) & Menubase_h.MENU_DISABLE) != 0) {
                    st16(hdl + _DLGHDL.flag, ldu16(hdl + _DLGHDL.flag) ^ Menubase_h.MENU_DISABLE);
                    if (flg != 0) {
                        drawctrls(dlg, 0);
                    } else {
                        drawctrls(dlg, hdl);
                    }
                }
                break;
            case Menudlg_h.DMSG_GETHIDE:
                ret = (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_DISABLE) != 0 ? 1 : 0;
                break;
            case Menudlg_h.DMSG_SETENABLE:
                ret = (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? 0 : 1;
                flg = arg != 0 ? 0 : Menubase_h.MENU_GRAY;
                if (((ldu16(hdl + _DLGHDL.flag) ^ flg) & Menubase_h.MENU_GRAY) != 0) {
                    st16(hdl + _DLGHDL.flag, ldu16(hdl + _DLGHDL.flag) ^ Menubase_h.MENU_GRAY);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_GETENABLE:
                ret = (ldu16(hdl + _DLGHDL.flag) & Menubase_h.MENU_GRAY) != 0 ? 0 : 1;
                break;
            case Menudlg_h.DMSG_SETVAL:
                ret = ld32(hdl + _DLGHDL.val);
                if (Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 32 / 4) < 0) {
                    Fn.V_III(ld32(dlgsetval + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl, arg);
                }
                break;
            case Menudlg_h.DMSG_GETVAL:
                ret = ld32(hdl + _DLGHDL.val);
                break;
            case Menudlg_h.DMSG_SETVRAM:
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_VRAM) {
                    ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dv + DLGVRAM.vram);
                    st32(hdl + _DLGHDL.c + _DLGHDL_anon.dv + DLGVRAM.vram, arg);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_SETTEXT:
                switch (ld32(hdl + _DLGHDL.type)) {
                case Menudlg_h.DLGTYPE_BUTTON:
                case Menudlg_h.DLGTYPE_RADIO:
                case Menudlg_h.DLGTYPE_CHECK:
                case Menudlg_h.DLGTYPE_EDIT:
                case Menudlg_h.DLGTYPE_TEXT:
                    dlgtext_itemset(dlg, hdl, arg);
                    drawctrls(dlg, hdl);
                    break;
                }
                break;
            case Menudlg_h.DMSG_SETICON:
                switch (ld32(hdl + _DLGHDL.type)) {
                case Menudlg_h.DLGTYPE_BUTTON:
                case Menudlg_h.DLGTYPE_RADIO:
                case Menudlg_h.DLGTYPE_CHECK:
                case Menudlg_h.DLGTYPE_EDIT:
                case Menudlg_h.DLGTYPE_TEXT:
                    dlgtext_iconset(dlg, hdl, arg);
                    drawctrls(dlg, hdl);
                    break;
                }
                break;
            case Menudlg_h.DMSG_ITEMAPPEND:
                switch (ld32(hdl + _DLGHDL.type)) {
                case Menudlg_h.DLGTYPE_LIST:
                    if (dlglist_append(dlg, hdl, arg) != 0) {
                        drawctrls(dlg, hdl);
                    }
                    break;
                case Menudlg_h.DLGTYPE_TABLIST:
                    dlgtablist_append(dlg, hdl, arg);
                    drawctrls(dlg, hdl);
                    break;
                }
                break;
            case Menudlg_h.DMSG_ITEMRESET:
                if (ld32(dlg + _MENUDLG.btn) != 0 && ldu16(dlg + _MENUDLG.lastid) == ldu16(hdl + _DLGHDL.id)) {
                    st32(dlg + _MENUDLG.btn, 0);
                    if (Integer.compareUnsigned(ld32(hdl + _DLGHDL.type), 20 / 4) < 0) {
                        Fn.V_III(ld32(dlgrel + ld32(hdl + _DLGHDL.type) * 4)).call(dlg, hdl, 1 == 0 ? 1 : 0);
                    }
                }
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_LIST) {
                    dlglist_reset(dlg, hdl);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_ITEMSETEX:
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_LIST) {
                    if (dlglist_setex(dlg, hdl, arg) != 0) {
                        drawctrls(dlg, hdl);
                    }
                }
                break;
            case Menudlg_h.DMSG_SETLISTPOS:
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_LIST) {
                    ret = lds16(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.basepos);
                    dlglist_setbasepos(dlg, hdl, arg);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_GETRECT:
                ret = hdl + _DLGHDL.rect;
                break;
            case Menudlg_h.DMSG_SETRECT:
                ret = hdl + _DLGHDL.rect;
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_TEXT && arg != 0) {
                    drawctrls(dlg, hdl);
                    copy(hdl + _DLGHDL.rect, arg, RECT_T.SIZEOF);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_SETFONT:
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_LIST) {
                    ret = dlglist_setfont(hdl, arg);
                    drawctrls(dlg, hdl);
                } else if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_TABLIST) {
                    ret = dlgtablist_setfont(hdl, arg);
                    drawctrls(dlg, hdl);
                } else if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_TEXT) {
                    ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font);
                    st32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font, arg);
                    drawctrls(dlg, hdl);
                }
                break;
            case Menudlg_h.DMSG_GETFONT:
                if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_LIST) {
                    ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dl + DLGLIST.font);
                } else if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_TABLIST) {
                    ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dtl + DLGTAB.font);
                } else if (ld32(hdl + _DLGHDL.type) == Menudlg_h.DLGTYPE_TEXT) {
                    ret = ld32(hdl + _DLGHDL.c + _DLGHDL_anon.dt + DLGTEXT.font);
                }
                break;
            }
            drawlock(1 == 0 ? 1 : 0);
        }
        return ret;
    }

    /**
     * --- page
     */
    public static void menudlg_setpage(int page) {
        int dlg = 0;
        dlg = menudlg;
        st16(dlg + _MENUDLG.page, page);
    }

    public static int mddph_cb(int vpItem, int vpArg) {
        int hdl = 0;
        int mdcb = 0;
        hdl = vpItem;
        mdcb = vpArg;
        if (ldu16(hdl + _DLGHDL.page) == ldu16(mdcb + MDCB4.page) && ((ldu16(hdl + _DLGHDL.flag) ^ ldu16(mdcb + MDCB4.flag)) & Menubase_h.MENU_DISABLE) != 0) {
            st16(hdl + _DLGHDL.flag, ldu16(hdl + _DLGHDL.flag) ^ Menubase_h.MENU_DISABLE);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void menudlg_disppagehidden(int page, int hidden) {
        final int fp = enter(16);
        int dlg = 0;
        final int mdcb = fp + 0;
        dlg = menudlg;
        st16(mdcb + MDCB4.page, page);
        st16(mdcb + MDCB4.flag, hidden != 0 ? Menubase_h.MENU_DISABLE : 0);
        Lstarray.listarray_enum(ld32(dlg + _MENUDLG.dlg), fp_mddph_cb, mdcb);
        drawlock(1 == 1 ? 1 : 0);
        drawctrls(dlg, 0);
        drawlock(1 == 0 ? 1 : 0);
        leave(fp + 16);
    }
}
