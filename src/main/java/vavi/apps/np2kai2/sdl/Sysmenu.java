// ported from np2kai: sdl/sysmenu.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Mpu98ii;
import vavi.apps.np2kai2.cbus.Pc9861k;
import vavi.apps.np2kai2.cbus.Smpu98;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menu.Dlgabout;
import vavi.apps.np2kai2.embed.menu.Dlgabout_h;
import vavi.apps.np2kai2.embed.menu.Dlgcfg;
import vavi.apps.np2kai2.embed.menu.Dlgcfg_h;
import vavi.apps.np2kai2.embed.menu.Dlgscr;
import vavi.apps.np2kai2.embed.menu.Dlgscr_h;
import vavi.apps.np2kai2.embed.menu.Dlgwab;
import vavi.apps.np2kai2.embed.menu.Dlgwab_h;
import vavi.apps.np2kai2.embed.menu.Filesel;
import vavi.apps.np2kai2.embed.menu.Menustr;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menuicon;
import vavi.apps.np2kai2.embed.menubase.Menusys;
import vavi.apps.np2kai2.embed.menubase.Menusys_h;
import vavi.apps.np2kai2.fdd.Diskdrv;
import vavi.apps.np2kai2.font.Font;
import vavi.apps.np2kai2.io.Serial;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.struct.MSYSITEM;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.vram.Scrnsave;
import vavi.apps.np2kai2.vram.Scrnsave_h;
import vavi.apps.np2kai2.vram.Videofilter;
import vavi.apps.np2kai2.wab.Wab;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sysmenu.c
 */
@SuppressWarnings("unused")
public final class Sysmenu {

    private Sysmenu() {}

    public static int bmpno = 0;

    public static final int fp_sys_cmd = fn((Fn.V_I) Sysmenu::sys_cmd);

    static final int s_0 = cstr("s00");
    static final int s_1 = cstr("s01");
    static final int s_2 = cstr("s02");
    static final int s_3 = cstr("s03");
    static final int s_4 = cstr("s04");
    static final int s_5 = cstr("s05");
    static final int s_6 = cstr("s06");
    static final int s_7 = cstr("s07");
    static final int s_8 = cstr("s08");
    static final int s_9 = cstr("s09");
    static final int s_10 = cstr("Status Load");
    static final int s_11 = cstr("%s%06d.bmp");

