// ported from np2kai: embed/menu/dlgabout.c

package vavi.apps.np2kai2.embed.menu;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menudlg_h;
import vavi.apps.np2kai2.embed.menubase.Menures;
import vavi.apps.np2kai2.sdl.Sysmenu_res;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dlgabout.c
 */
@SuppressWarnings("unused")
public final class Dlgabout {

    private Dlgabout() {}

    public static final int DID_ICON = 9;
    public static final int DID_VER = 10;
    public static final int DID_VER2 = 11;

    public static final int res_about = alloc(4 * MENUPRM.SIZEOF, 4);

    public static final int fp_dlgabout_cmd = fn((Fn.I_III) Dlgabout::dlgabout_cmd);

    static final int s_0 = cstr("0.86.0.22");
    static final int s_1 = cstr("unknown");

    /** initial values of the static data */
    public static void init_() {
        st32(res_about + MENUPRM.type, Menudlg_h.DLGTYPE_ICON);
        st16(res_about + MENUPRM.id, DID_ICON);
        st32(res_about + MENUPRM.arg, Sysmenu_res.MICON_NP2);
        st32(res_about + MENUPRM.posx, 14);
        st32(res_about + MENUPRM.posy, 12);
        st32(res_about + MENUPRM.width, 32);
        st32(res_about + MENUPRM.height, 32);
        st32(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_VER);
        st32(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 64);
        st32(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 12);
        st32(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.width, 180);
        st32(res_about + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_VER2);
        st32(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 64);
        st32(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 24);
        st32(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.width, 180);
        st32(res_about + 2 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_OK);
        st16(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_ok);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 258);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 12);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.width, 70);
        st32(res_about + 3 * MENUPRM.SIZEOF + MENUPRM.height, 21);
    }

    public static void dlginit() {
        final int fp = enter(256);
        final int work = fp + 0;
        final int work2 = fp + 128;
        Menudlg.menudlg_appends(res_about, 4 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        Milstr.milutf8_ncpy(work, Strres.str_np2, 128 / 1);
        Milstr.milutf8_ncat(work, Strres.str_space, 128 / 1);
        Milstr.milutf8_ncat(work, s_0, 128 / 1);
        Milstr.milutf8_ncpy(work2, s_1, 128 / 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_VER, work);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_VER2, work2);
        leave(fp + 256);
    }

    public static int dlgabout_cmd(int msg, int id, int param) {
        switch (msg) {
        case Menudlg_h.DLGMSG_CREATE:
            dlginit();
            break;
        case Menudlg_h.DLGMSG_COMMAND:
            switch (id) {
            case Menubase_h.DID_OK:
                Menubase.menubase_close();
                break;
            }
            break;
        case Menudlg_h.DLGMSG_CLOSE:
            Menubase.menubase_close();
            break;
        }
        return 0;
    }
}
