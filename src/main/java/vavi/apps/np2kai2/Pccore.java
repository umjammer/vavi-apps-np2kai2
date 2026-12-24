// ported from np2kai: pccore.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.bios.Bios;
import vavi.apps.np2kai2.bios.Bios18;
import vavi.apps.np2kai2.bios.Biosmem_h;
import vavi.apps.np2kai2.cbus.Amd98;
import vavi.apps.np2kai2.cbus.Cbuscore;
import vavi.apps.np2kai2.cbus.Gpibio;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.cbus.Mpu98ii;
import vavi.apps.np2kai2.cbus.Pc9861k;
import vavi.apps.np2kai2.cbus.Smpu98;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.fdd.Diskdrv;
import vavi.apps.np2kai2.fdd.Fdd_mtr;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.font.Font;
import vavi.apps.np2kai2.generic.Hostdrv;
import vavi.apps.np2kai2.generic.Hostdrv9x;
import vavi.apps.np2kai2.generic.Hostdrvnt;
import vavi.apps.np2kai2.i386c.Cpucore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.io.Artic;
import vavi.apps.np2kai2.io.Bmsio;
import vavi.apps.np2kai2.io.Fdc;
import vavi.apps.np2kai2.io.Gdc;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Gdc_sub;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Mouseif;
import vavi.apps.np2kai2.io.Pcidev;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.io.Printif;
import vavi.apps.np2kai2.io.Serial;
import vavi.apps.np2kai2.io.Upd4990;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Soundmng;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.sound.Adpcmc;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.sound.Cs4231c;
import vavi.apps.np2kai2.sound.Ct1741c;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Oplgenc;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Pcm86c;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Tms3631c;
import vavi.apps.np2kai2.sound.Ymzadpcmc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABCFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.TRAM_T;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.vram.Dispsync;
import vavi.apps.np2kai2.vram.Makegrex;
import vavi.apps.np2kai2.vram.Makegrph;
import vavi.apps.np2kai2.vram.Maketext;
import vavi.apps.np2kai2.vram.Maketgrp;
import vavi.apps.np2kai2.vram.Palettes;
import vavi.apps.np2kai2.vram.Scrndraw;
import vavi.apps.np2kai2.vram.Videofilter;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Wab;
import vavi.apps.np2kai2.wab.Wab_rly;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pccore.c
 */
@SuppressWarnings("unused")
public final class Pccore {

    private Pccore() {}

    public static final int np2version = alloc(18, 4);
    public static final int np2cfg = alloc(NP2CFG.SIZEOF, 8);
    public static final int pccore = alloc(PCCORE.SIZEOF, 4);
    public static final int pcstat = alloc(PCSTAT.SIZEOF, 4);
    /**
     * UINT8	screenupdate = 3;
     * int		screendispflag = 1;
     */
    public static int soundrenewal = 0;
    /**
     * BOOL	drawframe;
     */
    public static int drawcount = 0;
    public static final int enable_fmgen = alloc(1, 4);
    public static final int pccore_setdefault_def = alloc(NP2CFG.SIZEOF, 8);
    public static int pccore_exec_baseclk = 0;

    public static final int fp_screendisp = fn((Fn.V_I) Pccore::screendisp);
    public static final int fp_screenvsync = fn((Fn.V_I) Pccore::screenvsync);

    static final int s_0 = cstr("GenuineIntel");
    static final int s_1 = cstr("Intel(R) 80386 Processor ");
    static final int s_2 = cstr("Intel(R) i486SX Processor ");
    static final int s_3 = cstr("Intel(R) i486DX Processor ");
    static final int s_4 = cstr("Intel(R) Pentium(R) Processor ");
    static final int s_5 = cstr("Intel(R) Pentium(R) with MMX ");
    static final int s_6 = cstr("Intel(R) Pentium(R) Pro CPU ");
    static final int s_7 = cstr("Intel(R) Pentium(R) II CPU ");
    static final int s_8 = cstr("Intel(R) Pentium(R) III CPU ");
    static final int s_9 = cstr("Intel(R) Pentium(R) M processor ");
    static final int s_10 = cstr("Intel(R) Pentium(R) 4 CPU ");
    static final int s_11 = cstr("Intel(R) Core(TM)2 CPU ");
    static final int s_12 = cstr("Intel(R) Core(TM)2 CPU SSE4.1 ");
    static final int s_13 = cstr("Intel(R) Core(TM) i3/5/7 CPU ");
    static final int s_14 = cstr("AuthenticAMD");
    static final int s_15 = cstr("AMD-K6(tm) 3D processor ");
    static final int s_16 = cstr("AMD-K6(tm) 3D+ Processor ");
    static final int s_17 = cstr("AMD-K7(tm) Processor ");
    static final int s_18 = cstr("AMD Athlon(tm) XP ");
    static final int s_19 = cstr("AMD Athlon(tm) 64 Processor ");
    static final int s_20 = cstr("AMD Phenom(tm) Processor ");
    static final int s_21 = cstr("Neko Project");
    static final int s_22 = cstr("Neko Processor II ");
    static final int s_23 = cstr("Neko Processor ");
    static final int s_24 = cstr(" ");

