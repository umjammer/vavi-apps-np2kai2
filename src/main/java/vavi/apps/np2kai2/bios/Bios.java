// ported from np2kai: bios/bios.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.Calendar;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Cbuspnp;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Crtc;
import vavi.apps.np2kai2.io.Gdc;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pcidev;
import vavi.apps.np2kai2.lio.Lio;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.BIOSIOEMU;
import vavi.apps.np2kai2.struct.BIOSIOEMU_IODATA;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.IODATA;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._SYSTIME;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios.c
 */
@SuppressWarnings("unused")
public final class Bios {

    private Bios() {}

    public static final int neccheck = alloc(38, 4);
    public static final int iodata = alloc(27 * IODATA.SIZEOF, 4);
    public static final int msw_default = alloc(8, 4);
    public static final int biosioemu = alloc(BIOSIOEMU.SIZEOF, 4);
    /**
     * DA/UA = 80h,00h 81h,01h 82h,01h 83h,01h
     */
    public static final int sxsi_unittbl = alloc(16, 4);
    public static int sxsi_workaround_bootwait = 0;
    public static int biosioemu_active = 0;

    /** initial values of the static data */
    public static void init_() {
        stz(neccheck, "Copyright (C) 1983 by NEC Corporation");
        st8(iodata + IODATA.port, 0x29);
        st8(iodata + IODATA.data, 0x00);
        st8(iodata + 1 * IODATA.SIZEOF + IODATA.port, 0x29);
        st8(iodata + 1 * IODATA.SIZEOF + IODATA.data, 0x01);
        st8(iodata + 2 * IODATA.SIZEOF + IODATA.port, 0x29);
        st8(iodata + 2 * IODATA.SIZEOF + IODATA.data, 0x02);
        st8(iodata + 3 * IODATA.SIZEOF + IODATA.port, 0x29);
        st8(iodata + 3 * IODATA.SIZEOF + IODATA.data, 0x03);
        st8(iodata + 4 * IODATA.SIZEOF + IODATA.port, 0x27);
        st8(iodata + 4 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 5 * IODATA.SIZEOF + IODATA.port, 0x21);
        st8(iodata + 5 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 6 * IODATA.SIZEOF + IODATA.port, 0x23);
        st8(iodata + 6 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 7 * IODATA.SIZEOF + IODATA.port, 0x25);
        st8(iodata + 7 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 8 * IODATA.SIZEOF + IODATA.port, 0x1b);
        st8(iodata + 8 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 9 * IODATA.SIZEOF + IODATA.port, 0x11);
        st8(iodata + 9 * IODATA.SIZEOF + IODATA.data, 0x40);
        st8(iodata + 10 * IODATA.SIZEOF + IODATA.port, 0x77);
        st8(iodata + 10 * IODATA.SIZEOF + IODATA.data, 0x30);
        st8(iodata + 11 * IODATA.SIZEOF + IODATA.port, 0x71);
        st8(iodata + 11 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 12 * IODATA.SIZEOF + IODATA.port, 0x71);
        st8(iodata + 12 * IODATA.SIZEOF + IODATA.data, 0x00);
        st8(iodata + 13 * IODATA.SIZEOF + IODATA.port, 0x77);
        st8(iodata + 13 * IODATA.SIZEOF + IODATA.data, 0x76);
        st8(iodata + 14 * IODATA.SIZEOF + IODATA.port, 0x73);
        st8(iodata + 14 * IODATA.SIZEOF + IODATA.data, 0xcd);
        st8(iodata + 15 * IODATA.SIZEOF + IODATA.port, 0x73);
        st8(iodata + 15 * IODATA.SIZEOF + IODATA.data, 0x04);
        st8(iodata + 16 * IODATA.SIZEOF + IODATA.port, 0x77);
        st8(iodata + 16 * IODATA.SIZEOF + IODATA.data, 0xb6);
        st8(iodata + 17 * IODATA.SIZEOF + IODATA.port, 0x00);
        st8(iodata + 17 * IODATA.SIZEOF + IODATA.data, 0x11);
        st8(iodata + 18 * IODATA.SIZEOF + IODATA.port, 0x02);
        st8(iodata + 18 * IODATA.SIZEOF + IODATA.data, 0x08);
        st8(iodata + 19 * IODATA.SIZEOF + IODATA.port, 0x02);
        st8(iodata + 19 * IODATA.SIZEOF + IODATA.data, 0x80);
        st8(iodata + 20 * IODATA.SIZEOF + IODATA.port, 0x02);
        st8(iodata + 20 * IODATA.SIZEOF + IODATA.data, 0x1d);
        st8(iodata + 21 * IODATA.SIZEOF + IODATA.port, 0x08);
        st8(iodata + 21 * IODATA.SIZEOF + IODATA.data, 0x11);
        st8(iodata + 22 * IODATA.SIZEOF + IODATA.port, 0x0a);
        st8(iodata + 22 * IODATA.SIZEOF + IODATA.data, 0x10);
        st8(iodata + 23 * IODATA.SIZEOF + IODATA.port, 0x0a);
        st8(iodata + 23 * IODATA.SIZEOF + IODATA.data, 0x07);
        st8(iodata + 24 * IODATA.SIZEOF + IODATA.port, 0x0a);
        st8(iodata + 24 * IODATA.SIZEOF + IODATA.data, 0x09);
        st8(iodata + 25 * IODATA.SIZEOF + IODATA.port, 0x02);
        st8(iodata + 25 * IODATA.SIZEOF + IODATA.data, 0x7d);
        st8(iodata + 26 * IODATA.SIZEOF + IODATA.port, 0x0a);
        st8(iodata + 26 * IODATA.SIZEOF + IODATA.data, 0x71);
        init8(msw_default, 0x48, 0x05, 0x04, 0x00, 0x01, 0x00, 0x00, 0x6e);
        init32(sxsi_unittbl, 0, 1, 2, 3);
    }

