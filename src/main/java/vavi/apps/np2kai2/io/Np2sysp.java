// ported from np2kai: io/np2sysp.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.bios.Sxsibios;
import vavi.apps.np2kai2.cbus.Boardws;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.cbus.Mpu98ii;
import vavi.apps.np2kai2.cbus.Smpu98;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.generic.Hostdrv;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.network.Lgy98;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Mousemng;
import vavi.apps.np2kai2.sdl.Taskmng;
import vavi.apps.np2kai2.sdl.Timemng;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.sound.Ct1741c;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Pcm86c;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.GA1280A;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.IDEIO;
import vavi.apps.np2kai2.struct.LGY98;
import vavi.apps.np2kai2.struct.LGY98CFG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct.SYSPCMD;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._MPU98II;
import vavi.apps.np2kai2.struct._NP2SYSP;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct._SMPU98;
import vavi.apps.np2kai2.struct._SYSTIME;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Ga1280a;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2sysp.c
 */
@SuppressWarnings("unused")
public final class Np2sysp {

    private Np2sysp() {}

    public static final int str_80286 = alloc(6, 4);
    public static final int str_v30 = alloc(4, 4);
    public static final int str_pentium = alloc(8, 4);
    public static final int str_mhz = alloc(6, 4);
    public static final int cmd_np2 = alloc(4, 4);
    public static final int rep_np2 = alloc(4, 4);
    public static final int cmd_ver = alloc(4, 4);
    public static final int cmd_poweroff = alloc(9, 4);
    public static final int cmd_credit = alloc(7, 4);
    public static final int cmd_cpu = alloc(4, 4);
    public static final int cmd_clock = alloc(6, 4);
    public static final int cmd_multiple = alloc(9, 4);
    public static final int cmd_hwreset = alloc(14, 4);
    public static final int cmd_sasibios = alloc(9, 4);
    public static final int cmd_scsibios = alloc(9, 4);
    public static final int cmd_scsidev = alloc(9, 4);
    public static final int cmd_hdrvcheck = alloc(14, 4);
    public static final int cmd_hdrvopen = alloc(13, 4);
    public static final int cmd_hdrvclose = alloc(14, 4);
    public static final int cmd_hdrvintr = alloc(13, 4);
    public static final int cmd_hdrvsetn = alloc(13, 4);
    public static final int rep_hdrvcheck = alloc(5, 4);
    /**
     * np21/w extensions
     */
    public static final int cmd_cngclkmul = alloc(15, 4);
    public static final int cmd_cngconfig = alloc(13, 4);
    public static final int cmd_getconfig = alloc(10, 4);
    public static final int cmd_getmpos = alloc(8, 4);
    public static final int str_syspver = alloc(2, 4);
    public static final int np2spcmd = alloc(20 * SYSPCMD.SIZEOF, 4);

    public static final int fp_np2sysp_bind = fn((Fn.V_) Np2sysp::np2sysp_bind);
    public static final int fp_np2sysp_clock = fn((Fn.V_II) Np2sysp::np2sysp_clock);
    public static final int fp_np2sysp_cngclkmul = fn((Fn.V_II) Np2sysp::np2sysp_cngclkmul);
    public static final int fp_np2sysp_cngconfig = fn((Fn.V_II) Np2sysp::np2sysp_cngconfig);
    public static final int fp_np2sysp_cpu = fn((Fn.V_II) Np2sysp::np2sysp_cpu);
    public static final int fp_np2sysp_getconfig = fn((Fn.V_II) Np2sysp::np2sysp_getconfig);
    public static final int fp_np2sysp_getmpos = fn((Fn.V_II) Np2sysp::np2sysp_getmpos);
    public static final int fp_np2sysp_hwreset = fn((Fn.V_II) Np2sysp::np2sysp_hwreset);
    public static final int fp_np2sysp_i7ed = fn((Fn.I_I) Np2sysp::np2sysp_i7ed);
    public static final int fp_np2sysp_i7ef = fn((Fn.I_I) Np2sysp::np2sysp_i7ef);
    public static final int fp_np2sysp_multiple = fn((Fn.V_II) Np2sysp::np2sysp_multiple);
    public static final int fp_np2sysp_o7ed = fn((Fn.V_II) Np2sysp::np2sysp_o7ed);
    public static final int fp_np2sysp_o7ef = fn((Fn.V_II) Np2sysp::np2sysp_o7ef);
    public static final int fp_np2sysp_outstr = fn((Fn.V_II) Np2sysp::np2sysp_outstr);
    public static final int fp_np2sysp_poweroff = fn((Fn.V_II) Np2sysp::np2sysp_poweroff);
    public static final int fp_np2sysp_reset = fn((Fn.V_I) Np2sysp::np2sysp_reset);