    /** initial values of the static data */
    public static void init_() {
        stz(np2version, "0.86.0.22 unknown");
        st8(np2cfg + NP2CFG.DISPSYNC, 1);
        st8(np2cfg + NP2CFG.realpal, 32);
        st16(np2cfg + NP2CFG.skiplight, 0x40);
        init8(np2cfg + NP2CFG.dipsw, 0x3e, 0xe3, 0x7b);
        init8(np2cfg + NP2CFG.wait_, 1, 1, 6, 1, 8, 1);
        st8(np2cfg + NP2CFG.davolume, 128);
        st8(np2cfg + NP2CFG.modelnum, 0x00);
        st8(np2cfg + NP2CFG.timerfix, 1);
        st8(np2cfg + NP2CFG.consttsc, 1);
        st8(np2cfg + NP2CFG.idebaddr, 0xD8);
        stz(np2cfg + NP2CFG.model, "VX");
        st32(np2cfg + NP2CFG.baseclock, Pccore_h.PCBASECLOCK25);
        st32(np2cfg + NP2CFG.multiple, 20);
        st8(np2cfg + NP2CFG.usebios, 1);
        init8(np2cfg + NP2CFG.memsw, 0x48, 0x05, 0x04, 0x08, 0x01, 0x00, 0x00, 0x6e);
        st8(np2cfg + NP2CFG.ITF_WORK, 1);
        st16(np2cfg + NP2CFG.EXTMEM, 13);
        st8(np2cfg + NP2CFG.grcg, 2);
        st8(np2cfg + NP2CFG.color16, 1);
        st32(np2cfg + NP2CFG.BG_COLOR, 0x000000);
        st32(np2cfg + NP2CFG.FG_COLOR, 0xffffff);
        st32(np2cfg + NP2CFG.samplingrate, 44100);
        st16(np2cfg + NP2CFG.delayms, 150);
        st8(np2cfg + NP2CFG.SOUND_SW, 4);
        st8(np2cfg + NP2CFG.snd26opt, 0xd1);
        st8(np2cfg + NP2CFG.snd86opt, 0x7f);
        st8(np2cfg + NP2CFG.spbopt, 0xd1);
        st8(np2cfg + NP2CFG.spb_x, 1);
        st16(np2cfg + NP2CFG.snd118io, 0x0188);
        st8(np2cfg + NP2CFG.snd118id, 0x80);
        st8(np2cfg + NP2CFG.snd118dma, 3);
        st8(np2cfg + NP2CFG.snd118irqf, 12);
        st8(np2cfg + NP2CFG.snd118irqp, 12);
        st8(np2cfg + NP2CFG.snd118irqm, 0xff);
        st8(np2cfg + NP2CFG.sndwssid, 0x70);
        st8(np2cfg + NP2CFG.sndwssdma, 1);
        st8(np2cfg + NP2CFG.sndwssirq, 3);
        st16(np2cfg + NP2CFG.sndwsio, 0x0188);
        st8(np2cfg + NP2CFG.sndwsdma, 3);
        st8(np2cfg + NP2CFG.sndwsirq, 12);
        st8(np2cfg + NP2CFG.sndwspnp, 1);
        st8(np2cfg + NP2CFG.sndwspcm, 1);
        st8(np2cfg + NP2CFG.sndsb16io, 0xd2);
        st8(np2cfg + NP2CFG.sndsb16dma, 3);
        st8(np2cfg + NP2CFG.sndsb16irq, 5);
        st8(np2cfg + NP2CFG.BEEP_VOL, 3);
        init8(np2cfg + NP2CFG.vol14, 0x0c, 0x0c, 0x08, 0x06, 0x03, 0x0c);
        st8(np2cfg + NP2CFG.vol_master, 100);
        st8(np2cfg + NP2CFG.vol_fm, 64);
        st8(np2cfg + NP2CFG.vol_ssg, 64);
        st8(np2cfg + NP2CFG.vol_adpcm, 64);
        st8(np2cfg + NP2CFG.vol_pcm, 64);
        st8(np2cfg + NP2CFG.vol_rhythm, 64);
        st8(np2cfg + NP2CFG.vol_midi, 128);
        st8(np2cfg + NP2CFG.mpuenable, 1);
        st8(np2cfg + NP2CFG.mpuopt, 0x82);
        st8(np2cfg + NP2CFG.smpuopt, 0x82);
        init8(np2cfg + NP2CFG.pc9861sw, 0x17, 0x04, 0x17);
        init8(np2cfg + NP2CFG.pc9861jmp, 0x0c, 0x0c, 0x02, 0x10, 0x3f, 0x3f);
        st8(np2cfg + NP2CFG.usefmgen, 1);
        st8(np2cfg + NP2CFG.fddequip, 3);
        st8(np2cfg + NP2CFG.MOTORVOL, 50);
        st16(np2cfg + NP2CFG.fddSndVol, 100);
        st16(np2cfg + NP2CFG.boardSndVol, 100);
        st8(np2cfg + NP2CFG.hdrvenable, 1);
        init8(np2cfg + NP2CFG.idetype, Sxsi_h.SXSIDEV_HDD, Sxsi_h.SXSIDEV_HDD, Sxsi_h.SXSIDEV_CDROM, Sxsi_h.SXSIDEV_HDD);
        st8(np2cfg + NP2CFG.idebios, 1);
        st8(np2cfg + NP2CFG.autoidebios, 1);
        st16(np2cfg + NP2CFG.lgy98io, 0x10D0);
        st8(np2cfg + NP2CFG.lgy98irq, 5);
        init8(np2cfg + NP2CFG.lgy98mac, 0x00, 0x40, 0x26, 0x12, 0x34, 0x56);
        st16(np2cfg + NP2CFG.gd5430type, 0x5B);
        st8(np2cfg + NP2CFG.gd5430melofs, 0x0);
        st8(np2cfg + NP2CFG.gpibirq, 12);
        st8(np2cfg + NP2CFG.gpibmode, 1);
        st16(np2cfg + NP2CFG.sysiomsk, 0xff00);
        st8(np2cfg + NP2CFG.biosioemu, 1);
        stz(np2cfg + NP2CFG.cpu_vendor, "GenuineIntel");
        st32(np2cfg + NP2CFG.cpu_family, 6);
        st32(np2cfg + NP2CFG.cpu_model, 7);
        st32(np2cfg + NP2CFG.cpu_stepping, 2);
        st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25);
        stz(np2cfg + NP2CFG.cpu_brandstring, "Intel(R) Pentium(R) III CPU ");
        st32(np2cfg + NP2CFG.cpu_brandid, 0xffffffff);
        st8(np2cfg + NP2CFG.fpu_type, Pccore_h.FPU_TYPE_SOFTFLOAT);
        st8(np2cfg + NP2CFG.memcheckspeed, 1);
        st8(np2cfg + NP2CFG.usecdecc, 1);
        st32(np2cfg + NP2CFG.emuspeed, 100);
        st8(np2cfg + NP2CFG.gdcwovrg, 1);
        st8(np2cfg + NP2CFG.vf1_pcount, 3);
        init8(np2cfg + NP2CFG.vf1_profile, 3, 2);
        init8(np2cfg + NP2CFG.vf1_profile + 2, 3, 2);
        init8(np2cfg + NP2CFG.vf1_profile + 4, 3, 2);
        init32(np2cfg + NP2CFG.vf1_param, 1, 1);
        init32(np2cfg + NP2CFG.vf1_param + 96, 1, 2, 6);
        init32(np2cfg + NP2CFG.vf1_param + 192, 1, 3, 8, 0, 0, 255);
        st16(np2cfg + NP2CFG.keyrepeat_delay, 500);
        st16(np2cfg + NP2CFG.keyrepeat_interval, 50);
        st32(pccore + PCCORE.baseclock, Pccore_h.PCBASECLOCK25);
        st32(pccore + PCCORE.multiple, 20);
        st8(pccore + PCCORE.model, Pccore_h.PCMODEL_VX);
        init8(pccore + PCCORE.dipsw, 0x3e, 0xe3, 0x7b);
        st32(pccore + PCCORE.sound, Pccore_h.SOUNDID_NONE);
        st32(pccore + PCCORE.realclock, Pccore_h.PCBASECLOCK25 * 20);
        st8(pcstat + PCSTAT.screenupdate, 3);
        st8(pcstat + PCSTAT.screendispflag, 1 == 1 ? 1 : 0);
        st8(pcstat + PCSTAT.drawframe, 1 == 0 ? 1 : 0);
        st8(pcstat + PCSTAT.hardwarereset, 1 == 0 ? 1 : 0);
        st8(pccore_setdefault_def + NP2CFG.DISPSYNC, 1);
        st8(pccore_setdefault_def + NP2CFG.realpal, 32);
        st16(pccore_setdefault_def + NP2CFG.skiplight, 0x40);
        init8(pccore_setdefault_def + NP2CFG.dipsw, 0x3e, 0xe3, 0x7b);
        init8(pccore_setdefault_def + NP2CFG.wait_, 1, 1, 6, 1, 8, 1);
        st8(pccore_setdefault_def + NP2CFG.davolume, 128);
        st8(pccore_setdefault_def + NP2CFG.modelnum, 0x00);
        st8(pccore_setdefault_def + NP2CFG.timerfix, 1);
        st8(pccore_setdefault_def + NP2CFG.consttsc, 1);
        st8(pccore_setdefault_def + NP2CFG.idebaddr, 0xD8);
        stz(pccore_setdefault_def + NP2CFG.model, "VX");
        st32(pccore_setdefault_def + NP2CFG.baseclock, Pccore_h.PCBASECLOCK25);
        st32(pccore_setdefault_def + NP2CFG.multiple, 20);
        st8(pccore_setdefault_def + NP2CFG.usebios, 1);
        init8(pccore_setdefault_def + NP2CFG.memsw, 0x48, 0x05, 0x04, 0x08, 0x01, 0x00, 0x00, 0x6e);
        st8(pccore_setdefault_def + NP2CFG.ITF_WORK, 1);
        st16(pccore_setdefault_def + NP2CFG.EXTMEM, 13);
        st8(pccore_setdefault_def + NP2CFG.grcg, 2);
        st8(pccore_setdefault_def + NP2CFG.color16, 1);
        st32(pccore_setdefault_def + NP2CFG.BG_COLOR, 0x000000);
        st32(pccore_setdefault_def + NP2CFG.FG_COLOR, 0xffffff);
        st32(pccore_setdefault_def + NP2CFG.samplingrate, 44100);
        st16(pccore_setdefault_def + NP2CFG.delayms, 93);
        st8(pccore_setdefault_def + NP2CFG.SOUND_SW, 4);
        st8(pccore_setdefault_def + NP2CFG.snd26opt, 0xd1);
        st8(pccore_setdefault_def + NP2CFG.snd86opt, 0x7f);
        st8(pccore_setdefault_def + NP2CFG.spbopt, 0xd1);
        st8(pccore_setdefault_def + NP2CFG.spb_x, 1);
        st16(pccore_setdefault_def + NP2CFG.snd118io, 0x0188);
        st8(pccore_setdefault_def + NP2CFG.snd118id, 0x80);
        st8(pccore_setdefault_def + NP2CFG.snd118dma, 3);
        st8(pccore_setdefault_def + NP2CFG.snd118irqf, 12);
        st8(pccore_setdefault_def + NP2CFG.snd118irqp, 12);
        st8(pccore_setdefault_def + NP2CFG.snd118irqm, 0xff);
        st8(pccore_setdefault_def + NP2CFG.sndwssid, 0x70);
        st8(pccore_setdefault_def + NP2CFG.sndwssdma, 1);
        st8(pccore_setdefault_def + NP2CFG.sndwssirq, 3);
        st16(pccore_setdefault_def + NP2CFG.sndwsio, 0x0188);
        st8(pccore_setdefault_def + NP2CFG.sndwsdma, 3);
        st8(pccore_setdefault_def + NP2CFG.sndwsirq, 12);
        st8(pccore_setdefault_def + NP2CFG.sndwspnp, 1);
        st8(pccore_setdefault_def + NP2CFG.sndwspcm, 1);
        st8(pccore_setdefault_def + NP2CFG.sndsb16io, 0xd2);
        st8(pccore_setdefault_def + NP2CFG.sndsb16dma, 3);
        st8(pccore_setdefault_def + NP2CFG.sndsb16irq, 5);
        st8(pccore_setdefault_def + NP2CFG.BEEP_VOL, 3);
        init8(pccore_setdefault_def + NP2CFG.vol14, 0x0c, 0x0c, 0x08, 0x06, 0x03, 0x0c);
        st8(pccore_setdefault_def + NP2CFG.vol_master, 100);
        st8(pccore_setdefault_def + NP2CFG.vol_fm, 64);
        st8(pccore_setdefault_def + NP2CFG.vol_ssg, 64);
        st8(pccore_setdefault_def + NP2CFG.vol_adpcm, 64);
        st8(pccore_setdefault_def + NP2CFG.vol_pcm, 64);
        st8(pccore_setdefault_def + NP2CFG.vol_rhythm, 64);
        st8(pccore_setdefault_def + NP2CFG.vol_midi, 128);
        st8(pccore_setdefault_def + NP2CFG.mpuenable, 1);
        st8(pccore_setdefault_def + NP2CFG.mpuopt, 0x82);
        st8(pccore_setdefault_def + NP2CFG.smpuopt, 0x82);
        init8(pccore_setdefault_def + NP2CFG.pc9861sw, 0x17, 0x04, 0x17);
        init8(pccore_setdefault_def + NP2CFG.pc9861jmp, 0x0c, 0x0c, 0x02, 0x10, 0x3f, 0x3f);
        st8(pccore_setdefault_def + NP2CFG.usefmgen, 1);
        st8(pccore_setdefault_def + NP2CFG.fddequip, 3);
        st8(pccore_setdefault_def + NP2CFG.MOTORVOL, 50);
        st16(pccore_setdefault_def + NP2CFG.fddSndVol, 100);
        st16(pccore_setdefault_def + NP2CFG.boardSndVol, 100);
        st8(pccore_setdefault_def + NP2CFG.hdrvenable, 1);
        init8(pccore_setdefault_def + NP2CFG.idetype, Sxsi_h.SXSIDEV_HDD, Sxsi_h.SXSIDEV_CDROM, Sxsi_h.SXSIDEV_HDD, Sxsi_h.SXSIDEV_HDD);
        st16(pccore_setdefault_def + NP2CFG.lgy98io, 0x10D0);
        st8(pccore_setdefault_def + NP2CFG.lgy98irq, 1);
        init8(pccore_setdefault_def + NP2CFG.lgy98mac, 0x00, 0x40, 0x26, 0x12, 0x34, 0x56);
        st16(pccore_setdefault_def + NP2CFG.gd5430type, 0x5B);
        st8(pccore_setdefault_def + NP2CFG.gd5430melofs, 0x0);
        st8(pccore_setdefault_def + NP2CFG.gpibirq, 12);
        st8(pccore_setdefault_def + NP2CFG.gpibmode, 1);
        st16(pccore_setdefault_def + NP2CFG.sysiomsk, 0xff00);
        st8(pccore_setdefault_def + NP2CFG.biosioemu, 1);
        stz(pccore_setdefault_def + NP2CFG.cpu_vendor, "GenuineIntel");
        st32(pccore_setdefault_def + NP2CFG.cpu_family, 6);
        st32(pccore_setdefault_def + NP2CFG.cpu_model, 7);
        st32(pccore_setdefault_def + NP2CFG.cpu_stepping, 2);
        st32(pccore_setdefault_def + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25);
        stz(pccore_setdefault_def + NP2CFG.cpu_brandstring, "Intel(R) Pentium(R) III CPU ");
        st32(pccore_setdefault_def + NP2CFG.cpu_brandid, 0xffffffff);
        st8(pccore_setdefault_def + NP2CFG.fpu_type, Pccore_h.FPU_TYPE_SOFTFLOAT);
        st8(pccore_setdefault_def + NP2CFG.memcheckspeed, 1);
        st8(pccore_setdefault_def + NP2CFG.usepegcplane, 1);
        st8(pccore_setdefault_def + NP2CFG.usecdecc, 1);
        st32(pccore_setdefault_def + NP2CFG.emuspeed, 100);
        st8(pccore_setdefault_def + NP2CFG.gdcwovrg, 1);
        st8(pccore_setdefault_def + NP2CFG.vf1_pcount, 3);
        init8(pccore_setdefault_def + NP2CFG.vf1_profile, 3, 2);
        init8(pccore_setdefault_def + NP2CFG.vf1_profile + 2, 3, 2);
        init8(pccore_setdefault_def + NP2CFG.vf1_profile + 4, 3, 2);
        init32(pccore_setdefault_def + NP2CFG.vf1_param, 1, 1);
        init32(pccore_setdefault_def + NP2CFG.vf1_param + 96, 1, 2, 6);
        init32(pccore_setdefault_def + NP2CFG.vf1_param + 192, 1, 3, 8, 0, 0, 255);
        st16(pccore_setdefault_def + NP2CFG.keyrepeat_delay, 500);
        st16(pccore_setdefault_def + NP2CFG.keyrepeat_interval, 50);
    }

    public static void getbiospath(int path, int fname, int maxlen) {
        int p = 0;
        p = np2cfg + NP2CFG.biospath;
        if (lds8(p) != 0) {
            Milstr.milutf8_ncpy(path, p, maxlen);
            Dosio.file_setseparator(path, maxlen);
            Dosio.file_catname(path, fname, maxlen);
        } else {
            Milstr.milutf8_ncpy(path, Dosio.file_getcd(fname), maxlen);
        }
    }

    public static void pccore_set(int pConfig) {
        int model = 0;
        int multiple = 0;
        int extsize = 0;
        Libc.memset(pccore, 0, PCCORE.SIZEOF);
        model = Pccore_h.PCMODEL_VX;
        if (Milstr.milutf8_cmp(pConfig + NP2CFG.model, Strres.str_VM) == 0) {
            model = Pccore_h.PCMODEL_VM;
        } else if (Milstr.milutf8_cmp(pConfig + NP2CFG.model, Strres.str_EPSON) == 0) {
            model = Pccore_h.PCMODEL_EPSON | Pccore_h.PCMODEL_VM;
        }
        st8(pccore + PCCORE.model, model);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type, 0);
        if ((ldu8(pConfig + NP2CFG.dipsw + 2) & 0x80) != 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type, 0x01);
        }
        if (Integer.compareUnsigned(ld32(np2cfg + NP2CFG.baseclock), (Pccore_h.PCBASECLOCK25 + Pccore_h.PCBASECLOCK20) / 2) >= 0) {
            st32(pccore + PCCORE.baseclock, Pccore_h.PCBASECLOCK25);
            // 2.5MHz
            st8(pccore + PCCORE.cpumode, 0);
        } else {
            st32(pccore + PCCORE.baseclock, Pccore_h.PCBASECLOCK20);
            // 2.0MHz
            st8(pccore + PCCORE.cpumode, Pccore_h.CPUMODE_8MHZ);
        }
        multiple = ld32(pConfig + NP2CFG.multiple);
        if (multiple == 0) {
            multiple = 1;
        } else if (Integer.compareUnsigned(multiple, 2048) > 0) {
            multiple = 2048;
        }
        st32(pccore + PCCORE.multiple, multiple);
        st32(pccore + PCCORE.maxmultiple, ld32(pccore + PCCORE.multiple));
        st32(pccore + PCCORE.realclock, ld32(pccore + PCCORE.baseclock) * multiple);
        // HDDの接続 (I/Oの使用状態が変わるので..
        if ((ldu8(pConfig + NP2CFG.dipsw + 1) & 0x20) != 0) {
            st8(pccore + PCCORE.hddif, ldu8(pccore + PCCORE.hddif) | Pccore_h.PCHDD_IDE);
            Sxsi.sxsi_setdevtype(0x00, ldu8(np2cfg + NP2CFG.idetype));
            Sxsi.sxsi_setdevtype(0x01, ldu8(np2cfg + NP2CFG.idetype + 1));
            Sxsi.sxsi_setdevtype(0x02, ldu8(np2cfg + NP2CFG.idetype + 2));
            Sxsi.sxsi_setdevtype(0x03, ldu8(np2cfg + NP2CFG.idetype + 3));
        } else {
            Sxsi.sxsi_setdevtype(0x02, Sxsi_h.SXSIDEV_NC);
            Sxsi.sxsi_setdevtype(0x03, Sxsi_h.SXSIDEV_NC);
        }
        // 拡張メモリ
        extsize = 0;
        if ((ldu8(pConfig + NP2CFG.dipsw + 2) & 0x80) == 0) {
            extsize = ldu16(np2cfg + NP2CFG.EXTMEM);
            extsize = extsize < 4000 ? extsize : 4000;
        }
        st16(pccore + PCCORE.extmem, extsize);
        Libc.memcpy(pccore + PCCORE.dipsw, pConfig + NP2CFG.dipsw, 3);
        // サウンドボードの接続
        st32(pccore + PCCORE.sound, ldu8(pConfig + NP2CFG.SOUND_SW));
        // その他CBUSの接続
        st32(pccore + PCCORE.device, 0);
        if (ldu8(pConfig + NP2CFG.pc9861enable) != 0) {
            st32(pccore + PCCORE.device, ld32(pccore + PCCORE.device) | Pccore_h.PCCBUS_PC9861K);
        }
        if (ldu8(pConfig + NP2CFG.smpuenable) != 0) {
            st32(pccore + PCCORE.device, ld32(pccore + PCCORE.device) | Pccore_h.PCCBUS_SMPU98);
        } else if (ldu8(pConfig + NP2CFG.mpuenable) != 0) {
            st32(pccore + PCCORE.device, ld32(pccore + PCCORE.device) | Pccore_h.PCCBUS_MPU98);
        }
    }

    public static void sound_init() {
        int rate = 0;
        rate = ld32(np2cfg + NP2CFG.samplingrate);
        if (Sound.sound_create(rate, ldu16(np2cfg + NP2CFG.delayms)) != Common_h.SUCCESS) {
            rate = 0;
        }
        Fdd_mtr.fddmtrsnd_initialize(rate);
        Wab_rly.wabrlysnd_initialize(rate);
        Beepc.beep_initialize(rate);
        Beepc.beep_setvol(ldu8(np2cfg + NP2CFG.BEEP_VOL));
        Tms3631c.tms3631_initialize(rate);
        Tms3631c.tms3631_setvol(np2cfg + NP2CFG.vol14);
        Opngenc.opngen_initialize(rate);
        Opngenc.opngen_setvol(ldu8(np2cfg + NP2CFG.vol_fm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Psggenc.psggen_initialize(rate);
        Psggenc.psggen_setvol(ldu8(np2cfg + NP2CFG.vol_ssg) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Rhythmc.rhythm_initialize(rate);
        Rhythmc.rhythm_setvol(ldu8(np2cfg + NP2CFG.vol_rhythm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Adpcmc.adpcm_initialize(rate);
        Adpcmc.adpcm_setvol(ldu8(np2cfg + NP2CFG.vol_adpcm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Ymzadpcmc.ymzadpcm_initialize(rate);
        Ymzadpcmc.ymzadpcm_setvol(ldu8(np2cfg + NP2CFG.vol_adpcm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Pcm86c.pcm86gen_initialize(rate);
        Pcm86c.pcm86gen_setvol(ldu8(np2cfg + NP2CFG.vol_pcm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
        Cs4231c.cs4231_initialize(rate);
        Ct1741c.ct1741_initialize(rate);
        Amd98.amd98_initialize(rate);
        Oplgenc.oplgen_initialize(rate);
        Oplgenc.oplgen_setvol(ldu8(np2cfg + NP2CFG.vol_fm) * ldu8(np2cfg + NP2CFG.vol_master) / 100);
    }

    public static void sound_term() {
        Soundmng.soundmng_stop();
        Amd98.amd98_deinitialize();
        Rhythmc.rhythm_deinitialize();
        Beepc.beep_deinitialize();
        Wab_rly.wabrlysnd_deinitialize();
        Fdd_mtr.fddmtrsnd_deinitialize();
        Sound.sound_destroy();
    }

    public static void pccore_setdefault() {
        copy(np2cfg, pccore_setdefault_def, NP2CFG.SIZEOF);
        // Merge latest specifications into the working base
        st8(np2cfg + NP2CFG.BEEP_VOL, 2);
        // Mid
        st8(np2cfg + NP2CFG.memcheckspeed, 8);
        // Fast memory check: ON
        st8(np2cfg + NP2CFG.ITF_WORK, 1);
        // Ensure POST screen with BEEP
        st8(np2cfg + NP2CFG.usecdecc, 1);
        st16(np2cfg + NP2CFG.EXTMEM, 32);
        // 32MB for NP21
        // 13MB for NP2
        st16(np2cfg + NP2CFG.sysiomsk, 0xd1);
        // 16bit I/O port addressing ON
        st8(np2cfg + NP2CFG.MOTOR, 0);
        // HDD seek sound: OFF
        st8(np2cfg + NP2CFG.MOTORVOL, 0);
        st8(np2cfg + NP2CFG.wabasw, 1);
        // CRT relay sound OFF (1: no sound)
        st8(np2cfg + NP2CFG.usegd5430, 1);
        st8(np2cfg + NP2CFG.ga98nb_bigscrn_ex, 1);
        st8(np2cfg + NP2CFG.mpuopt, 0x82);
    }

    public static void pccore_init() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type, 0);
        if ((ldu8(np2cfg + NP2CFG.dipsw + 2) & 0x80) != 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type, 0x01);
        }
        Cpucore.i386c_initialize();
        Pic.pic_initialize();
        {
            int vf_i = 0;
            int vf_j = 0;
            Videofilter.hVFMng1 = Videofilter.VideoFilter_Init(640, 480, 25, 10);
            Videofilter.VideoFilterMng_LoadSetting(Videofilter.hVFMng1, ldu8(np2cfg + NP2CFG.vf1_enable), ldu8(np2cfg + NP2CFG.vf1_pcount), ldu8(np2cfg + NP2CFG.vf1_pno));
            for (vf_j = 0; vf_j < ldu8(np2cfg + NP2CFG.vf1_pcount); vf_j = vf_j + 1 & 0xff) {
                Videofilter.VideoFilter_LoadProfile(Videofilter.hVFMng1, vf_j, ldu8(np2cfg + NP2CFG.vf1_profile + vf_j * 2), ldu8(np2cfg + NP2CFG.vf1_profile + vf_j * 2 + 1));
                for (vf_i = 0; vf_i < ldu8(np2cfg + NP2CFG.vf1_profile + vf_j * 2); vf_i = vf_i + 1 & 0xff) {
                    Videofilter.VideoFilter_LoadFilter(Videofilter.hVFMng1, vf_j, vf_i, np2cfg + NP2CFG.vf1_param + vf_j * 96 + vf_i * 32);
                }
            }
        }
        Palettes.pal_initlcdtable();
        Palettes.pal_makelcdpal();
        Palettes.pal_makeskiptable();
        Dispsync.dispsync_initialize();
        Sxsi.sxsi_initialize();
        Font.font_initialize();
        Font.font_load(np2cfg + NP2CFG.fontfile, 1 == 1 ? 1 : 0, np2cfg + NP2CFG.fontface);
        Maketext.maketext_initialize();
        Makegrph.makegrph_initialize();
        Gdc_sub.gdcsub_initialize();
        Fddfile.fddfile_initialize();
        st8(enable_fmgen, 0);
        if (ldu8(np2cfg + NP2CFG.usefmgen) == 1) {
            st8(enable_fmgen, 1);
        }
        // SUPPORT_FMGEN
        Fmboard.fmboard_construct();
        sound_init();
        Serial.rs232c_construct();
        Mpu98ii.mpu98ii_construct();
        Smpu98.smpu98_construct();
        Pc9861k.pc9861k_initialize();
        Iocore.iocore_create();
        Ideio.ideio_initialize();
        Hostdrv.hostdrv_initialize();
        Hostdrvnt.hostdrvNT_initialize();
        Gpibio.gpibio_initialize();
    }

    public static void pccore_term() {
        Gpibio.gpibio_shutdown();
        Hostdrvnt.hostdrvNT_deinitialize();
        Hostdrv.hostdrv_deinitialize();
        sound_term();
        Fmboard.fmboard_destruct();
        Fddfile.fdd_eject(0);
        Fddfile.fdd_eject(1);
        Fddfile.fdd_eject(2);
        Fddfile.fdd_eject(3);
        Ideio.ideio_deinitialize();
        Iocore.iocore_destroy();
        Pc9861k.pc9861k_deinitialize();
        Smpu98.smpu98_destruct();
        Mpu98ii.mpu98ii_destruct();
        Serial.rs232c_destruct();
        Printif.printif_finalize();
        Font.hook_fontrom_flush();
        Font.hook_fontrom_defdisable();
        Sxsi.sxsi_alltrash();
        {
            int vf_i = 0;
            int vf_j = 0;
            Videofilter.VideoFilterMng_SaveSetting(Videofilter.hVFMng1, np2cfg + NP2CFG.vf1_enable, np2cfg + NP2CFG.vf1_pcount, np2cfg + NP2CFG.vf1_pno);
            for (vf_j = 0; vf_j < ldu8(np2cfg + NP2CFG.vf1_pcount); vf_j = vf_j + 1 & 0xff) {
                Videofilter.VideoFilter_SaveProfile(Videofilter.hVFMng1, np2cfg + NP2CFG.vf1_profile + vf_j * 2, np2cfg + NP2CFG.vf1_profile + vf_j * 2 + 1, vf_j);
                for (vf_i = 0; vf_i < ldu8(np2cfg + NP2CFG.vf1_profile + vf_j * 2); vf_i = vf_i + 1 & 0xff) {
                    Videofilter.VideoFilter_SaveFilter(Videofilter.hVFMng1, np2cfg + NP2CFG.vf1_param + vf_j * 96 + vf_i * 32, vf_j, vf_i);
                }
            }
            Videofilter.VideoFilter_Deinit(Videofilter.hVFMng1);
        }
        Pic.pic_deinitialize();
        Ia32.ia32_setextsize(0 << 20);
        // メモリ解放
    }

    public static void pccore_cfgupdate() {
        int renewal = 0;
        int i = 0;
        renewal = 1 == 0 ? 1 : 0;
        for (i = 0; i < 8; i++) {
            if (ldu8(np2cfg + NP2CFG.memsw + i) != ldu8(Cpumem.mem + (Biosmem_h.MEMX_MSW + i * 4))) {
                st8(np2cfg + NP2CFG.memsw + i, ldu8(Cpumem.mem + (Biosmem_h.MEMX_MSW + i * 4)));
                renewal = 1 == 1 ? 1 : 0;
            }
        }
        for (i = 0; i < 3; i++) {
            if (ldu8(np2cfg + NP2CFG.dipsw + i) != ldu8(pccore + PCCORE.dipsw + i)) {
                st8(np2cfg + NP2CFG.dipsw + i, ldu8(pccore + PCCORE.dipsw + i));
                renewal = 1 == 1 ? 1 : 0;
            }
        }
        if (renewal != 0) {
            Sysmng.sysmng_update(Sysmng_h.SYS_UPDATECFG);
        }
    }

    /**
     * Reset the virtual machine
     */
    public static void pccore_reset() {
        int i = 0;
        int epson = 0;
        Soundmng.soundmng_stop();
        st8(enable_fmgen, 0);
        if (ldu8(np2cfg + NP2CFG.usefmgen) == 1) {
            st8(enable_fmgen, 1);
        }
        // SUPPORT_FMGEN
        if (soundrenewal != 0) {
            soundrenewal = 0;
            sound_term();
            sound_init();
        }
        Libc.memset(Cpumem.mem, 0, 0x110000);
        Libc.memset(Cpumem.mem + 0xC0000, 0xff, 0xE8000 - 0xC0000);
        // なぞ
        Libc.memset(Cpumem.mem + 1736704, 0, 0x18000);
        Libc.memset(Cpumem.mem + 1966080, 0, 0x08000);
        Libc.memset(Cpumem.mem + 0x110000, 0, 0x08000);
        // メモリスイッチ
        for (i = 0; i < 8; i++) {
            st8(Cpumem.mem + (0xa3fe2 + i * 4), ldu8(np2cfg + NP2CFG.memsw + i));
        }
        if (ld32(np2cfg + NP2CFG.cpu_family) == 3 && ld32(np2cfg + NP2CFG.cpu_model) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_1);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 4 && ld32(np2cfg + NP2CFG.cpu_model) == 2) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_2);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 4 && ld32(np2cfg + NP2CFG.cpu_model) == 1) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_3);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 2 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_4);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 4 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_5);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 1 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_6);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 3 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_7);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 7 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_8);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 9 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_9);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 15 && ld32(np2cfg + NP2CFG.cpu_model) == 2 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_10);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 15 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_11);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 23 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_12);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 37 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & 1 << 31) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_13);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 8) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_15);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 9) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_16);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 1) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_17);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 6) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_18);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 15 && ld32(np2cfg + NP2CFG.cpu_model) == 4) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_19);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 15 && ld32(np2cfg + NP2CFG.cpu_model) == 44) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_19);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 16 && ld32(np2cfg + NP2CFG.cpu_model) == 2) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_20);
        } else if (ld32(np2cfg + NP2CFG.cpu_family) == 0 && ld32(np2cfg + NP2CFG.cpu_model) == 0 && ld32(np2cfg + NP2CFG.cpu_stepping) == 0 && ld32(np2cfg + NP2CFG.cpu_feature) == 0) {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_21);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_22);
        } else {
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_21);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_23);
        }
        if (Libc.strlen(np2cfg + NP2CFG.cpu_vendor_o) != 0) {
            Libc.memset(np2cfg + NP2CFG.cpu_vendor, 0, 12);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, np2cfg + NP2CFG.cpu_vendor_o);
            // 字数が足りない時スペースで埋める
            for (i = 0; i < 12; i++) {
                if (lds8(np2cfg + NP2CFG.cpu_vendor + i) == 0) {
                    st8(np2cfg + NP2CFG.cpu_vendor + i, ' ');
                }
            }
            st8(np2cfg + NP2CFG.cpu_vendor + 12, 0);
        }
        if (Libc.strlen(np2cfg + NP2CFG.cpu_brandstring_o) != 0) {
            Libc.memset(np2cfg + NP2CFG.cpu_brandstring, 0, 48);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, np2cfg + NP2CFG.cpu_brandstring_o);
            // 最後に1文字スペースを入れる
            Libc.strcat(np2cfg + NP2CFG.cpu_brandstring, s_24);
        }
        Libc.strcpy(Ia32.i386cpuid + I386CPUID.cpu_vendor, np2cfg + NP2CFG.cpu_vendor);
        if (ld32(np2cfg + NP2CFG.cpu_family) == 0 && ld32(np2cfg + NP2CFG.cpu_model) == 0 && ld32(np2cfg + NP2CFG.cpu_stepping) == 0 && ld32(np2cfg + NP2CFG.cpu_feature) == 0 && ld32(np2cfg + NP2CFG.cpu_feature_ex) == 0) {
            // 設定に関係なく全部使えるようにする
            st32(Ia32.i386cpuid + I386CPUID.cpu_family, 6);
            st32(Ia32.i386cpuid + I386CPUID.cpu_model, 7);
            st32(Ia32.i386cpuid + I386CPUID.cpu_stepping, 2);
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11);
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex, 1 << 31 | 1 << 30);
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx, 1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23);
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex_ecx, 1 << 6);
            st32(Ia32.i386cpuid + I386CPUID.cpu_eflags_mask, 0);
            st32(Ia32.i386cpuid + I386CPUID.cpu_brandid, 0);
        } else {
            st32(Ia32.i386cpuid + I386CPUID.cpu_family, ld32(np2cfg + NP2CFG.cpu_family));
            st32(Ia32.i386cpuid + I386CPUID.cpu_model, ld32(np2cfg + NP2CFG.cpu_model));
            st32(Ia32.i386cpuid + I386CPUID.cpu_stepping, ld32(np2cfg + NP2CFG.cpu_stepping));
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature, (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & ld32(np2cfg + NP2CFG.cpu_feature));
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex, (1 << 31 | 1 << 30) & ld32(np2cfg + NP2CFG.cpu_feature_ex));
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx, (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23) & ld32(np2cfg + NP2CFG.cpu_feature_ecx));
            st32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex_ecx, 1 << 6 & ld32(np2cfg + NP2CFG.cpu_feature_ex_ecx));
            st32(Ia32.i386cpuid + I386CPUID.cpu_eflags_mask, 1 << 18 & ld32(np2cfg + NP2CFG.cpu_eflags_mask));
            st32(Ia32.i386cpuid + I386CPUID.cpu_brandid, ld32(np2cfg + NP2CFG.cpu_brandid));
        }
        Libc.strcpy(Ia32.i386cpuid + I386CPUID.cpu_brandstring, np2cfg + NP2CFG.cpu_brandstring);
        // BrandID自動設定（過去バージョンとの互換維持用）
        if (ld32(Ia32.i386cpuid + I386CPUID.cpu_brandid) == 0xffffffff) {
            if (Libc.strncmp(Ia32.i386cpuid + I386CPUID.cpu_brandstring, s_8, 27) == 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0x2);
            } else if (Libc.strncmp(Ia32.i386cpuid + I386CPUID.cpu_brandstring, s_9, 27) == 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0x16);
            } else if (Libc.strncmp(Ia32.i386cpuid + I386CPUID.cpu_brandstring, s_10, 27) == 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0x9);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0);
            }
        }
        // mov cs,xx許可フラグ
        st8(Ia32.i386cpuid + I386CPUID.allow_movCS, ldu8(np2cfg + NP2CFG.allowMOVCS));
        // FPU種類を設定 使えないなら別のタイプへ変更する
        st8(Ia32.i386cpuid + I386CPUID.fpu_type, ldu8(np2cfg + NP2CFG.fpu_type));
        if (ldu8(Ia32.i386cpuid + I386CPUID.fpu_type) == Pccore_h.FPU_TYPE_DOSBOX2) {
            st8(Ia32.i386cpuid + I386CPUID.fpu_type, Pccore_h.FPU_TYPE_SOFTFLOAT);
        }
        Fpu.fpu_initialize(1);
        pccore_set(np2cfg);
        Bmsio.bmsio_set();
        Nevent.nevent_allreset();
        Interface.ia32reset();
        Ia32.ia32_setextsize(ldu16(pccore + PCCORE.extmem) << 20);
        epson = (ldu8(pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
        if (epson != 0 || ldu8(np2cfg + NP2CFG.useram_d) != 0) {
            // enable RAM (D0000-DFFFF)
            st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, 0xffff);
        }
        Font.font_setchargraph(epson);
        // HDDセット
        Diskdrv.diskdrv_hddbind();
        // SASI/IDEどっち？
        if (Sxsi.sxsi_issasi() != 0) {
            st8(pccore + PCCORE.hddif, ldu8(pccore + PCCORE.hddif) & ~Pccore_h.PCHDD_IDE);
            st8(pccore + PCCORE.hddif, ldu8(pccore + PCCORE.hddif) | Pccore_h.PCHDD_SASI);
        }
        if (Sxsi.sxsi_isscsi() != 0) {
            st8(pccore + PCCORE.hddif, ldu8(pccore + PCCORE.hddif) | Pccore_h.PCHDD_SCSI);
        }
        Sound.sound_changeclock();
        Beepc.beep_changeclock();
        Sound.sound_reset();
        Fdd_mtr.fddmtrsnd_bind();
        Wab_rly.wabrlysnd_bind();
        Fddfile.fddfile_reset2dmode();
        Bios18.bios0x18_16(0x20, 0xe1);
        Iocore.iocore_reset(np2cfg);
        // サウンドでpicを呼ぶので…
        Cbuscore.cbuscore_reset(np2cfg);
        Fmboard.fmboard_reset(np2cfg, ld32(pccore + PCCORE.sound));
        Cpumem.memm_arch(epson != 0 ? 1 : 0);
        Iocore.iocore_build();
        Iocore.iocore_bind();
        Cbuscore.cbuscore_bind();
        Fmboard.fmboard_bind();
        Fdd_mtr.fddmtr_initialize();
        Wab_rly.wabrly_initialize();
        Calendar.calendar_initialize();
        Vram.vram_initialize();
        Palettes.pal_change(1);
        Bios.bios_initialize();
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, 0xf0000);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, 0xf000);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, 0xfff0);
        Sysmng.sysmng_cpureset();
        Hostdrv.hostdrv_reset();
        Hostdrvnt.hostdrvNT_reset();
        Hostdrv9x.hostdrv9x_reset();
        Timing.timing_reset();
        Soundmng.soundmng_play();
        // エミュレーション速度セット
        if (Integer.compareUnsigned(ld32(np2cfg + NP2CFG.emuspeed), 1) < 0) {
            st32(np2cfg + NP2CFG.emuspeed, 1);
        }
        Timing.timing_setspeed(Integer.divideUnsigned(ld32(np2cfg + NP2CFG.emuspeed) * 128, 100));
        // マウスリセット
        // キーボードリセット
        Keystat.keystat_initialize();
    }

    public static void drawscreen() {
        int timing = 0;
        int grphfn = 0;
        int bit = 0;
        st8(Maketext.tramflag + TRAM_T.timing, ldu8(Maketext.tramflag + TRAM_T.timing) + 1 & 0xff);
        timing = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM + 1) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM + 1 + 1) << 8) >> 5 & 0x3e;
        if (timing == 0) {
            timing = 0x40;
        }
        if (ldu8(Maketext.tramflag + TRAM_T.timing) >= timing) {
            st8(Maketext.tramflag + TRAM_T.timing, 0);
            st8(Maketext.tramflag + TRAM_T.count, ldu8(Maketext.tramflag + TRAM_T.count) + 1 & 0xff);
            st8(Maketext.tramflag + TRAM_T.renewal, ldu8(Maketext.tramflag + TRAM_T.renewal) | (ldu8(Maketext.tramflag + TRAM_T.count) ^ 2) & 2);
            st8(Maketext.tramflag + TRAM_T.renewal, ldu8(Maketext.tramflag + TRAM_T.renewal) | 1);
        }
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_EXT) != 0) {
            Gdc.gdc_updateclock();
        }
        if (ldu8(pcstat + PCSTAT.drawframe) == 0) {
            return;
        }
        if ((ldu8(Wab.np2wab + NP2WAB.relay) & 0x3) != 0) {
            if (ld32(Wab.np2wabcfg + NP2WABCFG.multiwindow) == 0) {
                st8(pcstat + PCSTAT.screenupdate, Scrndraw.scrndraw_draw(ldu8(pcstat + PCSTAT.screenupdate) & 2));
                drawcount++;
                return;
            } else {
                st8(pcstat + PCSTAT.screenupdate, 1);
                drawcount++;
            }
        }
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_EXT) != 0 || (ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_EXT) != 0) {
            if (Dispsync.dispsync_renewalvertical() != 0) {
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            }
        }
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_EXT) != 0) {
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) & ~Gdc_h.GDCSCRN_EXT);
            Dispsync.dispsync_renewalhorizontal();
            st8(Maketext.tramflag + TRAM_T.renewal, ldu8(Maketext.tramflag + TRAM_T.renewal) | 1);
            if (Dispsync.dispsync_renewalmode() != 0) {
                st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 2);
            }
        }
        if (ldu8(Iocore.gdcs + _GDCS.palchange) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, 0);
            Palettes.pal_change(0);
            st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
        }
        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_EXT) != 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~Gdc_h.GDCSCRN_EXT);
            if ((ldu8(Iocore.gdc + _GDC.clock) & 0x80) != 0 && ldu8(Iocore.gdc + _GDC.clock) != 0x83 || ldu8(Iocore.gdc + _GDC.clock) == 0x03) {
                st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) ^ 0x80);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            }
        }
        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
            if ((ldu8(Iocore.gdc + _GDC.mode1) & 2) == 0) {
                grphfn = Makegrph.fp_makegrph;
                bit = Gdc_h.GDCSCRN_MAKE;
                if (ldu8(Iocore.gdcs + _GDCS.disp) != 0) {
                    bit = bit << 1 & 0xff;
                }
                if ((ld32(Iocore.gdc + _GDC.analog) & 2) != 0) {
                    grphfn = Makegrex.fp_makegrphex;
                    if ((ld32(Iocore.gdc + _GDC.analog) & 4) != 0) {
                        bit = Gdc_h.GDCSCRN_MAKE | Gdc_h.GDCSCRN_MAKE << 1;
                    }
                }
                if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & bit) != 0) {
                    Fn.V_II(grphfn).call(ldu8(Iocore.gdcs + _GDCS.disp), ldu8(Iocore.gdcs + _GDCS.grphdisp) & bit & Gdc_h.GDCSCRN_ALLDRAW2);
                    st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~bit);
                    st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
                }
            } else {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    if (ldu8(Iocore.gdcs + _GDCS.disp) == 0) {
                        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_MAKE) != 0 || (ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_MAKE) != 0) {
                            if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x4) == 0) {
                                Maketgrp.maketextgrph(0, ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW, ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ALLDRAW);
                            } else {
                                Maketgrp.maketextgrph40(0, ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW, ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ALLDRAW);
                            }
                            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~Gdc_h.GDCSCRN_MAKE);
                            st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
                        }
                    } else {
                        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_MAKE << 1) != 0 || (ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_MAKE) != 0) {
                            if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x4) == 0) {
                                Maketgrp.maketextgrph(1, ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW, ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ALLDRAW << 1);
                            } else {
                                Maketgrp.maketextgrph40(1, ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW, ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ALLDRAW << 1);
                            }
                            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~(Gdc_h.GDCSCRN_MAKE << 1));
                            st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
                        }
                    }
                } else {
                    // 白黒グラフィック
                    grphfn = Makegrph.fp_makegrph;
                    bit = Gdc_h.GDCSCRN_MAKE;
                    if (ldu8(Iocore.gdcs + _GDCS.disp) != 0) {
                        bit = bit << 1 & 0xff;
                    }
                    if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & bit) != 0) {
                        Fn.V_II(grphfn).call(ldu8(Iocore.gdcs + _GDCS.disp), ldu8(Iocore.gdcs + _GDCS.grphdisp) & bit & Gdc_h.GDCSCRN_ALLDRAW2);
                        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~bit);
                        st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
                    }
                }
            }
        }
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
            if (ldu8(Maketext.tramflag + TRAM_T.renewal) != 0) {
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Maketext.maketext_curblink());
            }
            if ((ldu8(Iocore.cgwindow + _CGWINDOW.writable) & 0x80) != 0 && ldu8(Maketext.tramflag + TRAM_T.gaiji) != 0) {
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW);
            }
            st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) & ~0x80);
            if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_MAKE) != 0) {
                if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x4) == 0) {
                    Maketext.maketext(ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW);
                } else {
                    Maketext.maketext40(ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ALLDRAW);
                }
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) & ~Gdc_h.GDCSCRN_MAKE);
                st8(pcstat + PCSTAT.screenupdate, ldu8(pcstat + PCSTAT.screenupdate) | 1);
            }
        }
        if (ldu8(pcstat + PCSTAT.screenupdate) != 0) {
            st8(pcstat + PCSTAT.screenupdate, Scrndraw.scrndraw_draw(ldu8(pcstat + PCSTAT.screenupdate) & 2));
            drawcount++;
        }
    }

    public static void screendisp(int item) {
        int pi = 0;
        Gdc.gdc_work(Gdc_h.GDCWORK_SLAVE);
        st8(Iocore.gdc + _GDC.vsync, 0);
        st8(pcstat + PCSTAT.screendispflag, 0);
        if (ldu8(np2cfg + NP2CFG.DISPSYNC) == 0) {
            drawscreen();
        }
        pi = Iocore.pic + _PIC.pi;
        if ((ldu8(pi + _PICITEM.irr) & Pic_h.PIC_CRTV) != 0) {
            st8(pi + _PICITEM.irr, ldu8(pi + _PICITEM.irr) & ~Pic_h.PIC_CRTV);
            st8(Iocore.gdc + _GDC.vsyncint, 1);
        }
    }

    public static void screenvsync(int item) {
        st32(Vram.vramop + _VRAMOP.tramwait, ldu8(np2cfg + NP2CFG.wait_ + 1));
        st32(Vram.vramop + _VRAMOP.vramwait, ldu8(np2cfg + NP2CFG.wait_ + 3));
        st32(Vram.vramop + _VRAMOP.grcgwait, ldu8(np2cfg + NP2CFG.wait_ + 5));
        Gdc.gdc_work(Gdc_h.GDCWORK_MASTER);
        st8(Iocore.gdc + _GDC.vsync, 0x20);
        if (ldu8(Iocore.gdc + _GDC.vsyncint) != 0) {
            st8(Iocore.gdc + _GDC.vsyncint, 0);
            Pic.pic_setirq(2);
        }
        Nevent.nevent_set(Nevent_h.NEVENT_FLAMES, ld32(Iocore.gdc + _GDC.vsyncclock), fp_screendisp, Nevent_h.NEVENT_RELATIVE);
        // drawscreenで pccore.vsyncclockが変更される可能性があります
        if (ldu8(np2cfg + NP2CFG.DISPSYNC) != 0) {
            drawscreen();
        }
    }

    public static void pccore_postevent(int event) {
        // yet!
    }

    public static void pccore_exec(int draw) {
        // ここでローカル変数を使うとsetjmp周りの最適化で破壊される可能性があるので注意
        // UINT32 lastclock;
        // UINT32 mflag = 0;
        st8(pcstat + PCSTAT.drawframe, draw);
        // keystat_sync();
        Soundmng.soundmng_sync();
        Mouseif.mouseif_sync();
        Palettes.pal_eventclear();
        // HAXMの場合、先に描画
        st8(Iocore.gdc + _GDC.vsync, 0);
        st8(pcstat + PCSTAT.screendispflag, 1);
        st32(Vram.vramop + _VRAMOP.tramwait, ldu8(np2cfg + NP2CFG.wait_));
        st32(Vram.vramop + _VRAMOP.vramwait, ldu8(np2cfg + NP2CFG.wait_ + 2));
        st32(Vram.vramop + _VRAMOP.grcgwait, ldu8(np2cfg + NP2CFG.wait_ + 4));
        Nevent.nevent_set(Nevent_h.NEVENT_FLAMES, ld32(Iocore.gdc + _GDC.dispclock), fp_screenvsync, Nevent_h.NEVENT_RELATIVE);
        // nevent_get1stevent();
        if (ldu8(np2cfg + NP2CFG.keyrepeat_enable) != 0) {
            Keystat.keyrepeat_proc();
        }
        while (ldu8(pcstat + PCSTAT.screendispflag) != 0) {
            st64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc, ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) + (Integer.divideUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) * ld32(pccore + PCCORE.maxmultiple), ld32(pccore + PCCORE.multiple)) & 0xffffffffL));
            pccore_exec_baseclk = Integer.divideUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) * ld32(pccore + PCCORE.maxmultiple), ld32(pccore + PCCORE.multiple));
            Pic.pic_irq();
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.resetreq) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.resetreq, 0);
                st32(Wab.np2wab + NP2WAB.relaystateint, st32(Wab.np2wab + NP2WAB.relaystateext, 0));
                Wab.np2wab_setRelayState(0);
                // XXX:
                st32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype, ld32(Cirrus_vga.np2clvga + NP2CLVGA.defgd54xxtype));
                // Auto Select用
                Cirrus_vga.pc98_cirrus_vga_initVRAMWindowAddr();
                Cirrus_vga.pc98_cirrus_vga_resetresolution();
                Ideio.ideio_basereset();
                // XXX: Win9xの再起動で必要
                Hostdrv.hostdrv_reset();
                // XXX: Win9xの再起動で必要
                Hostdrv9x.hostdrv9x_reset();
                Hostdrvnt.hostdrvNT_reset();
                // XXX: Win9xの再起動で必要
                Pcidev.pcidev_basereset();
                // XXX: Win9xの再起動で必要
                // マウスリセット
                Interface.ia32shut();
            }
            {
                if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
                    if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type) & 0x01) == 0) {
                        Interface.ia32();
                    } else {
                        Interface.ia32();
                    }
                }
            }
            st64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc, ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - (pccore_exec_baseclk & 0xffffffffL) + (Integer.divideUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) * ld32(pccore + PCCORE.maxmultiple), ld32(pccore + PCCORE.multiple)) & 0xffffffffL));
            Upd4990.upd4990_hrtimer_count();
            Nevent.nevent_progress();
        }
        Artic.artic_callback();
        Mpu98ii.mpu98ii_callback();
        Smpu98.smpu98_callback();
        Diskdrv.diskdrv_callback();
        Calendar.calendar_inc();
        S98.S98_sync();
        Sound.sound_sync();
        Fdc.fdc_intdelay();
        // FDC SEEK & RECALIBRATE, etc. np21w ver0.86 rev46
        if (ldu8(pcstat + PCSTAT.hardwarereset) != 0) {
            st8(pcstat + PCSTAT.hardwarereset, 1 == 0 ? 1 : 0);
            pccore_cfgupdate();
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_CDWAIT) != 0) {
                Nevent.nevent_forceexecute(Nevent_h.NEVENT_CDWAIT);
            }
            pccore_reset();
        }
    }

    public static int GetCpuTypeIndex() {
        L2: {
            L1: {
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & 0) != 0) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 3 && ld32(np2cfg + NP2CFG.cpu_model) == 0 && ld32(np2cfg + NP2CFG.cpu_stepping) == 8 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 1 << 18) {
                    return 1;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & 0) != 0) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 4 && ld32(np2cfg + NP2CFG.cpu_model) == 2 && ld32(np2cfg + NP2CFG.cpu_stepping) == 3 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 2;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & 1 << 0) != 1 << 0) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 4 && ld32(np2cfg + NP2CFG.cpu_model) == 1 && ld32(np2cfg + NP2CFG.cpu_stepping) == 3 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == 1 << 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 3;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 2 && ld32(np2cfg + NP2CFG.cpu_stepping) == 5 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 4;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 4 && ld32(np2cfg + NP2CFG.cpu_stepping) == 4 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 5;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 1 && ld32(np2cfg + NP2CFG.cpu_stepping) == 1 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 6;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 3 && ld32(np2cfg + NP2CFG.cpu_stepping) == 3 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 7;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 7 && ld32(np2cfg + NP2CFG.cpu_stepping) == 2 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 8;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 9 && ld32(np2cfg + NP2CFG.cpu_stepping) == 5 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 9;
                }
                if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26)) {
                    break L1;
                }
                if (ld32(np2cfg + NP2CFG.cpu_family) == 15 && ld32(np2cfg + NP2CFG.cpu_model) == 2 && ld32(np2cfg + NP2CFG.cpu_stepping) == 4 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 1 << 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 0 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                    return 10;
                }
            }
            if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23) || ((1 << 31 | 1 << 30) & 1 << 31) != 1 << 31) {
                break L2;
            }
            if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 8 && ld32(np2cfg + NP2CFG.cpu_stepping) == 12 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 1 << 31 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                return 15;
            }
            if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23) || ((1 << 31 | 1 << 30) & 1 << 31) != 1 << 31) {
                break L2;
            }
            if (ld32(np2cfg + NP2CFG.cpu_family) == 5 && ld32(np2cfg + NP2CFG.cpu_model) == 9 && ld32(np2cfg + NP2CFG.cpu_stepping) == 1 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == 1 << 31 && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                return 16;
            }
            if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23) || ((1 << 31 | 1 << 30) & (1 << 31 | 1 << 30)) != (1 << 31 | 1 << 30)) {
                break L2;
            }
            if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 1 && ld32(np2cfg + NP2CFG.cpu_stepping) == 2 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == (1 << 31 | 1 << 30) && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                return 17;
            }
            if (((1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25)) != (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25) || ((1 << 31 | 1 << 30) & (1 << 31 | 1 << 30)) != (1 << 31 | 1 << 30)) {
                break L2;
            }
            if (ld32(np2cfg + NP2CFG.cpu_family) == 6 && ld32(np2cfg + NP2CFG.cpu_model) == 6 && ld32(np2cfg + NP2CFG.cpu_stepping) == 2 && (ld32(np2cfg + NP2CFG.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11)) == (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25) && (ld32(np2cfg + NP2CFG.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23)) == 0 && (ld32(np2cfg + NP2CFG.cpu_feature_ex) & (1 << 31 | 1 << 30)) == (1 << 31 | 1 << 30) && ld32(np2cfg + NP2CFG.cpu_eflags_mask) == 0) {
                return 18;
            }
        }
        if (ld32(np2cfg + NP2CFG.cpu_family) == 0 && ld32(np2cfg + NP2CFG.cpu_model) == 0 && ld32(np2cfg + NP2CFG.cpu_stepping) == 0 && ld32(np2cfg + NP2CFG.cpu_feature) == 0 && ld32(np2cfg + NP2CFG.cpu_feature_ex) == 0) {
            return 255;
        }
        return 0;
    }

    public static int SetCpuTypeIndex(int index) {
        switch (index) {
        case 1:
            st32(np2cfg + NP2CFG.cpu_family, 3);
            st32(np2cfg + NP2CFG.cpu_model, 0);
            st32(np2cfg + NP2CFG.cpu_stepping, 8);
            st32(np2cfg + NP2CFG.cpu_feature, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 1 << 18);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_1);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 2:
            st32(np2cfg + NP2CFG.cpu_family, 4);
            st32(np2cfg + NP2CFG.cpu_model, 2);
            st32(np2cfg + NP2CFG.cpu_stepping, 3);
            st32(np2cfg + NP2CFG.cpu_feature, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_2);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 3:
            st32(np2cfg + NP2CFG.cpu_family, 4);
            st32(np2cfg + NP2CFG.cpu_model, 1);
            st32(np2cfg + NP2CFG.cpu_stepping, 3);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_3);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 4:
            st32(np2cfg + NP2CFG.cpu_family, 5);
            st32(np2cfg + NP2CFG.cpu_model, 2);
            st32(np2cfg + NP2CFG.cpu_stepping, 5);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_4);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 5:
            st32(np2cfg + NP2CFG.cpu_family, 5);
            st32(np2cfg + NP2CFG.cpu_model, 4);
            st32(np2cfg + NP2CFG.cpu_stepping, 4);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_5);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 6:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 1);
            st32(np2cfg + NP2CFG.cpu_stepping, 1);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_6);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 7:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 3);
            st32(np2cfg + NP2CFG.cpu_stepping, 3);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_7);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 8:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 7);
            st32(np2cfg + NP2CFG.cpu_stepping, 2);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_8);
            st32(np2cfg + NP2CFG.cpu_brandid, 0x2);
            break;
        case 9:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 9);
            st32(np2cfg + NP2CFG.cpu_stepping, 5);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_9);
            st32(np2cfg + NP2CFG.cpu_brandid, 0x16);
            break;
        case 10:
            st32(np2cfg + NP2CFG.cpu_family, 15);
            st32(np2cfg + NP2CFG.cpu_model, 2);
            st32(np2cfg + NP2CFG.cpu_stepping, 4);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25 | 1 << 26);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 1 << 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_10);
            st32(np2cfg + NP2CFG.cpu_brandid, 0x9);
            break;
        case 15:
            st32(np2cfg + NP2CFG.cpu_family, 5);
            st32(np2cfg + NP2CFG.cpu_model, 8);
            st32(np2cfg + NP2CFG.cpu_stepping, 12);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 1 << 31);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_15);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 16:
            st32(np2cfg + NP2CFG.cpu_family, 5);
            st32(np2cfg + NP2CFG.cpu_model, 9);
            st32(np2cfg + NP2CFG.cpu_stepping, 1);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 23);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 1 << 31);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_16);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 17:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 1);
            st32(np2cfg + NP2CFG.cpu_stepping, 2);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 1 << 31 | 1 << 30);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_17);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 18:
            st32(np2cfg + NP2CFG.cpu_family, 6);
            st32(np2cfg + NP2CFG.cpu_model, 6);
            st32(np2cfg + NP2CFG.cpu_stepping, 2);
            st32(np2cfg + NP2CFG.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 1 << 31 | 1 << 30);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_14);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_18);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        case 255:
            st32(np2cfg + NP2CFG.cpu_family, 0);
            st32(np2cfg + NP2CFG.cpu_model, 0);
            st32(np2cfg + NP2CFG.cpu_stepping, 0);
            st32(np2cfg + NP2CFG.cpu_feature, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ecx, 0);
            st32(np2cfg + NP2CFG.cpu_feature_ex, 0);
            st32(np2cfg + NP2CFG.cpu_eflags_mask, 0);
            Libc.strcpy(np2cfg + NP2CFG.cpu_vendor, s_21);
            Libc.strcpy(np2cfg + NP2CFG.cpu_brandstring, s_23);
            st32(np2cfg + NP2CFG.cpu_brandid, 0);
            break;
        default:
            return 0;
        }
        return 0;
    }
}
