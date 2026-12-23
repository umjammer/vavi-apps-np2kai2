// ported from np2kai: embed/menubase/menubase.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Rect;
import vavi.apps.np2kai2.embed.Vramhdl;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.sdl.Fontmng_h;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.sdl.Taskmng;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct.SCRNMENU;
import vavi.apps.np2kai2.struct.UNIRECT;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menubase.c
 */
@SuppressWarnings("unused")
public final class Menubase {

    private Menubase() {}

    public static int menuvram;
    public static final int menubase = alloc(MENUBASE.SIZEOF, 4);

    public static int menubase_create() {
        int mb = 0;
        mb = menubase;
        st32(mb + MENUBASE.font, Fontmng.fontmng_create(Menudeco_inc.MENU_FONTSIZE, Fontmng_h.FDAT_PROPORTIONAL, 0));
        st32(mb + MENUBASE.font2, Fontmng.fontmng_create(Menudeco_inc.MENU_FONTSIZE, 0, 0));
        Menuicon.menuicon_initialize();
        return Common_h.SUCCESS;
    }

    public static void menubase_destroy() {
        int mb = 0;
        Menuicon.menuicon_deinitialize();
        mb = menubase;
        Fontmng.fontmng_destroy(ld32(mb + MENUBASE.font2));
        Fontmng.fontmng_destroy(ld32(mb + MENUBASE.font));
        Libc.memset(mb, 0, MENUBASE.SIZEOF);
    }

    public static int menubase_open(int num) {
        final int fp = enter(16);
        int mb = 0;
        final int smenu = fp + 0;
        int hdl = 0;
        L1: {
            mb = menubase;
            menubase_close();
            if (Scrnmng.scrnmng_entermenu(smenu) != Common_h.SUCCESS) {
                break L1;
            }
            st32(mb + MENUBASE.width, ld32(smenu + SCRNMENU.width));
            st32(mb + MENUBASE.height, ld32(smenu + SCRNMENU.height));
            st32(mb + MENUBASE.bpp, ld32(smenu + SCRNMENU.bpp));
            hdl = Vramhdl.vram_create(ld32(mb + MENUBASE.width), ld32(mb + MENUBASE.height), 1 == 1 ? 1 : 0, ld32(smenu + SCRNMENU.bpp));
            menuvram = hdl;
            if (hdl == 0) {
                break L1;
            }
            Rect.unionrect_rst(mb + MENUBASE.rect);
            st32(mb + MENUBASE.num, num);
            leave(fp + 16);
            return Common_h.SUCCESS;
        }
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static void menubase_close() {
        int mb = 0;
        int hdl = 0;
        int num = 0;
        mb = menubase;
        num = ld32(mb + MENUBASE.num);
        if (num != 0) {
            st32(mb + MENUBASE.num, 0);
            if (num == 1) {
                Menusys.menusys_close();
            } else {
                Menudlg.menudlg_destroy();
            }
            hdl = menuvram;
            if (hdl != 0) {
                menubase_draw(0, 0);
                menuvram = 0;
                Vramhdl.vram_destroy(hdl);
            }
            Scrnmng.scrnmng_leavemenu();
        }
    }

    public static int menubase_moving(int x, int y, int btn) {
        int num = 0;
        num = ld32(menubase + MENUBASE.num);
        if (num == 1) {
            Menusys.menusys_moving(x, y, btn);
        } else if (num != 0) {
            Menudlg.menudlg_moving(x, y, btn);
        }
        return Common_h.SUCCESS;
    }

    public static int menubase_key(int key) {
        int num = 0;
        num = ld32(menubase + MENUBASE.num);
        if (num == 1) {
            Menusys.menusys_key(key);
        }
        return Common_h.SUCCESS;
    }

    public static void menubase_setrect(int vram, int rect) {
        final int fp = enter(16);
        final int rct = fp + 0;
        if (vram != 0) {
            if (rect == 0) {
                Vramhdl.vram_getrect(vram, rct);
            } else {
                st32(rct + RECT_T.left, ld32(vram + _VRAMHDL.posx) + ld32(rect + RECT_T.left));
                st32(rct + RECT_T.top, ld32(vram + _VRAMHDL.posy) + ld32(rect + RECT_T.top));
                st32(rct + RECT_T.right, ld32(vram + _VRAMHDL.posx) + ld32(rect + RECT_T.right));
                st32(rct + RECT_T.bottom, ld32(vram + _VRAMHDL.posy) + ld32(rect + RECT_T.bottom));
            }
            Rect.unionrect_add(menubase + MENUBASE.rect, rct);
        }
        leave(fp + 16);
    }

    public static void menubase_clrrect(int vram) {
        final int fp = enter(16);
        final int rct = fp + 0;
        if (vram != 0) {
            Vramhdl.vram_getrect(vram, rct);
            Vramhdl.vram_fillalpha(menuvram, rct, 1);
            menubase_setrect(vram, 0);
        }
        leave(fp + 16);
    }

    public static void menubase_draw(int draw, int arg) {
        int mb = 0;
        int rect = 0;
        mb = menubase;
        if (ld32(mb + MENUBASE.rect + UNIRECT.type) != 0) {
            rect = Rect.unionrect_get(mb + MENUBASE.rect);
            if (draw != 0) {
                Fn.V_III(draw).call(menuvram, rect, arg);
            }
            Scrnmng.scrnmng_menudraw(rect);
            Rect.unionrect_rst(mb + MENUBASE.rect);
        } else {
            Scrnmng.scrnmng_updatecursor();
        }
    }

    public static void menubase_proc() {
    }

    public static void menubase_modalproc() {
        while (Taskmng.taskmng_sleep(5) != 0 && menuvram != 0) {
        }
    }
}