    static final int s_0 = cstr("%u");
    static final int s_1 = cstr("OK");
    static final int s_2 = cstr("%d,%d");

    /** initial values of the static data */
    public static void init_() {
        stz(str_80286, "80286");
        stz(str_v30, "V30");
        stz(str_pentium, "PENTIUM");
        stz(str_mhz, "%uMHz");
        stz(cmd_np2, "NP2");
        stz(rep_np2, "NP2");
        stz(cmd_ver, "ver");
        stz(cmd_poweroff, "poweroff");
        stz(cmd_credit, "credit");
        stz(cmd_cpu, "cpu");
        stz(cmd_clock, "clock");
        stz(cmd_multiple, "multiple");
        stz(cmd_hwreset, "hardwarereset");
        stz(cmd_sasibios, "sasibios");
        stz(cmd_scsibios, "scsibios");
        stz(cmd_scsidev, "scsi_dev");
        stz(cmd_hdrvcheck, "check_hostdrv");
        stz(cmd_hdrvopen, "open_hostdrv");
        stz(cmd_hdrvclose, "close_hostdrv");
        stz(cmd_hdrvintr, "intr_hostdrv");
        stz(cmd_hdrvsetn, "setn_hostdrv");
        stz(rep_hdrvcheck, "0.74");
        stz(cmd_cngclkmul, "changeclockmul");
        stz(cmd_cngconfig, "changeconfig");
        stz(cmd_getconfig, "getconfig");
        stz(cmd_getmpos, "getmpos");
        stz(str_syspver, "C");
        st32(np2spcmd + SYSPCMD.key, cmd_np2);
        st32(np2spcmd + SYSPCMD.func, fp_np2sysp_outstr);
        st32(np2spcmd + SYSPCMD.arg1, rep_np2);
        st32(np2spcmd + 1 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_ver);
        st32(np2spcmd + 1 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_outstr);
        st32(np2spcmd + 1 * SYSPCMD.SIZEOF + SYSPCMD.arg1, str_syspver);
        st32(np2spcmd + 2 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_poweroff);
        st32(np2spcmd + 2 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_poweroff);
        st32(np2spcmd + 3 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_credit);
        st32(np2spcmd + 3 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_outstr);
        st32(np2spcmd + 3 * SYSPCMD.SIZEOF + SYSPCMD.arg1, Strres.str_null);
        st32(np2spcmd + 4 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_cpu);
        st32(np2spcmd + 4 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_cpu);
        st32(np2spcmd + 5 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_clock);
        st32(np2spcmd + 5 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_clock);
        st32(np2spcmd + 6 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_multiple);
        st32(np2spcmd + 6 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_multiple);
        st32(np2spcmd + 7 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hwreset);
        st32(np2spcmd + 7 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_hwreset);
        st32(np2spcmd + 8 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_sasibios);
        st32(np2spcmd + 8 * SYSPCMD.SIZEOF + SYSPCMD.func, Sxsibios.fp_np2sysp_sasi);
        st32(np2spcmd + 9 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_scsibios);
        st32(np2spcmd + 9 * SYSPCMD.SIZEOF + SYSPCMD.func, Sxsibios.fp_np2sysp_scsi);
        st32(np2spcmd + 10 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_scsidev);
        st32(np2spcmd + 10 * SYSPCMD.SIZEOF + SYSPCMD.func, Sxsibios.fp_np2sysp_scsidev);
        st32(np2spcmd + 11 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hdrvcheck);
        st32(np2spcmd + 11 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_outstr);
        st32(np2spcmd + 11 * SYSPCMD.SIZEOF + SYSPCMD.arg1, rep_hdrvcheck);
        st32(np2spcmd + 12 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hdrvopen);
        st32(np2spcmd + 12 * SYSPCMD.SIZEOF + SYSPCMD.func, Hostdrv.fp_hostdrv_mount);
        st32(np2spcmd + 13 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hdrvclose);
        st32(np2spcmd + 13 * SYSPCMD.SIZEOF + SYSPCMD.func, Hostdrv.fp_hostdrv_unmount);
        st32(np2spcmd + 14 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hdrvintr);
        st32(np2spcmd + 14 * SYSPCMD.SIZEOF + SYSPCMD.func, Hostdrv.fp_hostdrv_intr);
        st32(np2spcmd + 15 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_hdrvsetn);
        st32(np2spcmd + 15 * SYSPCMD.SIZEOF + SYSPCMD.func, Hostdrv.fp_hostdrv_setn);
        st32(np2spcmd + 16 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_cngclkmul);
        st32(np2spcmd + 16 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_cngclkmul);
        st32(np2spcmd + 17 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_getconfig);
        st32(np2spcmd + 17 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_getconfig);
        st32(np2spcmd + 18 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_cngconfig);
        st32(np2spcmd + 18 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_cngconfig);
        st32(np2spcmd + 19 * SYSPCMD.SIZEOF + SYSPCMD.key, cmd_getmpos);
        st32(np2spcmd + 19 * SYSPCMD.SIZEOF + SYSPCMD.func, fp_np2sysp_getmpos);
    }

