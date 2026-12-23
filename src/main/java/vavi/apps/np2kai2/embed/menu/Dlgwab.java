// ported from np2kai: embed/menu/dlgwab.c

package vavi.apps.np2kai2.embed.menu;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menudlg_h;
import vavi.apps.np2kai2.embed.menubase.Menures;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2WABCFG;
import vavi.apps.np2kai2.struct.TABLISTS;
import vavi.apps.np2kai2.vram.Scrndraw;
import vavi.apps.np2kai2.wab.Wab;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dlgwab.c
 */
@SuppressWarnings("unused")
public final class Dlgwab {

    private Dlgwab() {}

    public static final int DID_TAB = 9;
    public static final int DID_WAB_ASW = 10;
    public static final int DID_WAB_MT = 11;
    public static final int DID_CLGD_EN = 12;
    public static final int DID_CLGD_TYPE = 13;
    public static final int DID_CLGD_TYPESTR = 14;
    public static final int DID_CLGD_FC = 15;

    public static final int str_wab = alloc(8, 4);
    public static final int str_wab_asw = alloc(38, 4);
    public static final int str_wab_mt = alloc(18, 4);
    public static final int str_clgd = alloc(10, 4);
    public static final int str_clgd_en = alloc(18, 4);
    public static final int str_clgd_type = alloc(5, 4);
    public static final int str_clgd_fc = alloc(25, 4);
    public static final int str_cl_gd54xx_type = alloc(96, 4);
    public static final int res_wab0 = alloc(3 * MENUPRM.SIZEOF, 4);
    public static final int res_wab1 = alloc(2 * MENUPRM.SIZEOF, 4);
    public static final int res_wab2 = alloc(5 * MENUPRM.SIZEOF, 4);
    public static final int tablist = alloc(2 * TABLISTS.SIZEOF, 4);

    public static final int fp_dlgwab_cmd = fn((Fn.I_III) Dlgwab::dlgwab_cmd);

    static final int s_0 = cstr("PC-9821Bp,Bs,Be,Bf built-in");
    static final int s_1 = cstr("PC-9821Xe built-in");
    static final int s_2 = cstr("PC-9821Cb built-in");
    static final int s_3 = cstr("PC-9821Cf built-in");
    static final int s_4 = cstr("PC-9821Xe10,Xa7e,Xb10 built-in");
    static final int s_5 = cstr("PC-9821Cb2 built-in");
    static final int s_6 = cstr("PC-9821Cx2 built-in");
    static final int s_7 = cstr("PC-9821 PCI CL-GD5446 built-in");
    static final int s_8 = cstr("MELCO WAB-S");
    static final int s_9 = cstr("MELCO WSN-A2F");
    static final int s_10 = cstr("MELCO WSN-A4F");
    static final int s_11 = cstr("I-O DATA GA-98NBI/C");
    static final int s_12 = cstr("I-O DATA GA-98NBII");
    static final int s_13 = cstr("I-O DATA GA-98NBIV");
    static final int s_14 = cstr("PC-9801-96(PC-9801B3-E02)");
    static final int s_15 = cstr("Auto Select(Xe10, GA-98NBI/C), PCI");
    static final int s_16 = cstr("Auto Select(Xe10, GA-98NBII), PCI");
    static final int s_17 = cstr("Auto Select(Xe10, GA-98NBIV), PCI");
    static final int s_18 = cstr("Auto Select(Xe10, WAB-S), PCI");
    static final int s_19 = cstr("Auto Select(Xe10, WSN-A2F), PCI");
    static final int s_20 = cstr("Auto Select(Xe10, WSN-A4F), PCI");
    static final int s_21 = cstr("Auto Select(Xe10, WAB-S)");
    static final int s_22 = cstr("Auto Select(Xe10, WSN-A2F)");
    static final int s_23 = cstr("Auto Select(Xe10, WSN-A4F)");