    public static void bios_itfprepare() {
        int p = 0;
        int pterm = 0;
        Crtc.crtc_biosreset();
        Gdc.gdc_biosreset();
        p = iodata;
        pterm = iodata + 27 * IODATA.SIZEOF;
        while (p < pterm) {
            Iocore.iocore_out8(ldu8(p + IODATA.port), ldu8(p + IODATA.data));
            p += IODATA.SIZEOF;
        }
    }

    public static void bios_memclear() {
        Libc.memset(Cpumem.mem, 0, 0xa0000);
        Libc.memset(Cpumem.mem + 0x100000, 0, 0x10000);
        if (ld32(Ia32.i386core + I386CORE.e + I386EXT.ext) != 0) {
            Libc.memset(ld32(Ia32.i386core + I386CORE.e + I386EXT.ext), 0, ld32(Ia32.i386core + I386CORE.e + I386EXT.extsize));
        }
        Bios18.bios0x18_16(0x20, 0xe1);
        Libc.memset(Cpumem.mem + 0x0a8000, 0, 0x18000);
        Libc.memset(Cpumem.mem + 0x0e0000, 0, 0x08000);
        Libc.memset(Cpumem.mem + 1736704, 0, 0x18000);
        Libc.memset(Cpumem.mem + 1966080, 0, 0x08000);
        Libc.memset(Vram.vramex, 0, 524288);
    }

