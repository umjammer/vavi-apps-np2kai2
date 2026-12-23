// ported from np2kai: embed/menu/dlgscr.c

package vavi.apps.np2kai2.embed.menu;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menudlg_h;
import vavi.apps.np2kai2.embed.menubase.Menures;
import vavi.apps.np2kai2.io.Gdc;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.TABLISTS;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.vram.Palettes;
import vavi.apps.np2kai2.vram.Scrndraw;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dlgscr.c
 */
@SuppressWarnings("unused")
public final class Dlgscr {

    private Dlgscr() {}

    public static final int DID_TAB = 9;
    public static final int DID_LCD = 10;
    public static final int DID_LCDX = 11;
    public static final int DID_SKIPLINE = 12;
    public static final int DID_SKIPLIGHT = 13;
    public static final int DID_LIGHTSTR = 14;
    public static final int DID_GDC7220 = 15;
    public static final int DID_GDC72020 = 16;
    public static final int DID_GRCGNON = 17;
    public static final int DID_GRCG = 18;
    public static final int DID_GRCG2 = 19;
    public static final int DID_EGC = 20;
    public static final int DID_PC980124 = 21;
    public static final int DID_TRAMWAIT = 22;
    public static final int DID_TRAMSTR = 23;
    public static final int DID_VRAMWAIT = 24;
    public static final int DID_VRAMSTR = 25;
    public static final int DID_GRCGWAIT = 26;
    public static final int DID_GRCGSTR = 27;
    public static final int DID_REALPAL = 28;
    public static final int DID_REALPALSTR = 29;

    public static final int str_video = alloc(6, 4);
    public static final int str_lcd = alloc(23, 4);
    public static final int str_lcdx = alloc(8, 4);
    public static final int str_skipline = alloc(23, 4);
    public static final int str_skiplght = alloc(6, 4);
    public static final int str_chip = alloc(5, 4);
    public static final int str_gdc = alloc(4, 4);
    public static final int str_gdc0 = alloc(8, 4);
    public static final int str_gdc1 = alloc(9, 4);
    public static final int str_grcg = alloc(16, 4);
    public static final int str_grcg0 = alloc(5, 4);
    public static final int str_grcg1 = alloc(5, 4);
    public static final int str_grcg2 = alloc(6, 4);
    public static final int str_grcg3 = alloc(4, 4);
    public static final int str_pc980124 = alloc(28, 4);
    public static final int str_timing = alloc(7, 4);
    public static final int str_tram = alloc(6, 4);
    public static final int str_vram = alloc(6, 4);
    public static final int str_clock = alloc(6, 4);
    public static final int str_realpal = alloc(20, 4);
    public static final int res_scr0 = alloc(3 * MENUPRM.SIZEOF, 4);
    public static final int res_scr1 = alloc(6 * MENUPRM.SIZEOF, 4);
    public static final int res_scr2 = alloc(9 * MENUPRM.SIZEOF, 4);
    public static final int res_scr3 = alloc(15 * MENUPRM.SIZEOF, 4);
    public static final int gdcchip = alloc(8, 4);
    public static final int tablist = alloc(3 * TABLISTS.SIZEOF, 4);

    public static final int fp_dlgscr_cmd = fn((Fn.I_III) Dlgscr::dlgscr_cmd);