    public static void setoutstr(int str) {
        Milstr.milutf8_ncpy(Iocore.np2sysp + _NP2SYSP.outstr, str, 16);
        st32(Iocore.np2sysp + _NP2SYSP.outpos, 0);
    }

    public static void np2sysp_outstr(int arg1, int arg2) {
        setoutstr(arg1);
    }

    public static void np2sysp_poweroff(int arg1, int arg2) {
        Taskmng.taskmng_exit();
    }

    public static void np2sysp_cpu(int arg1, int arg2) {
        // CPUを返す
        // 80286 or V30
        // 386機以降の場合 V30モードはエミュレーションだから固定(?)
        setoutstr(str_pentium);
    }

    public static void np2sysp_clock(int arg1, int arg2) {
        final int fp = enter(16);
        final int str = fp + 0;
        Libc.sprintf(str, str_mhz, va(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) + 500000, 1000000)));
        setoutstr(str);
        leave(fp + 16);
    }

    public static void np2sysp_multiple(int arg1, int arg2) {
        final int fp = enter(16);
        final int str = fp + 0;
        Libc.sprintf(str, Strres.str_u, va(ld32(Pccore.pccore + PCCORE.multiple)));
        setoutstr(str);
        leave(fp + 16);
    }

    public static void np2sysp_hwreset(int arg1, int arg2) {
        st8(Pccore.pcstat + PCSTAT.hardwarereset, 1 == 1 ? 1 : 0);
    }

    public static void np2sysp_changeclock(int arg1, int arg2) {
        final int fp = enter(16);
        final int str = fp + 0;
        Libc.sprintf(str, str_mhz, va(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) + 500000, 1000000)));
        setoutstr(str);
        leave(fp + 16);
    }

    /**
     * np21/w extensions
     */
    public static void np2sysp_cngclkmul(int arg1, int arg2) {
        final int fp = enter(16);
        final int str = fp + 0;
        int oldclockmul = ld32(Pccore.pccore + PCCORE.maxmultiple) & 0xff;
        int oldclockmult = ld32(Pccore.pccore + PCCORE.multiple) & 0xff;
        int newclockmul = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 24;
        if (newclockmul > 0 && ld32(Pccore.pccore + PCCORE.multiple) != newclockmul) {
            st32(Iocore.np2sysp + _NP2SYSP.outval, (oldclockmul << 24) + (ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 8));
            st32(Pccore.pccore + PCCORE.multiple, newclockmul);
            st32(Pccore.pccore + PCCORE.maxmultiple, newclockmul);
            st32(Pccore.pccore + PCCORE.realclock, ld32(Pccore.pccore + PCCORE.baseclock) * ld32(Pccore.pccore + PCCORE.multiple));
            Pcm86c.pcm86_changeclock(oldclockmult);
            Nevent.nevent_changeclock(oldclockmult, ld32(Pccore.pccore + PCCORE.multiple));
            S98.S98_changeclock();
            Sound.sound_changeclock();
            Beepc.beep_changeclock();
            Mpu98ii.mpu98ii_changeclock();
            Smpu98.smpu98_changeclock();
            Serial.keyboard_changeclock();
            Mouseif.mouseif_changeclock();
            Gdc.gdc_updateclock();
        }
        Libc.sprintf(str, s_0, va(ld32(Pccore.pccore + PCCORE.maxmultiple)));
        setoutstr(str);
        leave(fp + 16);
    }

    public static void np2sysp_getconfig(int arg1, int arg2) {
        final int fp = enter(16);
        final int str = fp + 0;
        int configid = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 24 & 0xff;
        int configvalue = 0;
        int configvalue16 = 0;
        switch (configid) {
        case 2:
            configvalue = ld32(Fmboard.g_nSoundID) & 0xff;
            break;
        case 1:
            configvalue16 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xffff;
            Libc.sprintf(str, s_0, va(configvalue16));
            setoutstr(str);
            leave(fp + 16);
            return;
        case 4:
            configvalue = ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 ? 1 : 0;
            leave(fp + 16);
            return;
        case 5:
            break;
        case 6:
            configvalue = 0;
            // 常時0
            break;
        case 7:
            configvalue = ld32(Ideio.ideio + IDEIO.rwait) >>> 8 & 0xff;
            break;
        case 8:
            configvalue = ld32(Ideio.ideio + IDEIO.wwait) >>> 8 & 0xff;
            break;
        case 9:
            break;
        case 10:
            {
                int targetvalue = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 16 & 0xff;
                int opna_idx = 0;
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                    opna_idx = 1;
                } else {
                    opna_idx = 0;
                }
                configvalue = 0xfe;
                // デバイスがない場合は0xfeを返す
                switch (targetvalue) {
                case 0:
                    configvalue = 98;
                    // サポート確認用　常時98を返す
                    break;
                case 1:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_26K) {
                        configvalue = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq);
                    } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_26K) {
                        configvalue = ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.irq);
                    }
                    break;
                case 2:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                        configvalue = Boardws.boardws_getirq();
                    } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_26K || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_ADPCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_86_SPEAKBOARD) {
                        configvalue = ldu8(Fmboard.g_pcm86 + _PCM86.irq);
                    }
                    break;
                case 3:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                        configvalue = ldu8(Fmboard.cs4231 + _CS4231.dmairq);
                    }
                    break;
                case 4:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                        configvalue = Boardws.boardws_getirq();
                    } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
                        configvalue = ldu8(Fmboard.cs4231 + _CS4231.dmairq);
                    }
                    break;
                case 5:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                        configvalue = ldu8(Fmboard.g_sb16 + SB16.dmairq);
                    }
                    break;
                case 6:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SPEAKBOARD || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SPARKBOARD) {
                        configvalue = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq);
                    } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_86_SPEAKBOARD) {
                        configvalue = ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.irq);
                    }
                    break;
                case 7:
                    if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
                        configvalue = ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR ? Boardws.boardws_getmpuirq() : ldu8(Mpu98ii.mpu98 + _MPU98II.irqnum);
                    }
                    break;
                case 8:
                    if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
                        configvalue = ldu8(Smpu98.smpu98 + _SMPU98.irqnum);
                    }
                    break;
                case 9:
                    if (ldu8(Lgy98.lgy98cfg + LGY98CFG.enabled) != 0) {
                        configvalue = ldu8(Lgy98.lgy98cfg + LGY98CFG.irq);
                    }
                    break;
                case 10:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SOUNDORCHESTRA || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SOUNDORCHESTRAV || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA) {
                        configvalue = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq);
                    }
                    break;
                default:
                    configvalue = 0xfd;
                    // 番号自体無効なら0xfdを返す
                    break;
                }
                break;
            }
        case 11:
            leave(fp + 16);
            return;
        case 12:
            configvalue = ldu8(Ga1280a.ga1280a + GA1280A.enabled) != 0 ? 1 : 0;
            leave(fp + 16);
            return;
        case 0:
        default:
            break;
        }
        Libc.sprintf(str, s_0, va(configvalue));
        setoutstr(str);
        leave(fp + 16);
    }

    public static void np2sysp_cngconfig(int arg1, int arg2) {
        final int fp = enter(32);
        final int str = fp + 0;
        int configid = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 24 & 0xff;
        int configvalue = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 16 & 0xff;
        int configvalue16 = 0;
        switch (configid) {
        case 3:
            if (configvalue == 1) {
                final int hrtimertime = fp + 16;
                int hrtimertimeuint = 0;
                Timemng.timemng_gettime(hrtimertime);
                hrtimertimeuint = ((ldu16(hrtimertime + _SYSTIME.hour) * 60 + ldu16(hrtimertime + _SYSTIME.minute)) * 60 + ldu16(hrtimertime + _SYSTIME.second)) * 32 + ldu16(hrtimertime + _SYSTIME.milli) * 32 / 1000;
                hrtimertimeuint |= 0x400000;
                // こうしないとWin98の時計が1日ずれる?
                st8(Cpumem.mem + 0x04F1, hrtimertimeuint & 0xff);
                st8(Cpumem.mem + 0x04F1 + 1, hrtimertimeuint >>> 8 & 0xff);
                st8(Cpumem.mem + 0x04F1 + 2, hrtimertimeuint >>> 16 & 0xff);
                st8(Cpumem.mem + 0x04F1 + 3, hrtimertimeuint >>> 24);
            }
            // defined(SUPPORT_HRTIMER)
            break;
        case 2:
            if (configvalue != (ld32(Fmboard.g_nSoundID) & 0xff)) {
                Sound.sound_reset();
                Fmboard.fmboard_unbind();
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16) {
                    Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20));
                    Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20));
                    Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1);
                    Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1);
                }
                Soundrom.soundrom_reset();
                Fmboard.fmboard_reset(Pccore.np2cfg, configvalue);
                st32(Pccore.pccore + PCCORE.sound, ld32(Fmboard.g_nSoundID));
                Fmboard.fmboard_bind();
                if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODELMASK) >= Pccore_h.PCMODEL_VX && (ld32(Pccore.pccore + PCCORE.sound) & 0x7e) != 0) {
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) && ldu8(Pccore.np2cfg + NP2CFG.snd118irqf) == ldu8(Pccore.np2cfg + NP2CFG.snd118irqp) || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
                        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                            Iocore.iocore_out8(ldu16(Pccore.np2cfg + NP2CFG.sndwsio), 0x27);
                            Iocore.iocore_out8(ldu16(Pccore.np2cfg + NP2CFG.sndwsio) + 2, 0x30);
                        } else {
                            Iocore.iocore_out8(0x188, 0x27);
                            Iocore.iocore_out8(0x18a, 0x30);
                        }
                        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                            Iocore.iocore_out8(ldu16(Fmboard.cs4231 + _CS4231.port + 8), 0x27);
                            Iocore.iocore_out8(ldu16(Fmboard.cs4231 + _CS4231.port + 8) + 2, 0x30);
                        }
                    } else {
                        Iocore.iocore_out8(0x188, 0x27);
                        Iocore.iocore_out8(0x18a, 0x3f);
                    }
                }
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                    Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20), Mpu98ii.fp_mpu98ii_o0);
                    Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20), Mpu98ii.fp_mpu98ii_i0);
                    Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, Mpu98ii.fp_mpu98ii_o2);
                    Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, Mpu98ii.fp_mpu98ii_i2);
                    switch (ldu8(Pccore.np2cfg + NP2CFG.snd118irqm)) {
                    case 10:
                        st8(Mpu98ii.mpu98 + _MPU98II.irqnum, 10);
                        break;
                    }
                }
                Ideio.ideio_bindCDDA();
            }
            break;
        case 1:
            Cirrus_vga.pc98_cirrus_vga_unbind();
            configvalue16 = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 8 & 0xffff;
            if (configvalue16 != 0) {
                st32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype, configvalue16);
            } else {
                st32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype, ld32(Cirrus_vga.np2clvga + NP2CLVGA.defgd54xxtype));
            }
            Cirrus_vga.pc98_cirrus_vga_bind();
            st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2, 0);
            st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
            Cirrus_vga.pc98_cirrus_vga_initVRAMWindowAddr();
            st8(Cirrus_vga.np2clvga + NP2CLVGA.mmioenable, 0);
            st8(Wab.np2wab + NP2WAB.paletteChanged, 1);
            Cirrus_vga.pc98_cirrus_vga_resetresolution();
            Libc.sprintf(str, s_0, va(configvalue16));
            setoutstr(str);
            leave(fp + 32);
            return;
        case 4:
            if (configvalue == 0) {
                st8(Iocore.pcidev + _PCIDEV.enable, configvalue);
            } else {
                if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0) {
                    int oldusepci = ldu8(Pccore.np2cfg + NP2CFG.usepci);
                    st8(Pccore.np2cfg + NP2CFG.usepci, 1);
                    Pcidev.pcidev_reset(Pccore.np2cfg);
                    Pcidev.pcidev_bind();
                    // 作り直し
                    Cirrus_vga.pc98_cirrus_vga_unbind();
                    Cirrus_vga.pc98_cirrus_vga_bind();
                    st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2, 0);
                    st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
                    Cirrus_vga.pc98_cirrus_vga_initVRAMWindowAddr();
                    st8(Cirrus_vga.np2clvga + NP2CLVGA.mmioenable, 0);
                    st8(Wab.np2wab + NP2WAB.paletteChanged, 1);
                    Cirrus_vga.pc98_cirrus_vga_resetresolution();
                    st8(Pccore.np2cfg + NP2CFG.usepci, oldusepci & 0xff);
                }
            }
            configvalue = ldu8(Iocore.pcidev + _PCIDEV.enable);
            leave(fp + 32);
            return;
        case 5:
            break;
        case 6:
            if (configvalue == 1) {
                Soundrom.soundrom_reset();
            }
            break;
        case 7:
            st32(Ideio.ideio + IDEIO.rwait, configvalue << 8);
            break;
        case 8:
            st32(Ideio.ideio + IDEIO.wwait, configvalue << 8);
            break;
        case 9:
            break;
        case 10:
            {
                // デバイスのIRQLを設定　デバイスで有効なIRQのみ設定可能　ただし事実上の無効化のためにIRQ14には設定できるようにする
                int retvalue = 0xfe;
                // デバイスがない場合は0xfeを返す
                int irqvalue = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 8 & 0xff;
                int opna_idx = 0;
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                    opna_idx = 1;
                } else {
                    opna_idx = 0;
                }
                switch (configvalue) {
                case 0:
                    retvalue = 98;
                    // サポート確認用　常時98を返す
                    break;
                case 1:
                    if (irqvalue == 0x03 || irqvalue == 0x0d || irqvalue == 0x0a || irqvalue == 0x0c || irqvalue == 0xff) {
                        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_26K) {
                            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, irqvalue);
                            retvalue = irqvalue;
                        } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_26K) {
                            st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.irq, irqvalue);
                            retvalue = irqvalue;
                        }
                    }
                    break;
                case 2:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                        if (Boardws.boardws_setirq(irqvalue) != 0) {
                            retvalue = irqvalue;
                        }
                    } else if (irqvalue == 0x03 || irqvalue == 0x0d || irqvalue == 0x0a || irqvalue == 0x0c || irqvalue == 0xff) {
                        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, irqvalue);
                        st8(Fmboard.g_pcm86 + _PCM86.irq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 3:
                    if (irqvalue == 0x03 || irqvalue == 0x06 || irqvalue == 0x0a || irqvalue == 0x0c || irqvalue == 0xff) {
                        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.irq, irqvalue);
                        st8(Fmboard.cs4231 + _CS4231.dmairq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 4:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                        if (Boardws.boardws_setirq(irqvalue) != 0) {
                            retvalue = irqvalue;
                        }
                    } else if (irqvalue == 0x03 || irqvalue == 0x06 || irqvalue == 0x0a || irqvalue == 0x0c || irqvalue == 0xff) {
                        st8(Fmboard.cs4231 + _CS4231.dmairq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 5:
                    if (irqvalue == 3 || irqvalue == 5 || irqvalue == 10 || irqvalue == 12 || irqvalue == 0xff) {
                        st8(Fmboard.g_sb16 + SB16.dmairq, 3);
                        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, Ct1741c.ct1741_get_dma_irq());
                        retvalue = irqvalue;
                    }
                    break;
                case 6:
                    if (irqvalue == 0x03 || irqvalue == 0x0d || irqvalue == 0x0a || irqvalue == 0x0c || irqvalue == 0xff) {
                        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, irqvalue);
                        st8(Fmboard.g_pcm86 + _PCM86.irq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 7:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
                        if (Boardws.boardws_setmpuirq(irqvalue) != 0) {
                            retvalue = irqvalue;
                        }
                    } else if (irqvalue == 3 || irqvalue == 5 || irqvalue == 6 || irqvalue == 12 || irqvalue == 0xff) {
                        st8(Mpu98ii.mpu98 + _MPU98II.irqnum, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 8:
                    if (irqvalue == 3 || irqvalue == 5 || irqvalue == 6 || irqvalue == 12 || irqvalue == 0xff) {
                        st8(Smpu98.smpu98 + _SMPU98.irqnum, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 9:
                    if (irqvalue == 3 || irqvalue == 5 || irqvalue == 6 || irqvalue == 12 || irqvalue == 0xff) {
                        st8(Lgy98.lgy98cfg + LGY98CFG.irq, irqvalue);
                        st8(Lgy98.lgy98 + LGY98.irq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                case 10:
                    if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SOUNDORCHESTRA || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_SOUNDORCHESTRAV || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA) {
                        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, irqvalue);
                        retvalue = irqvalue;
                    }
                    break;
                default:
                    retvalue = 0xfd;
                    // 番号自体無効なら0xfdを返す
                    break;
                }
                configvalue = retvalue;
                break;
            }
        case 11:
            break;
        case 12:
            if (configvalue != 0) {
                st8(Ga1280a.ga1280a + GA1280A.enabled, 1);
                Ga1280a.ga1280a_bind();
            } else {
                st8(Ga1280a.ga1280a + GA1280A.enabled, 0);
                Ga1280a.ga1280a_unbind();
            }
            configvalue = ldu8(Ga1280a.ga1280a + GA1280A.enabled) != 0 ? 1 : 0;
            break;
        case 0:
        default:
            break;
        }
        Libc.sprintf(str, s_0, va(configvalue));
        setoutstr(str);
        leave(fp + 32);
    }

    public static void np2sysp_getmpos(int arg1, int arg2) {
        final int fp = enter(32);
        final int str = fp + 0;
        fill(str, 0, 16);
        st8(str, 0);
        int mouseX = 0;
        int mouseY = 0;
        int mode = ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 24 & 0xff;
        if (mode == 0 || mode == 1 || mode == 2 || mode == 3) {
            if (false) {
                if (mouseX < 0) {
                    mouseX = 0;
                }
                if (mouseX > 65535) {
                    mouseX = 65535;
                }
                if (mouseY < 0) {
                    mouseY = 0;
                }
                if (mouseY > 65535) {
                    mouseY = 65535;
                }
                if (mode == 1) {
                    // Win3.1向け 強制レジスタ書き換えモード
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) | 0x8000);
                    // 絶対座標モード　本当はAXレジスタだが触れないのでDIで
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseX & 0xffff);
                    // X座標
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseY & 0xffff);
                    // Y座標
                    Libc.sprintf(str, s_1, 0);
                } else if (mode == 2) {
                    // 一般向け 強制レジスタ書き換えモード
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseX & 0xffff);
                    // X座標
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseY & 0xffff);
                    // Y座標
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
                    // 成功ならC_FLAGを立てる
                    Libc.sprintf(str, s_1, 0);
                    Mouseif.mouseif_absflag = 5;
                } else if (mode == 3) {
                    // 一般向け 強制レジスタ書き換えモード ボタンも取得
                    final int x_p = fp + 16;
                    final int y_p = fp + 20;
                    int btn = Mousemng.mousemng_getstat(x_p, y_p, 0);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseX & 0xffff);
                    // X座標
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, mouseY & 0xffff);
                    // Y座標
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, btn);
                    // ボタンの状態
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
                    // 成功ならC_FLAGを立てる
                    Libc.sprintf(str, s_1, 0);
                    Mouseif.mouseif_absflag = 0;
                } else {
                    Libc.sprintf(str, s_2, va(mouseX, mouseY));
                }
                setoutstr(str);
            } else {
                if (mode == 2 || mode == 3) {
                    // 一般向け 強制レジスタ書き換えモード
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0));
                }
                Mouseif.mouseif_absflag = 0;
                // 失敗なのでabsflag即解除
                setoutstr(str);
            }
        } else if (mode == 6) {
        } else if (mode == 4 || mode == 5) {
            // 一般向け 強制レジスタ書き換えモード 相対座標とボタンの取得
            final int x_p = fp + 24;
            final int y_p = fp + 28;
            int btn = Mousemng.mousemng_getstat(x_p, y_p, mode == 5 ? 1 : 0);
            // モード5は取得した座標をクリアする
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, lds16(x_p) & 0xffff);
            // X座標
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, lds16(y_p) & 0xffff);
            // Y座標
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, btn);
            // ボタンの状態
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
            // 成功ならC_FLAGを立てる
            Mouseif.mouseif_absflag = 0;
            // 相対座標取得なのでabsflag即解除
            Libc.sprintf(str, s_1, 0);
        } else {
            setoutstr(str);
        }
        leave(fp + 32);
    }

    public static int np2syspcmp(int p) {
        int len = 0;
        int pos = 0;
        len = Libc.strlen(p);
        if (len == 0) {
            return Common_h.FAILURE;
        }
        pos = ld32(Iocore.np2sysp + _NP2SYSP.strpos);
        while (len-- != 0) {
            if (lds8(p + len) != lds8(Iocore.np2sysp + _NP2SYSP.substr + pos)) {
                return Common_h.FAILURE;
            }
            pos--;
            pos &= (1 << 4) - 1;
        }
        return Common_h.SUCCESS;
    }

    public static void np2sysp_o7ed(int port, int dat) {
        st32(Iocore.np2sysp + _NP2SYSP.outval, dat << 24 | ld32(Iocore.np2sysp + _NP2SYSP.outval) >>> 8);
    }

    public static void np2sysp_o7ef(int port, int dat) {
        int cmd = 0;
        int cmdterm = 0;
        st8(Iocore.np2sysp + _NP2SYSP.substr + ld32(Iocore.np2sysp + _NP2SYSP.strpos), (byte) dat);
        cmd = np2spcmd;
        cmdterm = cmd + 20 * SYSPCMD.SIZEOF;
        while (cmd < cmdterm) {
            if (np2syspcmp(ld32(cmd + SYSPCMD.key)) == 0) {
                Fn.V_II(ld32(cmd + SYSPCMD.func)).call(ld32(cmd + SYSPCMD.arg1), ld32(cmd + SYSPCMD.arg2));
                break;
            }
            cmd += SYSPCMD.SIZEOF;
        }
        st32(Iocore.np2sysp + _NP2SYSP.strpos, ld32(Iocore.np2sysp + _NP2SYSP.strpos) + 1);
        st32(Iocore.np2sysp + _NP2SYSP.strpos, ld32(Iocore.np2sysp + _NP2SYSP.strpos) & (1 << 4) - 1);
    }

    public static int np2sysp_i7ed(int port) {
        int ret = 0;
        ret = ld32(Iocore.np2sysp + _NP2SYSP.inpval) & 0xff;
        st32(Iocore.np2sysp + _NP2SYSP.inpval, ret << 24 | ld32(Iocore.np2sysp + _NP2SYSP.inpval) >>> 8);
        return ret;
    }

    public static int np2sysp_i7ef(int port) {
        int ret = 0;
        ret = lds8(Iocore.np2sysp + _NP2SYSP.outstr + ld32(Iocore.np2sysp + _NP2SYSP.outpos)) & 0xff;
        if (ret != 0) {
            st32(Iocore.np2sysp + _NP2SYSP.outpos, ld32(Iocore.np2sysp + _NP2SYSP.outpos) + 1);
            st32(Iocore.np2sysp + _NP2SYSP.outpos, ld32(Iocore.np2sysp + _NP2SYSP.outpos) & (1 << 4) - 1);
        }
        return ret;
    }

    /**
     * ---- I/F
     */
    public static void np2sysp_reset(int pConfig) {
        Libc.memset(Iocore.np2sysp, 0, _NP2SYSP.SIZEOF);
    }

    public static void np2sysp_bind() {
        Iocore.iocore_attachout(0x07ed, fp_np2sysp_o7ed);
        Iocore.iocore_attachout(0x07ef, fp_np2sysp_o7ef);
        Iocore.iocore_attachinp(0x07ed, fp_np2sysp_i7ed);
        Iocore.iocore_attachinp(0x07ef, fp_np2sysp_i7ef);
    }
}
