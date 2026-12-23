// ported from np2kai: embed/menu/dlgcfg.c

package vavi.apps.np2kai2.embed.menu;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menudlg_h;
import vavi.apps.np2kai2.embed.menubase.Menures;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Np2;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dlgcfg.c
 */
@SuppressWarnings("unused")
public final class Dlgcfg {

    private Dlgcfg() {}

    public static final int DID_CLOCK1 = 9;
    public static final int DID_CLOCK2 = 10;
    public static final int DID_MULTIPLE = 11;
    public static final int DID_MULSTR = 12;
    public static final int DID_CLOCKSTR = 13;
    public static final int DID_MODELVM = 14;
    public static final int DID_MODELVX = 15;
    public static final int DID_MODELEPSON = 16;
    public static final int DID_RATE11 = 17;
    public static final int DID_RATE22 = 18;
    public static final int DID_RATE44 = 19;
    public static final int DID_BUFFER = 20;
    public static final int DID_BUFSTR = 21;
    public static final int DID_RESUME = 22;

    public static final int str_cpu = alloc(4, 4);
    public static final int str_base = alloc(5, 4);
    public static final int str_2mhz = alloc(10, 4);
    public static final int str_2halfmhz = alloc(10, 4);
    public static final int str_mul = alloc(9, 4);
    public static final int str_arch = alloc(13, 4);
    public static final int str_vm = alloc(10, 4);
    public static final int str_vx = alloc(10, 4);
    public static final int str_epson = alloc(7, 4);
    public static final int str_sound = alloc(6, 4);
    public static final int str_rate = alloc(5, 4);
    public static final int str_11khz = alloc(6, 4);
    public static final int str_22khz = alloc(6, 4);
    public static final int str_44khz = alloc(6, 4);
    public static final int str_buffer = alloc(7, 4);
    public static final int res_cfg = alloc(23 * MENUPRM.SIZEOF, 4);
    public static final int str_mulfmt = alloc(4, 4);
    public static final int str_clockfmt = alloc(12, 4);
    public static final int str_buffmt = alloc(5, 4);

    public static final int fp_dlgcfg_cmd = fn((Fn.I_III) Dlgcfg::dlgcfg_cmd);