    public static void sys_cmd(int id) {
        final int fp = enter(4096);
        int update = 0;
        update = 0;
        switch (id) {
        case Sysmenu_res.MID_RESET:
            Kbtrans.sdlkbd_reset();
            Pccore.pccore_cfgupdate();
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_CDWAIT) != 0) {
                Nevent.nevent_forceexecute(Nevent_h.NEVENT_CDWAIT);
            }
            Pccore.pccore_reset();
            break;
        case Sysmenu_res.MID_CONFIG:
            Menudlg.menudlg_create(Dlgcfg_h.DLGCFG_WIDTH, Dlgcfg_h.DLGCFG_HEIGHT, Menustr.mstr_cfg, Dlgcfg.fp_dlgcfg_cmd);
            break;
        case Sysmenu_res.MID_SAVESTAT0:
            Np2.flagsave(s_0);
            break;
        case Sysmenu_res.MID_SAVESTAT1:
            Np2.flagsave(s_1);
            break;
        case Sysmenu_res.MID_SAVESTAT2:
            Np2.flagsave(s_2);
            break;
        case Sysmenu_res.MID_SAVESTAT3:
            Np2.flagsave(s_3);
            break;
        case Sysmenu_res.MID_SAVESTAT4:
            Np2.flagsave(s_4);
            break;
        case Sysmenu_res.MID_SAVESTAT5:
            Np2.flagsave(s_5);
            break;
        case Sysmenu_res.MID_SAVESTAT6:
            Np2.flagsave(s_6);
            break;
        case Sysmenu_res.MID_SAVESTAT7:
            Np2.flagsave(s_7);
            break;
        case Sysmenu_res.MID_SAVESTAT8:
            Np2.flagsave(s_8);
            break;
        case Sysmenu_res.MID_SAVESTAT9:
            Np2.flagsave(s_9);
            break;
        case Sysmenu_res.MID_LOADSTAT0:
            Np2.flagload(s_0, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT1:
            Np2.flagload(s_1, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT2:
            Np2.flagload(s_2, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT3:
            Np2.flagload(s_3, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT4:
            Np2.flagload(s_4, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT5:
            Np2.flagload(s_5, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT6:
            Np2.flagload(s_6, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT7:
            Np2.flagload(s_7, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT8:
            Np2.flagload(s_8, s_10, 1 == 1 ? 1 : 0);
            break;
        case Sysmenu_res.MID_LOADSTAT9:
            Np2.flagload(s_9, s_10, 1 == 1 ? 1 : 0);
            break;
            // SUPPORT_STATSAVE
        case Sysmenu_res.MID_FDD1OPEN:
            Filesel.filesel_fdd(0);
            break;
        case Sysmenu_res.MID_FDD1EJECT:
            Diskdrv.diskdrv_setfddex(0, 0, Common_h.FTYPE_NONE, 0);
            break;
        case Sysmenu_res.MID_FDD2OPEN:
            Filesel.filesel_fdd(1);
            break;
        case Sysmenu_res.MID_FDD2EJECT:
            Diskdrv.diskdrv_setfddex(1, 0, Common_h.FTYPE_NONE, 0);
            break;
        case Sysmenu_res.MID_FDD3OPEN:
            Filesel.filesel_fdd(2);
            break;
        case Sysmenu_res.MID_FDD3EJECT:
            Diskdrv.diskdrv_setfddex(2, 0, Common_h.FTYPE_NONE, 0);
            break;
        case Sysmenu_res.MID_FDD4OPEN:
            Filesel.filesel_fdd(3);
            break;
        case Sysmenu_res.MID_FDD4EJECT:
            Diskdrv.diskdrv_setfddex(3, 0, Common_h.FTYPE_NONE, 0);
            break;
        case Sysmenu_res.MID_IDE1OPEN:
            Filesel.filesel_hdd(0x00);
            break;
        case Sysmenu_res.MID_IDE1EJECT:
            Diskdrv.diskdrv_setsxsi(0x00, 0);
            break;
        case Sysmenu_res.MID_IDE2OPEN:
            Filesel.filesel_hdd(0x01);
            break;
        case Sysmenu_res.MID_IDE2EJECT:
            Diskdrv.diskdrv_setsxsi(0x01, 0);
            break;
        case Sysmenu_res.MID_IDECDOPEN:
            Filesel.filesel_hdd(0x02);
            break;
        case Sysmenu_res.MID_IDECDEJECT:
            Diskdrv.diskdrv_setsxsi(0x02, 0);
            break;
        case Sysmenu_res.MID_SCSI0OPEN:
            Filesel.filesel_hdd(0x20);
            break;
        case Sysmenu_res.MID_SCSI0EJECT:
            Diskdrv.diskdrv_setsxsi(0x20, 0);
            break;
        case Sysmenu_res.MID_SCSI1OPEN:
            Filesel.filesel_hdd(0x21);
            break;
        case Sysmenu_res.MID_SCSI1EJECT:
            Diskdrv.diskdrv_setsxsi(0x21, 0);
            break;
        case Sysmenu_res.MID_SCSI2OPEN:
            Filesel.filesel_hdd(0x22);
            break;
        case Sysmenu_res.MID_SCSI2EJECT:
            Diskdrv.diskdrv_setsxsi(0x22, 0);
            break;
        case Sysmenu_res.MID_SCSI3OPEN:
            Filesel.filesel_hdd(0x23);
            break;
        case Sysmenu_res.MID_SCSI3EJECT:
            Diskdrv.diskdrv_setsxsi(0x23, 0);
            break;
        case Sysmenu_res.MID_FULLSCREEN:
            Np2.changescreen(Np2.scrnmode | Scrnmng_h.SCRNMODE_FULLSCREEN);
            break;
        case Sysmenu_res.MID_WINDOW:
            Np2.changescreen(Np2.scrnmode & ~Scrnmng_h.SCRNMODE_FULLSCREEN);
            break;
        case Sysmenu_res.MID_ROLNORMAL:
            Np2.changescreen(Np2.scrnmode & ~Scrnmng_h.SCRNMODE_ROTATEMASK | 0);
            break;
        case Sysmenu_res.MID_ROLLEFT:
            Np2.changescreen(Np2.scrnmode & ~Scrnmng_h.SCRNMODE_ROTATEMASK | Scrnmng_h.SCRNMODE_ROTATELEFT);
            break;
        case Sysmenu_res.MID_ROLRIGHT:
            Np2.changescreen(Np2.scrnmode & ~Scrnmng_h.SCRNMODE_ROTATEMASK | Scrnmng_h.SCRNMODE_ROTATERIGHT);
            break;
        case Sysmenu_res.MID_DISPSYNC:
            st8(Pccore.np2cfg + NP2CFG.DISPSYNC, ldu8(Pccore.np2cfg + NP2CFG.DISPSYNC) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_RASTER:
            st8(Pccore.np2cfg + NP2CFG.RASTER, ldu8(Pccore.np2cfg + NP2CFG.RASTER) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_NOWAIT:
            st8(Np2.np2oscfg + NP2OSCFG.NOWAIT, ldu8(Np2.np2oscfg + NP2OSCFG.NOWAIT) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_AUTOFPS:
            st8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP, 0);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_60FPS:
            st8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP, 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_30FPS:
            st8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP, 2);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_20FPS:
            st8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP, 3);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_15FPS:
            st8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP, 4);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_VF1_ENABLE:
            st8(Pccore.np2cfg + NP2CFG.vf1_enable, ldu8(Pccore.np2cfg + NP2CFG.vf1_enable) ^ 1);
            Videofilter.VideoFilter_SetEnable(Videofilter.hVFMng1, ldu8(Pccore.np2cfg + NP2CFG.vf1_enable));
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_VF1_BMPONLY:
            st8(Pccore.np2cfg + NP2CFG.vf1_bmponly, ldu8(Pccore.np2cfg + NP2CFG.vf1_bmponly) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_VF1_P0:
            Videofilter.VideoFilter_SetProfileNo(Videofilter.hVFMng1, 0);
            st8(Pccore.np2cfg + NP2CFG.vf1_pno, 0);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_VF1_P1:
            Videofilter.VideoFilter_SetProfileNo(Videofilter.hVFMng1, 1);
            st8(Pccore.np2cfg + NP2CFG.vf1_pno, 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_VF1_P2:
            Videofilter.VideoFilter_SetProfileNo(Videofilter.hVFMng1, 2);
            st8(Pccore.np2cfg + NP2CFG.vf1_pno, 2);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SCREENOPT:
            Menudlg.menudlg_create(Dlgscr_h.DLGSCR_WIDTH, Dlgscr_h.DLGSCR_HEIGHT, Menustr.mstr_scropt, Dlgscr.fp_dlgscr_cmd);
            break;
        case Sysmenu_res.MID_WABOPT:
            Menudlg.menudlg_create(Dlgwab_h.DLGWAB_WIDTH, Dlgwab_h.DLGWAB_HEIGHT, Menustr.mstr_wabopt, Dlgwab.fp_dlgwab_cmd);
            break;
        case Sysmenu_res.MID_KEY:
            st8(Pccore.np2cfg + NP2CFG.KEY_MODE, 0);
            Keystat.keystat_resetjoykey();
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_JOY1:
            st8(Pccore.np2cfg + NP2CFG.KEY_MODE, 1);
            Keystat.keystat_resetjoykey();
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_JOY2:
            st8(Pccore.np2cfg + NP2CFG.KEY_MODE, 2);
            Keystat.keystat_resetjoykey();
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MOUSEKEY:
            st8(Pccore.np2cfg + NP2CFG.KEY_MODE, 3);
            Keystat.keystat_resetjoykey();
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_XSHIFT:
            st8(Pccore.np2cfg + NP2CFG.XSHIFT, ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) ^ 1);
            Keystat.keystat_forcerelease(0x70);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_XCTRL:
            st8(Pccore.np2cfg + NP2CFG.XSHIFT, ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) ^ 2);
            Keystat.keystat_forcerelease(0x74);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_XGRPH:
            st8(Pccore.np2cfg + NP2CFG.XSHIFT, ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) ^ 4);
            Keystat.keystat_forcerelease(0x73);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_XROLL:
            st8(Np2.np2oscfg + NP2OSCFG.xrollkey, ldu8(Np2.np2oscfg + NP2OSCFG.xrollkey) ^ 1);
            Keystat.keystat_forcerelease(0x36);
            Keystat.keystat_forcerelease(0x37);
            update |= Sysmng_h.SYS_UPDATEOSCFG;
            break;
        case Sysmenu_res.MID_KEYREPEAT:
            st8(Pccore.np2cfg + NP2CFG.keyrepeat_enable, ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_KEYBOARD_106:
            st8(Np2.np2oscfg + NP2OSCFG.KEYBOARD, Kbdmng_h.KEY_KEY106);
            update |= Sysmng_h.SYS_UPDATEOSCFG;
            break;
        case Sysmenu_res.MID_KEYBOARD_101:
            st8(Np2.np2oscfg + NP2OSCFG.KEYBOARD, Kbdmng_h.KEY_KEY101);
            update |= Sysmng_h.SYS_UPDATEOSCFG;
            break;
        case Sysmenu_res.MID_KEY_COPY:
            Keystat.keystat_senddata(0x61);
            Keystat.keystat_senddata(0x61 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_KANA:
            Keystat.keystat_senddata(0x72);
            Keystat.keystat_senddata(0x72 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_YEN:
            Keystat.keystat_senddata(0x0d);
            Keystat.keystat_senddata(0x0d | 0x80);
            break;
        case Sysmenu_res.MID_KEY_SYEN:
            Keystat.keystat_senddata(0x70);
            Keystat.keystat_senddata(0x0d);
            Keystat.keystat_senddata(0x0d | 0x80);
            Keystat.keystat_senddata(0x70 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_AT:
            Keystat.keystat_senddata(0x1a);
            Keystat.keystat_senddata(0x1a | 0x80);
            break;
        case Sysmenu_res.MID_KEY_SAT:
            Keystat.keystat_senddata(0x70);
            Keystat.keystat_senddata(0x1a);
            Keystat.keystat_senddata(0x1a | 0x80);
            Keystat.keystat_senddata(0x70 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_UB:
            Keystat.keystat_senddata(0x33);
            Keystat.keystat_senddata(0x33 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_SUB:
            Keystat.keystat_senddata(0x70);
            Keystat.keystat_senddata(0x33);
            Keystat.keystat_senddata(0x33 | 0x80);
            Keystat.keystat_senddata(0x70 | 0x80);
            break;
        case Sysmenu_res.MID_KEY_KPEQUALS:
            Keystat.keystat_senddata(0x4d);
            Keystat.keystat_senddata(0x4d | 0x80);
            break;
        case Sysmenu_res.MID_KEY_KPCOMMA:
            Keystat.keystat_senddata(0x4f);
            Keystat.keystat_senddata(0x4f | 0x80);
            break;
        case Sysmenu_res.MID_SNDCAD:
            Keystat.keystat_senddata(0x73);
            Keystat.keystat_senddata(0x74);
            Keystat.keystat_senddata(0x39);
            Keystat.keystat_senddata(0x73 | 0x80);
            Keystat.keystat_senddata(0x74 | 0x80);
            Keystat.keystat_senddata(0x39 | 0x80);
            break;
        case Sysmenu_res.MID_BEEPOFF:
            st8(Pccore.np2cfg + NP2CFG.BEEP_VOL, 0);
            Beepc.beep_setvol(0);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_BEEPLOW:
            st8(Pccore.np2cfg + NP2CFG.BEEP_VOL, 1);
            Beepc.beep_setvol(1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_BEEPMID:
            st8(Pccore.np2cfg + NP2CFG.BEEP_VOL, 2);
            Beepc.beep_setvol(2);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_BEEPHIGH:
            st8(Pccore.np2cfg + NP2CFG.BEEP_VOL, 3);
            Beepc.beep_setvol(3);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_NOSOUND:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_NONE);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_14:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_14);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_26K:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_26K);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_86:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_26_86:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_26K);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_86_CB:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_ADPCM);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_118:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_118);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_86_MX:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_WSS);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_86_118:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_118);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_MX:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_MATE_X_PCM);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SPEAKBOARD:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_SPEAKBOARD);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SPEAKBOARD86:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_86_SPEAKBOARD);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SPARKBOARD:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_SPARKBOARD);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SOUNDORCHESTRA:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_SOUNDORCHESTRA);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SOUNDORCHESTRAV:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_SOUNDORCHESTRAV);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_LITTLEORCHESTRAL:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_LITTLEORCHESTRAL);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MMORCHESTRA:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_86_SB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MX_SB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_WSS_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_118_SB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_118_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_86MXSB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_WSS_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_86118SB16:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PC_9801_86_118_SB16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_AMD98:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_AMD98);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_WAVESTAR:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_WAVESTAR);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PX1:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PX1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PX2:
            st8(Pccore.np2cfg + NP2CFG.SOUND_SW, Pccore_h.SOUNDID_PX2);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_PC9801_118_ROM:
            st8(Pccore.np2cfg + NP2CFG.snd118rom, ldu8(Pccore.np2cfg + NP2CFG.snd118rom) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_FMGEN:
            st8(Pccore.np2cfg + NP2CFG.usefmgen, ldu8(Pccore.np2cfg + NP2CFG.usefmgen) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_JASTSND:
            st8(Np2.np2oscfg + NP2OSCFG.jastsnd, ldu8(Np2.np2oscfg + NP2OSCFG.jastsnd) ^ 1);
            update |= Sysmng_h.SYS_UPDATEOSCFG;
            break;
        case Sysmenu_res.MID_SEEKSND:
            st8(Pccore.np2cfg + NP2CFG.MOTOR, ldu8(Pccore.np2cfg + NP2CFG.MOTOR) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM640:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 0);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM16:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM36:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 3);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM76:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 7);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM96:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 9);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM136:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 13);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM166:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 16);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM326:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 32);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM646:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 64);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM1206:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 120);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM2306:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 230);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM5126:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 512);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MEM10246:
            st16(Pccore.np2cfg + NP2CFG.EXTMEM, 1024);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MIDIPANIC:
            Serial.rs232c_midipanic();
            Mpu98ii.mpu98ii_midipanic();
            Smpu98.smpu98_midipanic();
            Pc9861k.pc9861k_midipanic();
            break;
        case Sysmenu_res.MID_BMPSAVE:
            {
                int bmp = 0;
                final int path = fp + 0;
                if (ldu8(Wab.np2wab + NP2WAB.relay) != 0) {
                    Libc.sprintf(path, s_11, va(Np2.bmpfilefolder, ld32(Np2.bmpfilenumber)));
                    Wab.np2wab_writebmp(path);
                } else {
                    bmp = Scrnsave.scrnsave_create();
                    if (bmp == 0) {
                        break;
                    }
                    Libc.sprintf(path, s_11, va(Np2.bmpfilefolder, ld32(Np2.bmpfilenumber)));
                    Scrnsave.scrnsave_writebmp(bmp, path, Scrnsave_h.SCRNSAVE_AUTO);
                    Scrnsave.scrnsave_destroy(bmp);
                }
                st32(Np2.bmpfilenumber, ld32(Np2.bmpfilenumber) + 1);
                if (Integer.compareUnsigned(ld32(Np2.bmpfilenumber), 1000000) >= 0) {
                    st32(Np2.bmpfilenumber, 0);
                }
                Ini.initsave();
            }
            break;
        case Sysmenu_res.MID_HF_ENABLE:
            Font.hf_enable ^= 1;
            if (Font.hf_enable != 0) {
                Font.hook_fontrom_defenable();
            } else {
                Font.hook_fontrom_defdisable();
            }
            break;
        case Sysmenu_res.MID_JOYX:
            st8(Pccore.np2cfg + NP2CFG.BTN_MODE, ldu8(Pccore.np2cfg + NP2CFG.BTN_MODE) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_RAPID:
            st8(Pccore.np2cfg + NP2CFG.BTN_RAPID, ldu8(Pccore.np2cfg + NP2CFG.BTN_RAPID) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_MSRAPID:
            st8(Pccore.np2cfg + NP2CFG.MOUSERAPID, ldu8(Pccore.np2cfg + NP2CFG.MOUSERAPID) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_ITFWORK:
            st8(Pccore.np2cfg + NP2CFG.ITF_WORK, ldu8(Pccore.np2cfg + NP2CFG.ITF_WORK) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_FIXMMTIMER:
            st8(Pccore.np2cfg + NP2CFG.timerfix, ldu8(Pccore.np2cfg + NP2CFG.timerfix) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_WINNTIDEFIX:
            st8(Pccore.np2cfg + NP2CFG.winntfix, ldu8(Pccore.np2cfg + NP2CFG.winntfix) ^ 1);
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_SKIP16MBMEMCHK:
            if (ldu8(Pccore.np2cfg + NP2CFG.memchkmx) == 0) {
                st8(Pccore.np2cfg + NP2CFG.memchkmx, 15);
            } else {
                st8(Pccore.np2cfg + NP2CFG.memchkmx, 0);
            }
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_FASTMEMCHK:
            if (ldu8(Pccore.np2cfg + NP2CFG.memcheckspeed) == 1) {
                st8(Pccore.np2cfg + NP2CFG.memcheckspeed, 8);
            } else {
                st8(Pccore.np2cfg + NP2CFG.memcheckspeed, 1);
            }
            update |= Sysmng_h.SYS_UPDATECFG;
            break;
        case Sysmenu_res.MID_ABOUT:
            Menudlg.menudlg_create(Dlgabout_h.DLGABOUT_WIDTH, Dlgabout_h.DLGABOUT_HEIGHT, Menustr.mstr_about, Dlgabout.fp_dlgabout_cmd);
            break;
        case Sysmenu_res.MID_EXIT:
        case Menubase_h.SID_CLOSE:
            Scrnmng.scrnmng_setwidth(0, 640);
            Scrnmng.scrnmng_setheight(0, 400);
            Taskmng.taskmng_exit();
            break;
        }
        Sysmng.sysmng_update(update);
        leave(fp + 4096);
    }

    public static int sysmenu_create() {
        L1: {
            if (Menubase.menubase_create() != Common_h.SUCCESS) {
                break L1;
            }
            Menuicon.menuicon_regist(Sysmenu_res.MICON_NP2, Menustr.np2icon);
            if (ldu8(Pccore.np2cfg + NP2CFG.statsave) != 0) {
                st32(Sysmenu_str.s_main + 1 * MSYSITEM.SIZEOF + MSYSITEM.child, Sysmenu_str.s_statee);
            }
            // SUPPORT_STATSAVE
            if (ldu8(Pccore.np2cfg + NP2CFG.fddrive3) != 0) {
                if (ldu8(Pccore.np2cfg + NP2CFG.fddrive4) != 0) {
                    st32(Sysmenu_str.s_main + 2 * MSYSITEM.SIZEOF + MSYSITEM.child, Sysmenu_str.s_fddf);
                } else {
                    st32(Sysmenu_str.s_main + 2 * MSYSITEM.SIZEOF + MSYSITEM.child, Sysmenu_str.s_fdd123);
                }
            } else {
                if (ldu8(Pccore.np2cfg + NP2CFG.fddrive4) != 0) {
                    st32(Sysmenu_str.s_main + 2 * MSYSITEM.SIZEOF + MSYSITEM.child, Sysmenu_str.s_fdd124);
                }
            }
            if (Menusys.menusys_create(Sysmenu_str.s_main, fp_sys_cmd, Sysmenu_res.MICON_NP2, Strres.str_np2) != 0) {
                break L1;
            }
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void sysmenu_destroy() {
        Menubase.menubase_close();
        Menubase.menubase_destroy();
        Menusys.menusys_destroy();
    }

    public static int sysmenu_menuopen(int menutype, int x, int y) {
        int b = 0;
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_DISPSYNC, ldu8(Pccore.np2cfg + NP2CFG.DISPSYNC) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_RASTER, ldu8(Pccore.np2cfg + NP2CFG.RASTER) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_NOWAIT, ldu8(Np2.np2oscfg + NP2OSCFG.NOWAIT) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_FULLSCREEN, (Np2.scrnmode & Scrnmng_h.SCRNMODE_FULLSCREEN) == 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_WINDOW, (Np2.scrnmode & Scrnmng_h.SCRNMODE_FULLSCREEN) == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_ROLNORMAL, (Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_ROLLEFT, (Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATELEFT ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_ROLRIGHT, (Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATERIGHT ? 1 : 0);
        b = ldu8(Np2.np2oscfg + NP2OSCFG.DRAW_SKIP);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_AUTOFPS, b == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_60FPS, b == 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_30FPS, b == 2 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_20FPS, b == 3 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_15FPS, b == 4 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_KEYREPEAT, ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) & 1);
        b = ldu8(Np2.np2oscfg + NP2OSCFG.KEYBOARD);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_KEYBOARD_106, b == Kbdmng_h.KEY_KEY106 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_KEYBOARD_101, b == Kbdmng_h.KEY_KEY101 ? 1 : 0);
        b = ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_KEY, b == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_JOY1, b == 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_JOY2, b == 2 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MOUSEKEY, b == 3 ? 1 : 0);
        b = ldu8(Pccore.np2cfg + NP2CFG.XSHIFT);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_XSHIFT, b & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_XCTRL, b & 2);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_XGRPH, b & 4);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_XROLL, ldu8(Np2.np2oscfg + NP2OSCFG.xrollkey) & 1);
        b = ldu8(Pccore.np2cfg + NP2CFG.BEEP_VOL) & 3;
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_BEEPOFF, b == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_BEEPLOW, b == 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_BEEPMID, b == 2 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_BEEPHIGH, b == 3 ? 1 : 0);
        b = ldu8(Pccore.np2cfg + NP2CFG.SOUND_SW);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_NOSOUND, b == 0x00 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_14, b == 0x01 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_26K, b == 0x02 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_86, b == 0x04 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_26_86, b == 0x06 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_86_CB, b == 0x14 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_118, b == 0x08 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SPEAKBOARD, b == 0x20 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SPEAKBOARD86, b == 0x24 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SPARKBOARD, b == 0x40 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SOUNDORCHESTRA, b == 0x32 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SOUNDORCHESTRAV, b == 0x82 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_AMD98, b == 0x80 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_WAVESTAR, b == 0x70 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SB16, b == 0x41 ? 1 : 0);
        // SUPPORT_SOUND_SB16
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PX1, b == 0x30 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PX2, b == 0x50 ? 1 : 0);
        // defined(SUPPORT_PX)
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_PC9801_118_ROM, ldu8(Pccore.np2cfg + NP2CFG.snd118rom) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_FMGEN, ldu8(Pccore.np2cfg + NP2CFG.usefmgen) & 1);
        // SUPPORT_FMGEN
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_JASTSND, ldu8(Np2.np2oscfg + NP2OSCFG.jastsnd) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SEEKSND, ldu8(Pccore.np2cfg + NP2CFG.MOTOR) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM640, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM16, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM36, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 3 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM76, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 7 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM96, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 9 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM136, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 13 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM166, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 16 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM326, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 32 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM646, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 64 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM1206, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 120 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM2306, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 230 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM5126, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 512 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MEM10246, ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) == 1024 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_JOYX, ldu8(Pccore.np2cfg + NP2CFG.BTN_MODE) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_RAPID, ldu8(Pccore.np2cfg + NP2CFG.BTN_RAPID) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_MSRAPID, ldu8(Pccore.np2cfg + NP2CFG.MOUSERAPID) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_ITFWORK, ldu8(Pccore.np2cfg + NP2CFG.ITF_WORK) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_FIXMMTIMER, ldu8(Pccore.np2cfg + NP2CFG.timerfix) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_WINNTIDEFIX, ldu8(Pccore.np2cfg + NP2CFG.winntfix) & 1);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_SKIP16MBMEMCHK, ldu8(Pccore.np2cfg + NP2CFG.memchkmx) != 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_ENABLE, ldu8(Pccore.np2cfg + NP2CFG.vf1_enable) != 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_BMPONLY, ldu8(Pccore.np2cfg + NP2CFG.vf1_bmponly) != 0 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P0, 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P1, 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P2, 0);
        switch (ldu8(Pccore.np2cfg + NP2CFG.vf1_pno)) {
        case 0:
            Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P0, 1);
            break;
        case 1:
            Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P1, 1);
            break;
        case 2:
            Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_VF1_P2, 1);
            break;
        }
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_FASTMEMCHK, ldu8(Pccore.np2cfg + NP2CFG.memcheckspeed) > 1 ? 1 : 0);
        Menusys.menusys_msg(Menusys_h.SMSG_SETCHECK, Sysmenu_res.MID_HF_ENABLE, Font.hf_enable == 1 ? 1 : 0);
        return Menusys.menusys_open(x, y);
    }
}