    public static void bios_reinitbyswitch() {
        final int fp = enter(16);
        int prxcrt = 0;
        int prxdupd = 0;
        int biosflag = 0;
        int extmem = 0;
        // LARGE_MEM //UINT16	extmem;
        int boot = 0;
        int i = 0;
        int idx = 0;
        int ncidx = 0;
        // FILEH	fh;
        // OEMCHAR	path[MAX_PATH];
        if ((ldu8(Pccore.pccore + PCCORE.dipsw + 2) & 0x80) == 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_SYS_TYPE, 0x03);
        } else {
            st8(Cpumem.mem + Biosmem_h.MEMB_SYS_TYPE, 0x00);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG0, 0x01);
        prxcrt = 0x08;
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x01) == 0) {
            // dipsw1-1 on
            prxcrt = prxcrt | 0x40;
        }
        if ((ldu8(Iocore.gdc + _GDC.display) & 1 << Gdc_h.GDCDISP_ANALOG) != 0) {
            prxcrt = prxcrt | 0x04;
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x80) == 0) {
            // dipsw1-8 on
            prxcrt = prxcrt | 0x01;
        }
        if (ldu8(Iocore.grcg + _GRCG.chip) != 0) {
            prxcrt = prxcrt | 0x02;
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT, prxcrt);
        prxdupd = 0x18;
        if (ldu8(Iocore.grcg + _GRCG.chip) >= 3) {
            prxdupd = prxdupd | 0x40;
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw + 1) & 0x80) == 0) {
            // dipsw2-8 on
            prxdupd = prxdupd | 0x20;
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, prxdupd);
        biosflag = 0x20;
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            biosflag = biosflag | 0x80;
        }
        biosflag = biosflag | ldu8(Cpumem.mem + 0xa3fea) & 7;
        if ((ldu8(Pccore.pccore + PCCORE.dipsw + 2) & 0x80) != 0) {
            biosflag = biosflag | 0x40;
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG1, biosflag);
        extmem = ldu16(Pccore.pccore + PCCORE.extmem);
        extmem = extmem < 14 ? extmem : 14;
        st8(Cpumem.mem + Biosmem_h.MEMB_EXPMMSZ, extmem << 3 & 0xff);
        if (ldu16(Pccore.pccore + PCCORE.extmem) >= 15) {
            // mem[0x0594] = pccore.extmem - 15;
            st8(Cpumem.mem + 0x0594, ldu16(Pccore.pccore + PCCORE.extmem) - 15 & 0xff);
            st8(Cpumem.mem + 0x0594 + 1, ldu16(Pccore.pccore + PCCORE.extmem) - 15 >> 8 & 0xff);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER, 0x0f);
        // FDD initialize
        st32(Cpumem.mem + Biosmem_h.MEMD_F2DD_POINTER, 0xfd801ad7);
        st32(Cpumem.mem + Biosmem_h.MEMD_F2HD_POINTER, 0xfd801aaf);
        boot = ldu8(Cpumem.mem + Biosmem_h.MEMB_MSW5) & 0xf0;
        if (boot != 0x20) {
            // 1MB
            Bios1b.fddbios_equip(3, 1 == 1 ? 1 : 0);
            st8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG0, ldu8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG0) | 0x02);
        } else {
            // 640KB
            Bios1b.fddbios_equip(0, 1 == 1 ? 1 : 0);
            st8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG0, ldu8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG0) & ~0x02);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_F2HD_MODE, 0xff);
        st8(Cpumem.mem + Biosmem_h.MEMB_F2DD_MODE, 0xff);
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) | 0x80);
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) | 0x04);
        // 05/02/03
        st8(Cpumem.mem + 0x45c, 0x40);
        // DA/UAと要素番号の対応関係を初期化
        for (i = 0; i < 4; i++) {
            st32(sxsi_unittbl + i * 4, i);
        }
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            int compmode = Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_CDROM ? 1 : 0;
            // 旧機種互換モード？
            // 未接続のものを無視して接続順にDA/UAを割り当てる
            ncidx = idx = 0;
            for (i = 0; i < 4; i++) {
                if (Sxsi.sxsi_getdevtype(i & 0xff) == Sxsi_h.SXSIDEV_HDD) {
                    st32(sxsi_unittbl + idx * 4, i);
                    idx++;
                } else if (Sxsi.sxsi_getdevtype(i & 0xff) == Sxsi_h.SXSIDEV_CDROM) {
                } else {
                    ncidx = i;
                }
            }
            // CD-ROMはHDDの後ろに追加
            for (i = 0; i < 4; i++) {
                if (Sxsi.sxsi_getdevtype(i & 0xff) == Sxsi_h.SXSIDEV_CDROM) {
                    st32(sxsi_unittbl + idx * 4, i);
                    idx++;
                }
            }
            for (; idx < 4; idx++) {
                st32(sxsi_unittbl + idx * 4, ncidx);
            }
            st8(Cpumem.mem + 1019536, (Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_NC ? 0x8 : 0x0) | (Sxsi.sxsi_getdevtype(2) != Sxsi_h.SXSIDEV_NC ? 0x4 : 0x0) | (Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_NC ? 0x2 : 0x0) | (Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_NC ? 0x1 : 0x0));
            // WORKAROUND for WinNT4.0　ideio.cのideio_basereset()も参照のこと
            st8(Cpumem.mem + 0x05bb, (Sxsi.sxsi_getdevtype(3) == Sxsi_h.SXSIDEV_HDD ? 0x8 : 0x0) | (Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_HDD ? 0x4 : 0x0) | (Sxsi.sxsi_getdevtype(1) == Sxsi_h.SXSIDEV_HDD ? 0x2 : 0x0) | (Sxsi.sxsi_getdevtype(0) == Sxsi_h.SXSIDEV_HDD ? 0x1 : 0x0));
            // XXX: 未使用って書いてあったので勝手に借りる
            if (compmode != 0) {
                st8(Cpumem.mem + 0x05ba, ldu8(Cpumem.mem + 0x05bb));
            } else {
                st8(Cpumem.mem + 0x05ba, (Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_NC ? 0x8 : 0x0) | (Sxsi.sxsi_getdevtype(2) != Sxsi_h.SXSIDEV_NC ? 0x4 : 0x0) | (Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_NC ? 0x2 : 0x0) | (Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_NC ? 0x1 : 0x0));
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.winntfix) != 0) {
                // WinNT3.50で必要
                if (Sxsi.sxsi_getdevtype(1) == Sxsi_h.SXSIDEV_NC && Sxsi.sxsi_getdevtype(3) == Sxsi_h.SXSIDEV_NC) {
                    st8(Cpumem.mem + 0x0457, (Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_HDD ? 0x42 : 0x07) | (Sxsi.sxsi_getdevtype(0) == Sxsi_h.SXSIDEV_HDD ? 0x90 : 0x38));
                    // 0xd2; // 接続なしは111でないと駄目
                    st8(Cpumem.mem + 0x05b0, 0xff);
                }
            }
        } else {
            st8(Cpumem.mem + 1019536, ldu8(Cpumem.mem + 1019536) & ~0x0f);
            st8(Cpumem.mem + 0x05ba, ldu8(Cpumem.mem + 0x05ba) & ~0x0f);
        }
        st8(Cpumem.mem + 1019537, ldu8(Cpumem.mem + 1019537) & ~0x20);
        // 0x20のビットがONだとWin2000でマウスがカクカクする？
        if (ldu8(Pccore.np2cfg + NP2CFG.modelnum) != 0) {
            st8(Cpumem.mem + 1019583, ldu8(Pccore.np2cfg + NP2CFG.modelnum));
        }
        // PC-9821 Model Number
        st8(Cpumem.mem + 0x45B, ldu8(Cpumem.mem + 0x45B) | 0x80);
        // XXX: TEST OUT 5Fh,AL wait
        st8(Cpumem.mem + 1019537, ldu8(Cpumem.mem + 1019537) & ~0x80);
        // for 17KB version NECCDD.SYS
        st8(Cpumem.mem + 1019524, ldu8(Cpumem.mem + 1019524) | 0x2c);
        // Reflect all registered C-Bus PnP boards in the BIOS work area.
        Cbuspnp.cbuspnp_bios_update();
        st8(Cpumem.mem + 1019522, ldu8(Cpumem.mem + 1019522) | 0x04);
        // set 19200bps support flag
        st8(Cpumem.mem + 1019537, ldu8(Cpumem.mem + 1019537) | 0x10);
        // set 115200bps support flag
        // clear 115200bps support flag
        if (ldu8(Pccore.np2cfg + NP2CFG.usepegcplane) != 0) {
            st8(Cpumem.mem + 1019525, ldu8(Cpumem.mem + 1019525) & ~0x80);
        }
        {
            final int hrtimertime = fp + 0;
            int hrtimertimeuint = 0;
            Calendar.calendar_getdt(hrtimertime);
            hrtimertimeuint = ((ldu16(hrtimertime + _SYSTIME.hour) * 60 + ldu16(hrtimertime + _SYSTIME.minute)) * 60 + ldu16(hrtimertime + _SYSTIME.second)) * 32 + ldu16(hrtimertime + _SYSTIME.milli) * 32 / 1000;
            hrtimertimeuint |= 0x400000;
            // こうしないとWin98の時計が1日ずれる?
            st8(Cpumem.mem + 0x04F1, hrtimertimeuint & 0xff);
            st8(Cpumem.mem + 0x04F1 + 1, hrtimertimeuint >>> 8 & 0xff);
            st8(Cpumem.mem + 0x04F1 + 2, hrtimertimeuint >>> 16 & 0xff);
            st8(Cpumem.mem + 0x04F1 + 3, hrtimertimeuint >>> 24);
        }
        // defined(SUPPORT_HRTIMER)
        st8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG3, ldu8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG3) | 0x40);
        // defined(SUPPORT_PC9801_119)
        // FDC
        if (ldu8(Iocore.fdc + _FDC.support144) != 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_F144_SUP, ldu8(Cpumem.mem + Biosmem_h.MEMB_F144_SUP) | ldu8(Iocore.fdc + _FDC.equip));
        }
        // IDE initialize
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_SYS_TYPE, ldu8(Cpumem.mem + Biosmem_h.MEMB_SYS_TYPE) | 0x80);
            // IDE
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, 0x8300);
            Sxsibios.sasibios_operate();
        }
        leave(fp + 16);
    }

    public static void bios_vectorset() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 0x20) < 0; i++) {
            st16(Cpumem.mem + i * 4, ldu16(Cpumem.mem + Bios_h.BIOS_BASE + Bios_h.BIOS_TABLE + i * 2));
            st16(Cpumem.mem + (i * 4 + 2), Bios_h.BIOS_SEG);
        }
        st32(Cpumem.mem + 120, 0xe8000000);
    }

    public static void bios_screeninit() {
        int al = 0;
        al = 4;
        al = al + ((ldu8(Pccore.pccore + PCCORE.dipsw + 1) & 0x04) >> 1) & 0xff;
        al = al + ((ldu8(Pccore.pccore + PCCORE.dipsw + 1) & 0x08) >> 3) & 0xff;
        Bios18.bios0x18_0a(al);
    }

    public static void setbiosseed(int ptr, int size, int seedpos) {
        int x = 0;
        int y = 0;
        int i = 0;
        x = 0;
        y = 0;
        for (i = 0; Integer.compareUnsigned(i, size) < 0; i += 2) {
            x = x + ldu8(ptr + (i + 0)) & 0xff;
            y = y + ldu8(ptr + (i + 1)) & 0xff;
        }
        st8(ptr + (seedpos + 0), ldu8(ptr + (seedpos + 0)) - x & 0xff);
        st8(ptr + (seedpos + 1), ldu8(ptr + (seedpos + 1)) - y & 0xff);
    }

    public static void bios_initialize() {
        final int fp = enter(4096);
        int biosrom = 0;
        final int path = fp + 0;
        int fh = 0;
        int i = 0;
        int j = 0;
        int tmp = 0;
        int pos = 0;
        // ;0xCC;//HOOKINST_DEFAULT; // BIOSフックに使う命令（デフォルトはNOP命令をフック）
        // BIOSフックに使う命令（デフォルトはNOP命令をフック）
        // np21w ver0.86 rev46 BIOS I/O emulation
        Libc.memset(biosioemu, 0, BIOSIOEMU.SIZEOF);
        setbits8(biosioemu + BIOSIOEMU.enable, 0, 4, ldu8(Pccore.np2cfg + NP2CFG.biosioemu));
        biosrom = 1 == 0 ? 1 : 0;
        Pccore.getbiospath(path, Strres.str_biosrom, 4096 / 1);
        if (ldu8(Pccore.np2cfg + NP2CFG.usebios) != 0) {
            fh = Dosio.file_open_rb(path);
            if (fh != 0) {
                biosrom = Dosio.file_read(fh, Cpumem.mem + 0x0e8000, 0x18000) == 0x18000 ? 1 : 0;
                Dosio.file_close(fh);
            }
        }
        if (biosrom != 0) {
            st8(Pccore.pccore + PCCORE.rom, ldu8(Pccore.pccore + PCCORE.rom) | Pccore_h.PCROM_BIOS);
            // PnP BIOSを潰す
            for (i = 0; Integer.compareUnsigned(i, 0x10000) < 0; i += 0x10) {
                tmp = ldu8(Cpumem.mem + 0xf0000 + i) | ldu8(Cpumem.mem + 0xf0000 + i + 1) << 8 | ldu8(Cpumem.mem + 0xf0000 + i + 2) << 16 | ldu8(Cpumem.mem + 0xf0000 + i + 3) << 24;
                if (tmp == 0x506e5024) {
                    st8(Cpumem.mem + (0xf0000 + i), 0x6e);
                    st8(Cpumem.mem + (0xf0002 + i), 0x24);
                    break;
                }
            }
        } else {
            Libc.memcpy(Cpumem.mem + 0x0e8000, Startup_res.nosyscode, 147);
            if (biosrom == 0 && (ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) == 0) {
                Libc.memcpy(Cpumem.mem + 0xe8dd8, neccheck, 0x25);
                pos = ldu8(Itfrom_res.itfrom + 2) | ldu8(Itfrom_res.itfrom + 2 + 1) << 8;
                Libc.memcpy(Cpumem.mem + 0xf538e, Itfrom_res.itfrom + pos, 0x27);
            }
            setbiosseed(Cpumem.mem + 0x0e8000, 0x10000, 0xb1f0);
        }
        // ideio.cへ移動
        // getbiospath(path, OEMTEXT("bios9821.rom"), NELEMENTS(path));
        // fh = file_open_rb(path);
        // if (fh != FILEH_INVALID) {
        // if (file_read(fh, mem + 0x0d8000, 0x2000) == 0x2000) {
        //  IDE BIOSを潰す
        // TRACEOUT(("load bios9821.rom"));
        // STOREINTELWORD(mem + 0x0d8009, 0);
        // }
        // file_close(fh);
        // }
        // PC-9821用 機能フラグ F8E8:0000〜003F
        st8(Cpumem.mem + 0xf8e80, 0x98);
        st8(Cpumem.mem + 0xf8e81, 0x21);
        st8(Cpumem.mem + 0xf8e82, 0x1f);
        st8(Cpumem.mem + 0xf8e83, 0x20);
        st8(Cpumem.mem + 0xf8e84, 0x2c);
        st8(Cpumem.mem + 0xf8e85, 0xb0);
        st8(Cpumem.mem + 1019537, 0);
        // mem[0xF8E80+0x003f] = 0x21; // 機種ID PC-9821 Xa7,9,10,12/C
        // mem[0xf8eaf] = 0x21;		// <- これって何だっけ？ 0xf8ebfの間違い？
        Libc.memcpy(Cpumem.mem + Bios_h.BIOS_BASE, Biosfd80_res.biosfd80, 948);
        if (biosrom == 0) {
            Lio.lio_initialize();
        }
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i += 2) {
            st8(Cpumem.mem + 0xfd800 + 0x1aaf + i, 183);
            st8(Cpumem.mem + 0xfd800 + 0x1aaf + i + 1, 0x1ab7 >> 8);
            st8(Cpumem.mem + 0xfd800 + 0x1ad7 + i, 223);
            st8(Cpumem.mem + 0xfd800 + 0x1ad7 + i + 1, 0x1adf >> 8);
            st8(Cpumem.mem + 0xfd800 + 0x2361 + i, 128);
            st8(Cpumem.mem + 0xfd800 + 0x2361 + i + 1, 0x1980 >> 8);
        }
        Libc.memcpy(Cpumem.mem + 0xfd800 + 0x1ab7, Fdfmt_h.fdfmt2hd, 32);
        Libc.memcpy(Cpumem.mem + 0xfd800 + 0x1adf, Fdfmt_h.fdfmt2dd, 32);
        Libc.memcpy(Cpumem.mem + 0xfd800 + 0x1980, Fdfmt_h.fdfmt144, 32);
        st16(Cpumem.mem + 0xfffe8, 0xcb90);
        st16(Cpumem.mem + 0xfffec, 0xcb90);
        st8(Cpumem.mem + 0xffff0, 0xea);
        st8(Cpumem.mem + 0xffff1, 0);
        st8(Cpumem.mem + 0xffff1 + 1, 0xfd800000 >>> 8 & 0xff);
        st8(Cpumem.mem + 0xffff1 + 2, 0xfd800000 >>> 16 & 0xff);
        st8(Cpumem.mem + 0xffff1 + 3, 0xfd800000 >>> 24);
        Libc.memcpy(Cpumem.mem + 0x0fd800 + 0x0e00, Keytable_res.keytable, 0x60 * 8);
        // fh = file_create_c(_T("emuitf.rom"));
        // if (fh != FILEH_INVALID) {
        // file_write(fh, itfrom, sizeof(itfrom));
        // file_close(fh);
        // TRACEOUT(("write emuitf.rom"));
        // }
        Libc.memset(Cpumem.mem + 0x1f8000, 0, 9264 + 1);
        Libc.memcpy(Cpumem.mem + 0x1f8000, Itfrom_res.itfrom, 9264);
        // 高速メモリチェック
        if (ldu8(Pccore.np2cfg + NP2CFG.memcheckspeed) > 1) {
            // 猫メモリチェックのDEC r/m16 を強制フック(実行時はアドレスが変わるので注意)
            st8(Cpumem.mem + 0x1f8000 + 5886, 128 * ldu8(Pccore.np2cfg + NP2CFG.memcheckspeed) & 0xff);
            st8(Cpumem.mem + 0x1f8000 + 5886 + 1, 128 * ldu8(Pccore.np2cfg + NP2CFG.memcheckspeed) >> 8);
            st8(Cpumem.mem + 2070308, 0x90);
        }
        st8(Pccore.np2cfg + NP2CFG.memchkmx, 0);
        // 無効化 (obsolete)
        if (ldu8(Pccore.np2cfg + NP2CFG.memchkmx) != 0) {
            // メモリカウント最大値変更
            st8(Cpumem.mem + 2070441, st8(Cpumem.mem + 2070445, (ldu8(Pccore.np2cfg + NP2CFG.memchkmx) - 14 > 1 ? ldu8(Pccore.np2cfg + NP2CFG.memchkmx) - 14 : 1) & 0xff));
        } else {
            if (ldu16(Pccore.np2cfg + NP2CFG.EXTMEM) >= 256) {
                // 大容量メモリカウント
                // XXX: 場所決め打ち注意
                for (i = 0x1f8000 + 6066; Integer.compareUnsigned(i, 0x1f8000 + 6058) >= 0; i--) {
                    st8(Cpumem.mem + i, ldu8(Cpumem.mem + (i - 1)));
                }
                st8(Cpumem.mem + 2070451, st8(Cpumem.mem + 2070452, 0x90));
                // call	WAITVSYNC を NOP化
                st8(Cpumem.mem + 2070439, 0x81);
                // CMP r/m16, imm8 を CMP r/m16, imm16 に変える
                st8(Cpumem.mem + 0x1f8000 + 6057, 4000 - 14 & 0xff);
                st8(Cpumem.mem + 0x1f8000 + 6057 + 1, 4000 - 14 >> 8);
                // cmp　bx, (EXTMEMORYMAX - 16)の部分をいじる
                st8(Cpumem.mem + 0x1f8000 + 6061 + 1, 4000 - 14 & 0xff);
                st8(Cpumem.mem + 0x1f8000 + 6061 + 1 + 1, 4000 - 14 >> 8);
            }
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.sbeeplen) != 0 || ldu8(Pccore.np2cfg + NP2CFG.sbeepadj) != 0) {
            // ピポ音長さ変更
            int beeplen = ldu8(Pccore.np2cfg + NP2CFG.sbeeplen) != 0 ? ldu8(Pccore.np2cfg + NP2CFG.sbeeplen) : ldu8(Cpumem.mem + 2069937);
            // XXX: 場所決め打ち
            if (ldu8(Pccore.np2cfg + NP2CFG.sbeepadj) != 0) {
                // 自動調節
                beeplen = Integer.divideUnsigned(beeplen * ld32(Pccore.np2cfg + NP2CFG.multiple), 10) & 0xffff;
                if (beeplen == 0) {
                    beeplen = 1;
                }
                if (beeplen > 255) {
                    beeplen = 255;
                }
            }
            st8(Cpumem.mem + 2069937, beeplen & 0xff);
        }
        st8(Cpumem.mem + 2097136, 0xea);
        st8(Cpumem.mem + 0x1f8000 + 0x7ff1, 0);
        st8(Cpumem.mem + 0x1f8000 + 0x7ff1 + 1, 0xf8000000 >>> 8 & 0xff);
        st8(Cpumem.mem + 0x1f8000 + 0x7ff1 + 2, 0xf8000000 >>> 16 & 0xff);
        st8(Cpumem.mem + 0x1f8000 + 0x7ff1 + 3, 0xf8000000 >>> 24);
        if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) != 0) {
            st8(Cpumem.mem + 2097137, 0x04);
        } else if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODELMASK) == Pccore_h.PCMODEL_VM) {
            st8(Cpumem.mem + 2097137, 0x08);
        }
        setbiosseed(Cpumem.mem + 0x0f8000, 0x08000, 0x7ffe);
        Libc.memcpy(Cpumem.mem + 0x1c0000, Cpumem.mem + 0x1f8000, 0x08000);
        Libc.memcpy(Cpumem.mem + 0x1e8000, Cpumem.mem + 0x0e8000, 0x10000);
        // PCI BIOS32 Service Directoryを探す
        for (i = 0; Integer.compareUnsigned(i, 0x10000) < 0; i += 0x4) {
            tmp = ldu8(Cpumem.mem + 0xf0000 + i) | ldu8(Cpumem.mem + 0xf0000 + i + 1) << 8 | ldu8(Cpumem.mem + 0xf0000 + i + 2) << 16 | ldu8(Cpumem.mem + 0xf0000 + i + 3) << 24;
            if (tmp == 0x5F32335F) {
                // "_32_"
                int checksum = 0;
                for (j = 0; Integer.compareUnsigned(j, 16) < 0; j++) {
                    checksum = checksum + ldu8(Cpumem.mem + (0xf0000 + i + j)) & 0xff;
                }
                if (checksum == 0) {
                    // 発見した場合はその位置を使う
                    st32(Iocore.pcidev + _PCIDEV.bios32svcdir, 0xf0000 + i);
                    Pcidev.pcidev_updateBIOS32data();
                    break;
                }
            }
        }
        if (i == 0x10000) {
            int emptyflag = 0;
            // PCI BIOS32 Service Directoryを割り当てる
            // XXX: 多分この辺なら空いてるだろーということで･･･
            st32(Iocore.pcidev + _PCIDEV.bios32svcdir, 0xffa00);
            for (i = 0; Integer.compareUnsigned(i, 0x400) < 0; i += 0x10) {
                emptyflag = 1;
                // 16byte分空いてるかチェック（0だからといって空いてるとは限らないけど･･･）
                for (j = 0; Integer.compareUnsigned(j, 16) < 0; j++) {
                    if (ldu8(Cpumem.mem + (ld32(Iocore.pcidev + _PCIDEV.bios32svcdir) + i + j)) != 0) {
                        emptyflag = 0;
                    }
                }
                if (emptyflag != 0) {
                    // BIOS32 Service Directoryを置く
                    st32(Iocore.pcidev + _PCIDEV.bios32svcdir, ld32(Iocore.pcidev + _PCIDEV.bios32svcdir) + i);
                    Pcidev.pcidev_updateBIOS32data();
                    break;
                }
            }
            if (i == 0x400) {
                // 空きがないのでBIOS32 Service Directoryを置けず･･･
                st32(Iocore.pcidev + _PCIDEV.bios32svcdir, 0);
            }
        }
        // np21w ver0.86 rev46-69 BIOS I/O emulation
        // エミュレーション用に書き換え。とりあえずINT 18HとINT 1BHとINT 1CHのみ対応
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) != 0) {
            st8(Cpumem.mem + 1038489, 0xee);
            // 0xcf(IRET) -> 0xee(OUT DX, AL)
            st8(Cpumem.mem + 1038490, 0x90);
            // 0x90(NOP) BIOS hook
            st8(Cpumem.mem + 1038491, 0xcf);
            // 0xcf(IRET)
            st8(Cpumem.mem + 1038505, 0xee);
            // 0xcf(IRET) -> 0xee(OUT DX, AL)
            st8(Cpumem.mem + 1038506, 0x90);
            // 0x90(NOP) BIOS hook
            st8(Cpumem.mem + 1038507, 0xcf);
            // 0xcf(IRET)
            st8(Cpumem.mem + 1038509, 0xee);
            // 0xcf(IRET) -> 0xee(OUT DX, AL)
            st8(Cpumem.mem + 1038510, 0x90);
            // 0x90(NOP) BIOS hook
            st8(Cpumem.mem + 1038511, 0xcf);
        }
        // np21w ver0.86 rev70 VGA BIOS for MODE X
        if (ldu8(Pccore.np2cfg + NP2CFG.usemodex) != 0) {
            st8(Cpumem.mem + 1038478, 0x90);
            // 0x90(NOP) BIOS hook
            st8(Cpumem.mem + 1038479, 0xcf);
            // 0xcf(IRET)
            st8(Cpumem.mem + 1038478, 0x90);
            // 0x90(NOP) BIOS hook
            st8(Cpumem.mem + 1038432, 0x8e);
            st8(Cpumem.mem + 1038433, 0x00);
        }
        // サウンドBIOSのフック命令書き換え
        Soundrom.soundrom_patchhookinst();
        leave(fp + 4096);
    }

    public static void bios_itfcall() {
        int i = 0;
        bios_itfprepare();
        bios_memclear();
        bios_vectorset();
        Bios09.bios0x09_init();
        bios_reinitbyswitch();
        Bios18.bios0x18_0c();
        if (ldu8(Pccore.np2cfg + NP2CFG.ITF_WORK) == 0) {
            for (i = 0; i < 8; i++) {
                st8(Cpumem.mem + (Biosmem_h.MEMX_MSW + i * 4), ldu8(msw_default + i));
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 0x43d);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, 0x10);
            st8(Cpumem.mem + 0x004f8, 0xee);
            // out	dx, al
            st8(Cpumem.mem + 0x004f9, 0xea);
            // call	far
            st16(Cpumem.mem + 0x004fa, 0x0000);
            st16(Cpumem.mem + 0x004fc, 0xffff);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
        }
    }

    /**
     * LIFO（若干高速だが逆順のため注意）
     */
    public static void biosioemu_push8(int port, int data) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            st8(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_NONE);
            st16(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, data);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_push16(int port, int data) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            st8(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_MB);
            st16(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, data);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_push8_read(int port) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            st8(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_READ);
            st16(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, 0);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_push16_read(int port) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            st8(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_READ | Bios_h.BIOSIOEMU_FLAG_MB);
            st16(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + ldu8(biosioemu + BIOSIOEMU.count) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, 0);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    /**
     * FIFO
     */
    public static void biosioemu_enq8(int port, int data) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            int i = 0;
            for (i = ldu8(biosioemu + BIOSIOEMU.count) - 1; i >= 0; i--) {
                st8(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, ldu8(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag));
                st16(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, ldu16(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                st32(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, ld32(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
            }
            st8(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_NONE);
            st16(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.data, data);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_enq16(int port, int data) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            int i = 0;
            for (i = ldu8(biosioemu + BIOSIOEMU.count) - 1; i >= 0; i--) {
                st8(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, ldu8(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag));
                st16(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, ldu16(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                st32(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, ld32(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
            }
            st8(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_MB);
            st16(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.data, data);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_enq8_read(int port) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            int i = 0;
            for (i = ldu8(biosioemu + BIOSIOEMU.count) - 1; i >= 0; i--) {
                st8(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, ldu8(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag));
                st16(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, ldu16(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                st32(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, ld32(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
            }
            st8(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_READ);
            st16(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.data, 0);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_enq16_read(int port) {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) < 20) {
            int i = 0;
            for (i = ldu8(biosioemu + BIOSIOEMU.count) - 1; i >= 0; i--) {
                st8(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag, ldu8(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag));
                st16(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port, ldu16(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                st32(biosioemu + BIOSIOEMU.data + (i + 1) * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data, ld32(biosioemu + BIOSIOEMU.data + i * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
            }
            st8(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.flag, Bios_h.BIOSIOEMU_FLAG_READ | Bios_h.BIOSIOEMU_FLAG_MB);
            st16(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.port, port);
            st32(biosioemu + BIOSIOEMU.data + BIOSIOEMU_IODATA.data, 0);
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) + 1 & 0xff);
        }
    }

    public static void biosioemu_begin() {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) == 0) {
            // データが無いのでI/Oポート出力をスキップ
            st32(biosioemu + BIOSIOEMU.oldEAX, 0);
            st32(biosioemu + BIOSIOEMU.oldEDX, 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2);
        } else {
            int idx = ldu8(biosioemu + BIOSIOEMU.count) - 1;
            // レジスタ退避
            st32(biosioemu + BIOSIOEMU.oldEAX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(biosioemu + BIOSIOEMU.oldEDX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
            // I/O設定
            if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_READ) != 0) {
                if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_MB) != 0) {
                    // I/Oポート設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    // CPU_EAX = biosioemu.data[idx].data;
                    // 入力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xed);
                } else {
                    // I/Oポート設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    // CPU_AL = biosioemu.data[idx].data & 0xff;
                    // 入力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xec);
                }
            } else {
                if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_MB) != 0) {
                    // I/O出力データ設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ld32(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
                    // 出力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xef);
                } else {
                    // I/O出力データ設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, ld32(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data) & 0xff);
                    // 出力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xee);
                }
            }
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) - 1 & 0xff);
        }
    }

    public static void biosioemu_proc() {
        if ((ldu8(biosioemu + BIOSIOEMU.enable) & 0xf) == 0) {
            return;
        }
        if (ldu8(biosioemu + BIOSIOEMU.count) == 0) {
            // レジスタ戻す
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ld32(biosioemu + BIOSIOEMU.oldEAX));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ld32(biosioemu + BIOSIOEMU.oldEDX));
            st32(biosioemu + BIOSIOEMU.oldEAX, 0);
            st32(biosioemu + BIOSIOEMU.oldEDX, 0);
        } else {
            int idx = ldu8(biosioemu + BIOSIOEMU.count) - 1;
            // 命令位置を戻す
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) - 2);
            // I/O設定
            if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_READ) != 0) {
                if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_MB) != 0) {
                    // I/Oポート設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    // CPU_EAX = biosioemu.data[idx].data;
                    // 入力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xed);
                } else {
                    // I/Oポート設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    // CPU_AL = biosioemu.data[idx].data & 0xff;
                    // 入力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xec);
                }
            } else {
                if ((ldu8(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.flag) & Bios_h.BIOSIOEMU_FLAG_MB) != 0) {
                    // I/O出力データ設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ld32(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data));
                    // 出力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xef);
                } else {
                    // I/O出力データ設定
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.port));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, ld32(biosioemu + BIOSIOEMU.data + idx * BIOSIOEMU_IODATA.SIZEOF + BIOSIOEMU_IODATA.data) & 0xff);
                    // 出力サイズ設定
                    st8(Cpumem.mem + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4)), 0xee);
                }
            }
            st8(biosioemu + BIOSIOEMU.count, ldu8(biosioemu + BIOSIOEMU.count) - 1 & 0xff);
        }
    }

    public static int biosfunc(int adrs) {
        int bootseg = 0;
        // np21w ver0.86 rev46 BIOS I/O emulation
        int oldEIP = 0;
        // 高速メモリチェック
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.itfbank) != 0 && adrs == 0xf9724) {
            int subvalue = (ldu8(Cpumem.mem + 0x1f8000 + 5886) | ldu8(Cpumem.mem + 0x1f8000 + 5886 + 1) << 8) / 128;
            int counter = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d) + 6);
            if (subvalue == 0) {
                subvalue = 1;
            }
            if (counter >= subvalue) {
                counter = counter - subvalue & 0xffff;
            } else {
                counter = 0;
            }
            if (counter == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            }
            Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d) + 6, counter);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.itfbank) != 0 && Integer.compareUnsigned(adrs, 0xf8000) >= 0 && Integer.compareUnsigned(adrs, 0x100000) < 0) {
            // for epson ITF
            return 0;
        }
        // TRACEOUT(("biosfunc(%x)", adrs));
        switch (adrs) {
        case 1038464:
            bios_itfcall();
            return 1;
        case 1038468:
            bios_memclear();
            bios_vectorset();
            Bios09.bios0x09_init();
            bios_reinitbyswitch();
            bios_vectorset();
            bios_screeninit();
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
            return 1;
        case 1038472:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
            Bios09.bios0x09();
            return 1;
        case 1038476:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
            Bios0c.bios0x0c();
            return 1;
            // np21w ver0.86 rev70 VGA BIOS for MODE X
        case 1038478:
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
                switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h)) {
                case 0x00:
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) == 0x13) {
                        // MODE X
                        st8(Cirrus_vga.np2clvga + NP2CLVGA.modex, 1);
                        st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xa0000);
                        st32(Wab.np2wab + NP2WAB.relaystateext, ld32(Wab.np2wab + NP2WAB.relaystateext) | 0x02);
                        Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
                    } else {
                        st8(Cirrus_vga.np2clvga + NP2CLVGA.modex, 0);
                        st32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
                        // np2wab.relaystateext &= ‾0x01;
                        Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
                    }
                    break;
                case 0x1a:
                    if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 || ld32(Wab.np2wab + NP2WAB.relaystateint) != 0 || ld32(Wab.np2wab + NP2WAB.relaystateext) != 0) {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) == 0x00) {
                            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0x00);
                            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l, 0x08);
                        }
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, 0x1a);
                    }
                    break;
                default:
                    break;
                }
                // XXX: WAB有効の時だけ返す
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 || ld32(Wab.np2wab + NP2WAB.relaystateint) != 0 || ld32(Wab.np2wab + NP2WAB.relaystateext) != 0) {
                    return 1;
                }
            }
            break;
        case 1038480:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
            Bios12.bios0x12();
            return 1;
        case 1038484:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
            Bios13.bios0x13();
            return 1;
        case 1038488:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            oldEIP = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
            st8(biosioemu + BIOSIOEMU.count, 0);
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 1);
            Bios18.bios0x18();
            // np21w ver0.86 rev46 BIOS I/O emulation
            if (oldEIP == ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) {
                biosioemu_begin();
            } else {
                st8(biosioemu + BIOSIOEMU.count, 0);
            }
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 0);
            return 1;
        case 1038490:
            biosioemu_proc();
            return 1;
        case 1038492:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            Bios19.bios0x19();
            return 1;
        case 1038496:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            Bios1a.bios0x1a_cmt();
            return 0;
            // return(1);
        case 1038500:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0xb1) {
                Bios1a.bios0x1a_pci();
            } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0xb4) {
                Bios1a.bios0x1a_pcipnp();
            } else {
                Bios1a.bios0x1a_prt();
            }
            return 1;
        case 1038504:
            {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 9);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 8) == 1 << 8 ? 1 : 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            oldEIP = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
            st8(biosioemu + BIOSIOEMU.count, 0);
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 1);
            Bios1b.bios0x1b();
            // np21w ver0.86 rev69 BIOS I/O emulation
            if (oldEIP == ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) {
                biosioemu_begin();
            } else {
                st8(biosioemu + BIOSIOEMU.count, 0);
            }
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 0);
            return 1;
        case 1038506:
            biosioemu_proc();
            return 1;
        case 1038508:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            oldEIP = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
            st8(biosioemu + BIOSIOEMU.count, 0);
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 1);
            Bios1c.bios0x1c();
            // np21w ver0.86 rev47 BIOS I/O emulation
            if (oldEIP == ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) {
                biosioemu_begin();
            } else {
                st8(biosioemu + BIOSIOEMU.count, 0);
            }
            setbits8(biosioemu + BIOSIOEMU.active, 4, 4, 0);
            return 1;
        case 1038510:
            biosioemu_proc();
            return 1;
        case 1038512:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            Bios1f.bios0x1f();
            return 1;
        case 1038516:
            {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 9);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 8) == 1 << 8 ? 1 : 0);
            }
            return Bios1b.bios0x1b_wait();
            // ver0.78
        case 0xfffe8:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2000);
            sxsi_workaround_bootwait = 150;
            bootseg = Bios1b.bootstrapload();
            if (bootseg != 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 9);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 8) == 1 << 8 ? 1 : 0);
                }
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, bootseg);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, 0x0000);
                return 1;
            }
            return 0;
        case 0xfffec:
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2000);
            Bios1b.bootstrapload();
            return 0;
        }
        if (Integer.compareUnsigned(adrs, 0xf9950) >= 0 && Integer.compareUnsigned(adrs, 0x0f9990) <= 0 && (adrs & 3) == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 500);
            Lio.bios_lio(adrs - 0xf9950 >>> 2 & 0xff);
        } else if (adrs == 0xf9994) {
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_GDCSLAVE) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, -1);
                return 1;
            }
        }
        return 0;
    }

    public static int bios32func(int adrs) {
        // アドレスがBIOS32 Entry Pointなら処理
        if (ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint) != 0 && adrs == ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint)) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            Bios1a.bios0x1a_pci_part(1);
        }
        return 0;
    }
}