    /** initial values of the static data */
    public static void init_() {
        stz(str_cpu, "CPU");
        stz(str_base, "Base");
        stz(str_2mhz, "1.9968MHz");
        stz(str_2halfmhz, "2.4576MHz");
        stz(str_mul, "Multiple");
        stz(str_arch, "Architecture");
        stz(str_vm, "PC-9801VM");
        stz(str_vx, "PC-9801VX");
        stz(str_epson, "PC-286");
        stz(str_sound, "Sound");
        stz(str_rate, "Rate");
        stz(str_11khz, "11KHz");
        stz(str_22khz, "22KHz");
        stz(str_44khz, "44KHz");
        stz(str_buffer, "Buffer");
        st32(res_cfg + MENUPRM.type, Menudlg_h.DLGTYPE_FRAME);
        st16(res_cfg + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + MENUPRM.arg, str_cpu);
        st32(res_cfg + MENUPRM.posx, 8);
        st32(res_cfg + MENUPRM.posy, 7);
        st32(res_cfg + MENUPRM.width, 202);
        st32(res_cfg + MENUPRM.height, 69);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.arg, str_base);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 20);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 24);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.width, 28);
        st32(res_cfg + 1 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLOCK1);
        st16(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.arg, str_2mhz);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 52);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 24);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.width, 78);
        st32(res_cfg + 2 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLOCK2);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.arg, str_2halfmhz);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 130);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 24);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.width, 78);
        st32(res_cfg + 3 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.arg, str_mul);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 20);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 45);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.width, 64);
        st32(res_cfg + 4 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.id, DID_MULTIPLE);
        st16(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.arg, 1 | 42 << 16);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.posx, 84);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.posy, 45);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.width, 80);
        st32(res_cfg + 5 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.id, DID_MULSTR);
        st32(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.posx, 172);
        st32(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.posy, 45);
        st32(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.width, 32);
        st32(res_cfg + 6 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.id, DID_CLOCKSTR);
        st32(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.posx, 124);
        st32(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.posy, 59);
        st32(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.width, 80);
        st32(res_cfg + 7 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_FRAME);
        st16(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.arg, str_arch);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.posx, 8);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.posy, 83);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.width, 288);
        st32(res_cfg + 8 * MENUPRM.SIZEOF + MENUPRM.height, 38);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.id, DID_MODELVM);
        st16(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.arg, str_vm);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.posx, 20);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.posy, 100);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.width, 98);
        st32(res_cfg + 9 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.id, DID_MODELVX);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.arg, str_vx);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.posx, 120);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.posy, 100);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.width, 98);
        st32(res_cfg + 10 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.id, DID_MODELEPSON);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.arg, str_epson);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.posx, 220);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.posy, 100);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.width, 60);
        st32(res_cfg + 11 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_FRAME);
        st16(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.arg, str_sound);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.posx, 8);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.posy, 128);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.width, 288);
        st32(res_cfg + 12 * MENUPRM.SIZEOF + MENUPRM.height, 60);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.arg, str_rate);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.posx, 20);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.posy, 145);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_cfg + 13 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.id, DID_RATE11);
        st16(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.arg, str_11khz);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.posx, 68);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.posy, 145);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.width, 66);
        st32(res_cfg + 14 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.id, DID_RATE22);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.arg, str_22khz);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.posx, 134);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.posy, 145);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.width, 66);
        st32(res_cfg + 15 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RADIO);
        st16(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.id, DID_RATE44);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.arg, str_44khz);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.posx, 200);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.posy, 145);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.width, 66);
        st32(res_cfg + 16 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.arg, str_buffer);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.posx, 20);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.posy, 165);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_cfg + 17 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_SLIDER);
        st16(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.id, DID_BUFFER);
        st16(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.flg, Menudlg_h.MSS_BOTH | Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.arg, 20 | 1000 << 16);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.posx, 68);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.posy, 165);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.width, 160);
        st32(res_cfg + 18 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_RTEXT);
        st16(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.id, DID_BUFSTR);
        st32(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.posx, 228);
        st32(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.posy, 165);
        st32(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.width, 48);
        st32(res_cfg + 19 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_CHECK);
        st16(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.id, DID_RESUME);
        st16(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.arg, Strres.str_resume);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.posx, 8);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.posy, 197);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.width, 288);
        st32(res_cfg + 20 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_OK);
        st16(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_ok);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.posx, 218);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.posy, 13);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.width, 77);
        st32(res_cfg + 21 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_CANCEL);
        st16(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_cancel);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.posx, 218);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.posy, 38);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.width, 77);
        st32(res_cfg + 22 * MENUPRM.SIZEOF + MENUPRM.height, 21);
        stz(str_mulfmt, "x%u");
        stz(str_clockfmt, "%2u.%.4uMHz");
        stz(str_buffmt, "%ums");
    }

    public static void setmulstr() {
        final int fp = enter(32);
        int multiple = 0;
        final int work = fp + 0;
        multiple = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_MULTIPLE, 0);
        if (Integer.compareUnsigned(multiple, 1) < 0) {
            multiple = 1;
        } else if (Integer.compareUnsigned(multiple, 100) > 0) {
            multiple = 100;
        }
        Libc.snprintf(work, 32, str_mulfmt, va(multiple));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_MULSTR, work);
        leave(fp + 32);
    }

    public static void setclockstr() {
        final int fp = enter(32);
        int clock = 0;
        int multiple = 0;
        final int work = fp + 0;
        if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLOCK1, 0) != 0) {
            clock = Pccore_h.PCBASECLOCK20 / 100;
        } else {
            clock = Pccore_h.PCBASECLOCK25 / 100;
        }
        multiple = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_MULTIPLE, 0);
        if (Integer.compareUnsigned(multiple, 1) < 0) {
            multiple = 1;
        } else if (Integer.compareUnsigned(multiple, 100) > 0) {
            multiple = 100;
        }
        clock *= multiple;
        Libc.snprintf(work, 32, str_clockfmt, va(Integer.divideUnsigned(clock, 10000), Integer.remainderUnsigned(clock, 10000)));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_CLOCKSTR, work);
        leave(fp + 32);
    }

    public static void setbufstr() {
        final int fp = enter(32);
        int val = 0;
        final int work = fp + 0;
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_BUFFER, 0);
        if (Integer.compareUnsigned(val, 20) < 0) {
            val = 20;
        } else if (Integer.compareUnsigned(val, 1000) > 0) {
            val = 1000;
        }
        Libc.snprintf(work, 32, str_buffmt, va(val));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_BUFSTR, work);
        leave(fp + 32);
    }

    public static void dlginit() {
        int id = 0;
        Menudlg.menudlg_appends(res_cfg, 23 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        if (Integer.compareUnsigned(ld32(Pccore.np2cfg + NP2CFG.baseclock), (Pccore_h.PCBASECLOCK25 + Pccore_h.PCBASECLOCK20) / 2) < 0) {
            id = DID_CLOCK1;
        } else {
            id = DID_CLOCK2;
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, id, 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_MULTIPLE, ld32(Pccore.np2cfg + NP2CFG.multiple));
        if (Milstr.milutf8_cmp(Pccore.np2cfg + NP2CFG.model, Strres.str_VM) == 0) {
            id = DID_MODELVM;
        } else if (Milstr.milutf8_cmp(Pccore.np2cfg + NP2CFG.model, Strres.str_EPSON) == 0) {
            id = DID_MODELEPSON;
        } else {
            id = DID_MODELVX;
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, id, 1);
        if (Integer.compareUnsigned(ld32(Pccore.np2cfg + NP2CFG.samplingrate), (11025 + 22050) / 2) < 0) {
            id = DID_RATE11;
        } else if (Integer.compareUnsigned(ld32(Pccore.np2cfg + NP2CFG.samplingrate), (22050 + 44100) / 2) < 0) {
            id = DID_RATE22;
        } else {
            id = DID_RATE44;
        }
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, id, 1);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_BUFFER, ldu16(Pccore.np2cfg + NP2CFG.delayms));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETVAL, DID_RESUME, ldu8(Np2.np2oscfg + NP2OSCFG.resume));
        setmulstr();
        setclockstr();
        setbufstr();
    }

    public static void dlgupdate() {
        int update = 0;
        int val = 0;
        int str = 0;
        update = 0;
        if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_CLOCK1, 0) != 0) {
            val = Pccore_h.PCBASECLOCK20;
        } else {
            val = Pccore_h.PCBASECLOCK25;
        }
        if (ld32(Pccore.np2cfg + NP2CFG.baseclock) != val) {
            st32(Pccore.np2cfg + NP2CFG.baseclock, val);
            update |= Sysmng_h.SYS_UPDATECFG | Sysmng_h.SYS_UPDATECLOCK;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_MULTIPLE, 0);
        if (Integer.compareUnsigned(val, 1) < 0) {
            val = 1;
        } else if (Integer.compareUnsigned(val, 32) > 0) {
            val = 32;
        }
        if (ld32(Pccore.np2cfg + NP2CFG.multiple) != val) {
            st32(Pccore.np2cfg + NP2CFG.multiple, val);
            update |= Sysmng_h.SYS_UPDATECFG | Sysmng_h.SYS_UPDATECLOCK;
        }
        if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_MODELVM, 0) != 0) {
            str = Strres.str_VM;
        } else if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_MODELEPSON, 0) != 0) {
            str = Strres.str_EPSON;
        } else {
            str = Strres.str_VX;
        }
        if (Milstr.milutf8_cmp(Pccore.np2cfg + NP2CFG.model, str) != 0) {
            Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.model, str, 8 / 1);
            update |= Sysmng_h.SYS_UPDATECFG;
        }
        if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_RATE11, 0) != 0) {
            val = 11025;
        } else if (Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_RATE44, 0) != 0) {
            val = 44100;
        } else {
            val = 22050;
        }
        if (ld32(Pccore.np2cfg + NP2CFG.samplingrate) != val) {
            st32(Pccore.np2cfg + NP2CFG.samplingrate, val);
            update |= Sysmng_h.SYS_UPDATECFG | Sysmng_h.SYS_UPDATERATE;
            Pccore.soundrenewal = 1;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_BUFFER, 0);
        if (Integer.compareUnsigned(val, 20) < 0) {
            val = 20;
        } else if (Integer.compareUnsigned(val, 1000) > 0) {
            val = 1000;
        }
        if (ldu16(Pccore.np2cfg + NP2CFG.delayms) != (val & 0xffff)) {
            st16(Pccore.np2cfg + NP2CFG.delayms, val & 0xffff);
            update |= Sysmng_h.SYS_UPDATECFG | Sysmng_h.SYS_UPDATESBUF;
            Pccore.soundrenewal = 1;
        }
        val = Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_RESUME, 0);
        if (ldu8(Np2.np2oscfg + NP2OSCFG.resume) != (val & 0xff)) {
            st8(Np2.np2oscfg + NP2OSCFG.resume, val & 0xff);
            update |= Sysmng_h.SYS_UPDATEOSCFG;
        }
        Sysmng.sysmng_update(update);
    }

    public static int dlgcfg_cmd(int msg, int id, int param) {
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
            case DID_CLOCK1:
            case DID_CLOCK2:
                setclockstr();
                break;
            case DID_MULTIPLE:
                setmulstr();
                setclockstr();
                break;
            case DID_BUFFER:
                setbufstr();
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