    /** initial values of the static data */
    public static void init_() {
        stz(str_wab, "General");
        stz(str_wab_asw, "Use Analog Switch IC (No relay sound)");
        stz(str_wab_mt, "Multi Thread Mode");
        stz(str_clgd, "CL-GD54xx");
        stz(str_clgd_en, "Enabled (restart)");
        stz(str_clgd_type, "Type");
        stz(str_clgd_fc, "Use Fake Hardware Cursor");
        init32(str_cl_gd54xx_type,
                s_0, s_1, s_2, s_3, s_4, s_5, s_6, s_7, s_8, s_9, s_10, s_11, s_12, s_13, s_14, s_15,
                s_16, s_17, s_18, s_19, s_20, s_21, s_22, s_23);
        st32(res_wab0 + MENUPRM.type, Menudlg_h.DLGTYPE_TABLIST);
        st16(res_wab0 + MENUPRM.id, DID_TAB);
        st32(res_wab0 + MENUPRM.posx, 7);
        st32(res_wab0 + MENUPRM.posy, 6);
        st32(res_wab0 + MENUPRM.width, 379);
        st32(res_wab0 + MENUPRM.height, 196);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_OK);
        st16(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_ok);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 204);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 208);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_wab0 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_CANCEL);
        st16(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_cancel);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 299);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 208);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_wab0 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        st32(res_wab1 + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_wab1 + MENUPRM.id, DID_WAB_ASW);
        st16(res_wab1 + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab1 + MENUPRM.arg, str_wab_asw);
        st32(res_wab1 + MENUPRM.posx, 25);
        st32(res_wab1 + MENUPRM.posy, 40);
        st32(res_wab1 + MENUPRM.width, 358);
        st32(res_wab1 + MENUPRM.height, 13);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_WAB_MT);
        st16(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, str_wab_mt);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 25);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 64);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 358);
        st32(res_wab1 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_wab2 + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_wab2 + MENUPRM.id, DID_CLGD_EN);
        st16(res_wab2 + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab2 + MENUPRM.arg, str_clgd_en);
        st32(res_wab2 + MENUPRM.posx, 25);
        st32(res_wab2 + MENUPRM.posy, 40);
        st32(res_wab2 + MENUPRM.width, 358);
        st32(res_wab2 + MENUPRM.height, 13);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, str_clgd_type);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 25);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 64);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 358);
        st32(res_wab2 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLGD_TYPE);
        st16(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 14 << 16);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 66);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 130);
        st32(res_wab2 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLGD_TYPESTR);
        st32(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 88);
        st32(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.width, 250);
        st32(res_wab2 + 3 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLGD_FC);
        st16(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.arg, str_clgd_fc);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 25);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 112);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.width, 358);
        st32(res_wab2 + 4 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(tablist + TABLISTS.tab, str_wab);
        st32(tablist + TABLISTS.prm, res_wab1);
        st32(tablist + TABLISTS.count, 2 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.tab, str_clgd);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.prm, res_wab2);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.count, 5 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
    }

    public static void setpage(int page) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 2 * TABLISTS.SIZEOF / TABLISTS.SIZEOF) < 0; i++) {
            Menudlg.menudlg_disppagehidden(i + 1 & 0xffff, i != page ? 1 : 0);
        }
    }

    public static void setintstr(int id, int val) {
        final int fp = enter(64);
        final int buf = fp + 0;
        Libc.snprintf(buf, 64, Strres.str_d, va(val));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, id, buf);
        leave(fp + 64);
    }

    public static void dlginit() {
        int i = 0;
        int tl = 0;
        int type = 0;
        switch (ldu16(Pccore.np2cfg + NP2CFG.gd5430type)) {
        case 0x50:
            type = 0;
            break;
        case 0x58:
            type = 1;
            break;
        case 0x59:
            type = 2;
            break;
        case 0x5A:
            type = 3;
            break;
        case 0x5B:
            type = 4;
            break;
        case 0x5C:
            type = 5;
            break;
        case 0x5D:
            type = 6;
            break;
        case 0xA0:
            type = 7;
            break;
        case 0x100:
            type = 8;
            break;
        case 0x101:
            type = 9;
            break;
        case 0x102:
            type = 10;
            break;
        case 0x200:
            type = 11;
            break;
        case 0x201:
            type = 12;
            break;
        case 0x202:
            type = 13;
            break;
        case 0x60:
            type = 14;
            break;
        case 0xFFF7:
            type = 15;
            break;
        case 0xFFF8:
            type = 16;
            break;
        case 0xFFF9:
            type = 17;
            break;
        case 0xFFFA:
            type = 18;
            break;
        case 0xFFFC:
            type = 19;
            break;
        case 0xFFFB:
            type = 20;
            break;
        case 0xFFFD:
            type = 21;
            break;
        case 0xFFFE:
            type = 22;
            break;
        case 0xFFFF:
            type = 23;
            break;
        }
        Menudlg.menudlg_appends(res_wab0, 3 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        tl = tablist;
        for (i = 0; Integer.compareUnsigned(i, 2 * TABLISTS.SIZEOF / TABLISTS.SIZEOF) < 0; i++, tl += TABLISTS.SIZEOF) {
            Menudlg.menudlg_setpage(i + 1 & 0xffff);
            Menudlg.menudlg_msg(Menudlg_h.DMSG_ITEMAPPEND, DID_TAB, ld32(tl + TABLISTS.tab));
            Menudlg.menudlg_appends(ld32(tl + TABLISTS.prm), ld32(tl + TABLISTS.count));
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_WAB_ASW, ldu8(Pccore.np2cfg + NP2CFG.wabasw) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_WAB_MT, ld32(Wab.np2wabcfg + NP2WABCFG.multithread) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETENABLE, DID_WAB_MT, 0);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_CLGD_EN, ldu8(Pccore.np2cfg + NP2CFG.usegd5430) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_CLGD_TYPE, type);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_CLGD_TYPESTR, ld32(str_cl_gd54xx_type + type * 4));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_CLGD_FC, ldu8(Pccore.np2cfg + NP2CFG.gd5430fakecur) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_TAB, 0);
        setpage(0);
    }

    public static void dlgupdate() {
        int update = 0;
        int renewal = 0;
        int val = 0;
        int type = 0;
        update = 0;
        renewal = 1 == 0 ? 1 : 0;
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_WAB_ASW, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.wabasw) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.wabasw, val & 0xff);
            renewal = 1 == 1 ? 1 : 0;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_WAB_MT, 0);
        if (ld32(Wab.np2wabcfg + NP2WABCFG.multithread) != (val & 0xff)) {
            st32(Wab.np2wabcfg + NP2WABCFG.multithread, val & 0xff);
            renewal = 1 == 1 ? 1 : 0;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLGD_EN, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.usegd5430) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.usegd5430, val & 0xff);
            renewal = 1 == 1 ? 1 : 0;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLGD_TYPE, 0);
        if (Integer.compareUnsigned(val, 14) > 0) {
            val = 14;
        }
        switch (val) {
        case 0:
            type = 0x50;
            break;
        case 1:
            type = 0x58;
            break;
        case 2:
            type = 0x59;
            break;
        case 3:
            type = 0x5A;
            break;
        case 4:
            type = 0x5B;
            break;
        case 5:
            type = 0x5C;
            break;
        case 6:
            type = 0x5D;
            break;
        case 7:
            type = 0xA0;
            break;
        case 8:
            type = 0x100;
            break;
        case 9:
            type = 0x101;
            break;
        case 10:
            type = 0x102;
            break;
        case 11:
            type = 0x200;
            break;
        case 12:
            type = 0x201;
            break;
        case 13:
            type = 0x202;
            break;
        case 14:
            type = 0x60;
            break;
        case 15:
            type = 0xFFF7;
            break;
        case 16:
            type = 0xFFF8;
            break;
        case 17:
            type = 0xFFF9;
            break;
        case 18:
            type = 0xFFFA;
            break;
        case 19:
            type = 0xFFFC;
            break;
        case 20:
            type = 0xFFFB;
            break;
        case 21:
            type = 0xFFFD;
            break;
        case 22:
            type = 0xFFFE;
            break;
        case 23:
            type = 0xFFFF;
            break;
        }
        if (ldu16(Pccore.np2cfg + NP2CFG.gd5430type) != (type & 0xffff)) {
            st16(Pccore.np2cfg + NP2CFG.gd5430type, type & 0xffff);
            renewal = 1 == 1 ? 1 : 0;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLGD_FC, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.gd5430fakecur) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.gd5430fakecur, val & 0xff);
            renewal = 1 == 1 ? 1 : 0;
        }
        if (renewal != 0) {
            Scrndraw.scrndraw_redraw();
            update |= Sysmng_h.SYS_UPDATECFG;
        }
        Sysmng.sysmng_update(update);
    }

    public static int dlgwab_cmd(int msg, int id, int param) {
        switch (msg) {
        case Menudlg_h.DLGMSG_CREATE:
            dlginit();
            break;
        case Menudlg_h.DLGMSG_COMMAND:
            switch (id) {
            case Menubase_h.DID_OK:
                dlgupdate();
                Menubase.menubase_close();
                break;
            case Menubase_h.DID_CANCEL:
                Menubase.menubase_close();
                break;
            case DID_TAB:
                setpage(Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_TAB, 0));
                break;
            case DID_CLGD_TYPE:
                Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_CLGD_TYPESTR, ld32(str_cl_gd54xx_type + Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLGD_TYPE, 0) * 4));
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