    /** initial values of the static data */
    public static void init_() {
        stz(str_video, "Video");
        stz(str_lcd, "Liquid Crystal Display");
        stz(str_lcdx, "Reverse");
        stz(str_skipline, "Use skipline revisions");
        stz(str_skiplght, "Ratio");
        stz(str_chip, "Chip");
        stz(str_gdc, "GDC");
        stz(str_gdc0, "uPD7220");
        stz(str_gdc1, "uPD72020");
        stz(str_grcg, "Graphic Charger");
        stz(str_grcg0, "None");
        stz(str_grcg1, "GRCG");
        stz(str_grcg2, "GRCG+");
        stz(str_grcg3, "EGC");
        stz(str_pc980124, "Enable 16color (PC-9801-24)");
        stz(str_timing, "Timing");
        stz(str_tram, "T-RAM");
        stz(str_vram, "V-RAM");
        stz(str_clock, "clock");
        stz(str_realpal, "RealPalettes Adjust");
        st32(res_scr0 + MENUPRM.type, Menudlg_h.DLGTYPE_TABLIST);
        st16(res_scr0 + MENUPRM.id, DID_TAB);
        st32(res_scr0 + MENUPRM.posx, 7);
        st32(res_scr0 + MENUPRM.posy, 6);
        st32(res_scr0 + MENUPRM.width, 379);
        st32(res_scr0 + MENUPRM.height, 196);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_OK);
        st16(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_ok);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 204);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 208);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_scr0 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_CANCEL);
        st16(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_cancel);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 299);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 208);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_scr0 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        st32(res_scr1 + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_scr1 + MENUPRM.id, DID_LCD);
        st16(res_scr1 + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr1 + MENUPRM.arg, str_lcd);
        st32(res_scr1 + MENUPRM.posx, 25);
        st32(res_scr1 + MENUPRM.posy, 40);
        st32(res_scr1 + MENUPRM.width, 358);
        st32(res_scr1 + MENUPRM.height, 13);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_LCDX);
        st16(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, str_lcdx);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 46);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 64);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 337);
        st32(res_scr1 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_SKIPLINE);
        st16(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.arg, str_skipline);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 25);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 88);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 358);
        st32(res_scr1 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.arg, str_skiplght);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 46);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.width, 40);
        st32(res_scr1 + 3 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.id, DID_SKIPLIGHT);
        st16(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 255 << 16);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 92);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 110);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.width, 160);
        st32(res_scr1 + 4 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.id, DID_LIGHTSTR);
        st32(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.posx, 264);
        st32(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.width, 26);
        st32(res_scr1 + 5 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + MENUPRM.type, Menudlg_h.DLGTYPE_FRAME);
        st16(res_scr2 + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr2 + MENUPRM.arg, str_gdc);
        st32(res_scr2 + MENUPRM.posx, 25);
        st32(res_scr2 + MENUPRM.posy, 39);
        st32(res_scr2 + MENUPRM.width, 214);
        st32(res_scr2 + MENUPRM.height, 42);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_GDC7220);
        st16(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, str_gdc0);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 47);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 58);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 90);
        st32(res_scr2 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_GDC72020);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.arg, str_gdc1);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 138);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 58);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 90);
        st32(res_scr2 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_FRAME);
        st16(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 25);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 90);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.width, 273);
        st32(res_scr2 + 3 * MENUPRM.SIZEOF + MENUPRM.height, 42);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.id, DID_GRCGNON);
        st16(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg0);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 47);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_scr2 + 4 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.id, DID_GRCG);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg1);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.posx, 107);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_scr2 + 5 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.id, DID_GRCG2);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg2);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.posx, 167);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.width, 69);
        st32(res_scr2 + 6 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.id, DID_EGC);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg3);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.posx, 236);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.posy, 109);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_scr2 + 7 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.id, DID_PC980124);
        st16(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.arg, str_pc980124);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.posx, 39);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.posy, 148);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.width, 224);
        st32(res_scr2 + 8 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + MENUPRM.arg, str_tram);
        st32(res_scr3 + MENUPRM.posx, 24);
        st32(res_scr3 + MENUPRM.posy, 41);
        st32(res_scr3 + MENUPRM.width, 60);
        st32(res_scr3 + MENUPRM.height, 13);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_TRAMWAIT);
        st16(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 48 << 16);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 42);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.width, 130);
        st32(res_scr3 + 1 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_TRAMSTR);
        st32(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 234);
        st32(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 41);
        st32(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.width, 28);
        st32(res_scr3 + 2 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.arg, str_clock);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 268);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 41);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_scr3 + 3 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.arg, str_vram);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 24);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 65);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_scr3 + 4 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.id, DID_VRAMWAIT);
        st16(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 48 << 16);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.posy, 66);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.width, 130);
        st32(res_scr3 + 5 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.id, DID_VRAMSTR);
        st32(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.posx, 234);
        st32(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.posy, 65);
        st32(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.width, 28);
        st32(res_scr3 + 6 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.arg, str_clock);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.posx, 268);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.posy, 65);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_scr3 + 7 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.arg, str_grcg1);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.posx, 24);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.posy, 89);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_scr3 + 8 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.id, DID_GRCGWAIT);
        st16(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 48 << 16);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.posy, 90);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.width, 130);
        st32(res_scr3 + 9 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.id, DID_GRCGSTR);
        st32(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.posx, 234);
        st32(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.posy, 89);
        st32(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.width, 28);
        st32(res_scr3 + 10 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.arg, str_clock);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.posx, 268);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.posy, 89);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_scr3 + 11 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.arg, str_realpal);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.posx, 24);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.posy, 116);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.width, 224);
        st32(res_scr3 + 12 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.id, DID_REALPAL);
        st16(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.arg, 0 | 64 << 16);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.posx, 86);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.posy, 137);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.width, 130);
        st32(res_scr3 + 13 * MENUPRM.SIZEOF + MENUPRM.height, 11);
        st32(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.id, DID_REALPALSTR);
        st32(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.posx, 234);
        st32(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.posy, 136);
        st32(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.width, 28);
        st32(res_scr3 + 14 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        init16(gdcchip, DID_GRCGNON, DID_GRCG, DID_GRCG2, DID_EGC);
        st32(tablist + TABLISTS.tab, str_video);
        st32(tablist + TABLISTS.prm, res_scr1);
        st32(tablist + TABLISTS.count, 6 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.tab, str_chip);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.prm, res_scr2);
        st32(tablist + 1 * TABLISTS.SIZEOF + TABLISTS.count, 9 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        st32(tablist + 2 * TABLISTS.SIZEOF + TABLISTS.tab, str_timing);
        st32(tablist + 2 * TABLISTS.SIZEOF + TABLISTS.prm, res_scr3);
        st32(tablist + 2 * TABLISTS.SIZEOF + TABLISTS.count, 15 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
    }

    public static void setpage(int page) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 3 * TABLISTS.SIZEOF / TABLISTS.SIZEOF) < 0; i++) {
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
        Menudlg.menudlg_appends(res_scr0, 3 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        tl = tablist;
        for (i = 0; Integer.compareUnsigned(i, 3 * TABLISTS.SIZEOF / TABLISTS.SIZEOF) < 0; i++, tl += TABLISTS.SIZEOF) {
            Menudlg.menudlg_setpage(i + 1 & 0xffff);
            Menudlg.menudlg_msg(Menudlg_h.DMSG_ITEMAPPEND, DID_TAB, ld32(tl + TABLISTS.tab));
            Menudlg.menudlg_appends(ld32(tl + TABLISTS.prm), ld32(tl + TABLISTS.count));
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_LCD, ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETENABLE, DID_LCDX, ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_LCDX, ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 2);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_SKIPLINE, ldu8(Pccore.np2cfg + NP2CFG.skipline));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_SKIPLIGHT, ldu16(Pccore.np2cfg + NP2CFG.skiplight));
        setintstr(DID_LIGHTSTR, ldu16(Pccore.np2cfg + NP2CFG.skiplight));
        if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) == 0) {
            Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_GDC7220, 1 == 1 ? 1 : 0);
        } else {
            Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_GDC72020, 1 == 1 ? 1 : 0);
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, ldu16(gdcchip + (ldu8(Pccore.np2cfg + NP2CFG.grcg) & 3) * 2), 1 == 1 ? 1 : 0);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_PC980124, ldu8(Pccore.np2cfg + NP2CFG.color16));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_TRAMWAIT, ldu8(Pccore.np2cfg + NP2CFG.wait_));
        setintstr(DID_TRAMSTR, ldu8(Pccore.np2cfg + NP2CFG.wait_));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_VRAMWAIT, ldu8(Pccore.np2cfg + NP2CFG.wait_ + 2));
        setintstr(DID_VRAMSTR, ldu8(Pccore.np2cfg + NP2CFG.wait_ + 2));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_GRCGWAIT, ldu8(Pccore.np2cfg + NP2CFG.wait_ + 4));
        setintstr(DID_GRCGSTR, ldu8(Pccore.np2cfg + NP2CFG.wait_ + 4));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_REALPAL, ldu8(Pccore.np2cfg + NP2CFG.realpal));
        setintstr(DID_REALPALSTR, ldu8(Pccore.np2cfg + NP2CFG.realpal) - 32);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_TAB, 0);
        setpage(0);
    }

    public static void dlgupdate() {
        final int fp = enter(16);
        int update = 0;
        int renewal = 0;
        int val = 0;
        final int value = fp + 0;
        update = 0;
        renewal = 1 == 0 ? 1 : 0;
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_SKIPLINE, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.skipline, val & 0xff);
            renewal = 1 == 1 ? 1 : 0;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_SKIPLIGHT, 0);
        if (Integer.compareUnsigned(val, 255) > 0) {
            val = 255;
        }
        if (ldu16(Pccore.np2cfg + NP2CFG.skiplight) != (val & 0xffff)) {
            st16(Pccore.np2cfg + NP2CFG.skiplight, val & 0xffff);
            renewal = 1 == 1 ? 1 : 0;
        }
        if (renewal != 0) {
            Palettes.pal_makeskiptable();
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_LCD, 0) + (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_LCDX, 0) << 1);
        if (ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.LCD_MODE, val & 0xff);
            Palettes.pal_makelcdpal();
            renewal = 1 == 1 ? 1 : 0;
        }
        if (renewal != 0) {
            Scrndraw.scrndraw_redraw();
            update |= Sysmng_h.SYS_UPDATECFG;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_GDC72020, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.uPD72020, val & 0xff);
            update |= Sysmng_h.SYS_UPDATECFG;
            Gdc.gdc_restorekacmode();
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        }
        for (val = 0; Integer.compareUnsigned(val, 3) < 0 && Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, ldu16(gdcchip + val * 2), 0) == 0; val++) {
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.grcg) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.grcg, val & 0xff);
            update |= Sysmng_h.SYS_UPDATECFG;
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_PC980124, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.color16) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.color16, val & 0xff);
            update |= Sysmng_h.SYS_UPDATECFG;
        }
        Libc.memset(value, 0, 6);
        st8(value, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_TRAMWAIT, 0) & 0xff);
        if (ldu8(value) != 0) {
            st8(value + 1, 1);
        }
        st8(value + 2, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_VRAMWAIT, 0) & 0xff);
        if (ldu8(value + 2) != 0) {
            st8(value + 3, 1);
        }
        st8(value + 4, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_GRCGWAIT, 0) & 0xff);
        if (ldu8(value + 4) != 0) {
            st8(value + 5, 1);
        }
        for (val = 0; Integer.compareUnsigned(val, 6) < 0; val++) {
            if (ldu8(Pccore.np2cfg + NP2CFG.wait_ + val) != ldu8(value + val)) {
                st8(Pccore.np2cfg + NP2CFG.wait_ + val, ldu8(value + val));
                update |= Sysmng_h.SYS_UPDATECFG;
            }
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_REALPAL, 0);
        if (ldu8(Pccore.np2cfg + NP2CFG.realpal) != (val & 0xff)) {
            st8(Pccore.np2cfg + NP2CFG.realpal, val & 0xff);
            update |= Sysmng_h.SYS_UPDATECFG;
        }
        Sysmng.sysmng_update(update);
        leave(fp + 16);
    }

    public static int dlgscr_cmd(int msg, int id, int param) {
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
            case DID_LCD:
                Menudlg.menudlg_msg(Menudlg_h.DMSG_SETENABLE, DID_LCDX, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_LCD, 0));
                break;
            case DID_SKIPLIGHT:
                setintstr(DID_LIGHTSTR, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_SKIPLIGHT, 0));
                break;
            case DID_TRAMWAIT:
                setintstr(DID_TRAMSTR, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_TRAMWAIT, 0));
                break;
            case DID_VRAMWAIT:
                setintstr(DID_VRAMSTR, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_VRAMWAIT, 0));
                break;
            case DID_GRCGWAIT:
                setintstr(DID_GRCGSTR, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_GRCGWAIT, 0));
                break;
            case DID_REALPAL:
                setintstr(DID_REALPALSTR, Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_REALPAL, 0) - 32);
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
