// ported from np2kai: bios/bios18.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Gdc;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Gdc_sub;
import vavi.apps.np2kai2.io.Gdc_sub_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.Anon_Bios18;
import vavi.apps.np2kai2.struct.BIOSIOEMU;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CRTDATA;
import vavi.apps.np2kai2.struct.CSRFORM;
import vavi.apps.np2kai2.struct.GDCVECT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.UCWTBL;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._CRTC;
import vavi.apps.np2kai2.struct._CRTC_anon;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._GDCS;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios18.c
 */
@SuppressWarnings("unused")
public final class Bios18 {

    private Bios18() {}

    public static final int modenum = alloc(4, 4);
    public static final int crtdata = alloc(7 * CRTDATA.SIZEOF, 4);
    public static final int gdcmastersync = alloc(48, 4);
    public static final int gdcslavesync = alloc(48, 4);
    public static final int csrform = alloc(4 * CSRFORM.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(modenum, 3, 1, 0, 2);
        st8(crtdata + CRTDATA.raster, 0x09);
        st8(crtdata + CRTDATA.pl, 0x1f);
        st8(crtdata + CRTDATA.bl, 0x08);
        st8(crtdata + CRTDATA.cl, 0x08);
        st8(crtdata + 1 * CRTDATA.SIZEOF + CRTDATA.raster, 0x07);
        st8(crtdata + 1 * CRTDATA.SIZEOF + CRTDATA.pl, 0x00);
        st8(crtdata + 1 * CRTDATA.SIZEOF + CRTDATA.bl, 0x07);
        st8(crtdata + 1 * CRTDATA.SIZEOF + CRTDATA.cl, 0x08);
        st8(crtdata + 2 * CRTDATA.SIZEOF + CRTDATA.raster, 0x13);
        st8(crtdata + 2 * CRTDATA.SIZEOF + CRTDATA.pl, 0x1e);
        st8(crtdata + 2 * CRTDATA.SIZEOF + CRTDATA.bl, 0x11);
        st8(crtdata + 2 * CRTDATA.SIZEOF + CRTDATA.cl, 0x10);
        st8(crtdata + 3 * CRTDATA.SIZEOF + CRTDATA.raster, 0x0f);
        st8(crtdata + 3 * CRTDATA.SIZEOF + CRTDATA.pl, 0x00);
        st8(crtdata + 3 * CRTDATA.SIZEOF + CRTDATA.bl, 0x0f);
        st8(crtdata + 3 * CRTDATA.SIZEOF + CRTDATA.cl, 0x10);
        st8(crtdata + 4 * CRTDATA.SIZEOF + CRTDATA.raster, 0x17);
        st8(crtdata + 4 * CRTDATA.SIZEOF + CRTDATA.pl, 0x1c);
        st8(crtdata + 4 * CRTDATA.SIZEOF + CRTDATA.bl, 0x13);
        st8(crtdata + 4 * CRTDATA.SIZEOF + CRTDATA.cl, 0x10);
        st8(crtdata + 5 * CRTDATA.SIZEOF + CRTDATA.raster, 0x12);
        st8(crtdata + 5 * CRTDATA.SIZEOF + CRTDATA.pl, 0x1f);
        st8(crtdata + 5 * CRTDATA.SIZEOF + CRTDATA.bl, 0x11);
        st8(crtdata + 5 * CRTDATA.SIZEOF + CRTDATA.cl, 0x10);
        st8(crtdata + 6 * CRTDATA.SIZEOF + CRTDATA.raster, 0x0f);
        st8(crtdata + 6 * CRTDATA.SIZEOF + CRTDATA.pl, 0x00);
        st8(crtdata + 6 * CRTDATA.SIZEOF + CRTDATA.bl, 0x0f);
        st8(crtdata + 6 * CRTDATA.SIZEOF + CRTDATA.cl, 0x10);
        init8(gdcmastersync, 0x10, 0x4e, 0x07, 0x25, 0x0d, 0x0f, 0xc8, 0x94);
        init8(gdcmastersync + 8, 0x10, 0x4e, 0x07, 0x25, 0x07, 0x07, 0x90, 0x65);
        init8(gdcmastersync + 16, 0x10, 0x4e, 0x47, 0x0c, 0x07, 0x0d, 0x90, 0x89);
        init8(gdcmastersync + 24, 0x10, 0x4e, 0x4b, 0x0c, 0x03, 0x06, 0xe0, 0x95);
        init8(gdcmastersync + 32, 0x10, 0x4e, 0x4b, 0x0c, 0x03, 0x0b, 0xdb, 0x95);
        init8(gdcmastersync + 40, 0x10, 0x4e, 0x4b, 0x0c, 0x03, 0x06, 0xe0, 0x95);
        init8(gdcslavesync, 0x02, 0x26, 0x03, 0x11, 0x86, 0x0f, 0xc8, 0x94);
        init8(gdcslavesync + 8, 0x02, 0x4e, 0x4b, 0x0c, 0x83, 0x06, 0xe0, 0x95);
        init8(gdcslavesync + 16, 0x02, 0x26, 0x03, 0x11, 0x83, 0x07, 0x90, 0x65);
        init8(gdcslavesync + 24, 0x02, 0x4e, 0x07, 0x25, 0x87, 0x07, 0x90, 0x65);
        init8(gdcslavesync + 32, 0x02, 0x26, 0x41, 0x0c, 0x83, 0x0d, 0x90, 0x89);
        init8(gdcslavesync + 40, 0x02, 0x4e, 0x47, 0x0c, 0x87, 0x0d, 0x90, 0x89);
        st8(csrform + CSRFORM.lr, 0x07);
        st8(csrform + CSRFORM.cfi, 0x3b);
        st8(csrform + 1 * CSRFORM.SIZEOF + CSRFORM.lr, 0x09);
        st8(csrform + 1 * CSRFORM.SIZEOF + CSRFORM.cfi, 0x4b);
        st8(csrform + 2 * CSRFORM.SIZEOF + CSRFORM.lr, 0x0f);
        st8(csrform + 2 * CSRFORM.SIZEOF + CSRFORM.cfi, 0x7b);
        st8(csrform + 3 * CSRFORM.SIZEOF + CSRFORM.lr, 0x13);
        st8(csrform + 3 * CSRFORM.SIZEOF + CSRFORM.cfi, 0x9b);
    }

    /**
     * ページング有効なときはそれを経由して読み書きしないと駄目
     */
    public static int bioskbd_read8(int off) {
        return Cpumem.memr_read8(0, off);
    }

    public static int bioskbd_read16(int off) {
        return Cpumem.memr_read16(0, off);
    }

    public static void bioskbd_write8(int off, int value) {
        Cpumem.memr_write8(0, off, value);
    }

    public static void bioskbd_write16(int off, int value) {
        Cpumem.memr_write16(0, off, value);
    }

    public static void bioskbd_clear(int off, int size) {
        while (size-- != 0) {
            bioskbd_write8(off++, 0);
        }
    }

    public static int keyget() {
        int pos = 0;
        int kbbufhead = 0;
        int count = 0;
        count = bioskbd_read8(Biosmem_h.MEMB_KB_COUNT);
        if (count != 0) {
            bioskbd_write8(Biosmem_h.MEMB_KB_COUNT, count - 1 & 0xff);
            pos = bioskbd_read16(Biosmem_h.MEMW_KB_BUF_HEAD);
            kbbufhead = pos + 2;
            if (Integer.compareUnsigned(kbbufhead, 0x522) >= 0) {
                kbbufhead = 0x502;
            }
            bioskbd_write16(Biosmem_h.MEMW_KB_BUF_HEAD, kbbufhead & 0xffff);
            return bioskbd_read16(pos);
        }
        return 0xffff;
    }

    /**
     * ---- master
     */
    public static void bios0x18_0a(int mode) {
        int crt = 0;
        Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
        st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~0x2d);
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, mode);
        crt = crtdata;
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 1) == 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) | 0x80);
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x08);
            crt += 2 * CRTDATA.SIZEOF;
        }
        if ((mode & 0x01) == 0) {
            crt += 1 * CRTDATA.SIZEOF;
        }
        if ((mode & 0x02) != 0) {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x04);
        }
        if ((mode & 0x04) != 0) {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x01);
        }
        if ((mode & 0x08) != 0) {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x20);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER, ldu8(crt + CRTDATA.raster));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl, ldu8(crt + CRTDATA.pl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl, ldu8(crt + CRTDATA.bl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl, ldu8(crt + CRTDATA.cl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl, 0);
        Gdc.gdc_restorekacmode();
        bios0x18_10(0);
    }

    public static void bios0x18_0c() {
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ENABLE);
            st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
        }
    }

    public static void bios0x18_0f(int seg, int off, int num, int cnt) {
        int p = 0;
        int raster = 0;
        int t = 0;
        st16(Cpumem.mem + 0x0053e, off & 0xffff);
        st16(Cpumem.mem + 0x00540, seg & 0xffff);
        st8(Cpumem.mem + 0x00547, num);
        st8(Cpumem.mem + 0x0053D, cnt);
        p = Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + (num << 2);
        if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & 0x80) != 0) {
            raster = ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER) + 1 << 4;
        } else {
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & 0x01) == 0) {
                // 25
                raster = 8 << 4;
            } else {
                // 20
                raster = 16 << 4;
            }
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & 0x80) != 0) {
                raster <<= 1;
            }
        }
        while (first(cnt, cnt = cnt - 1 & 0xff) != 0 && p < Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 0x10) {
            t = Cpumem.memr_read16(seg, off);
            t >>>= 1;
            st8(p, t & 0xff);
            st8(p + 1, t >>> 8 & 0xff);
            t = Cpumem.memr_read16(seg, off + 2);
            t *= raster;
            st8(p + 2, t & 0xff);
            st8(p + 2 + 1, t >>> 8 & 0xff);
            off += 4;
            p += 4;
        }
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
    }

    public static void bios0x18_10(int curdel) {
        int sts = 0;
        int pos = 0;
        sts = ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG);
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, sts & ~0x40);
        pos = sts & 0x01;
        if ((sts & 0x80) != 0) {
            pos += 2;
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_CNT, curdel << 5 & 0xff);
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 9, ldu8(csrform + pos * CSRFORM.SIZEOF + CSRFORM.lr));
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10, curdel << 5 & 0xff);
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11, ldu8(csrform + pos * CSRFORM.SIZEOF + CSRFORM.cfi));
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | (Gdc_h.GDCSCRN_ALLDRAW2 | Gdc_h.GDCSCRN_EXT));
    }

    public static int bios0x18_14(int seg, int off, int code) {
        final int fp = enter(32);
        int size = 0;
        int p = 0;
        final int buf = fp + 0;
        int i = 0;
        switch (code >> 8) {
        case 0x00:
            size = 0x0101;
            Cpumem.memr_write16(seg, off, 0x0101);
            p = Cpumem.mem + 0x110000 + 0x82000 + ((code & 0xff) << 4);
            Cpumem.memr_writes(seg, off + 2, p, 8);
            break;
            // case 0x28:
        case 0x29:
        case 0x2a:
        case 0x2b:
            size = 0x0102;
            Cpumem.memr_write16(seg, off, 0x0102);
            p = Cpumem.mem + 0x110000;
            p += ((code & 0x7f) << 12);
            p += (((code >> 8) - 0x20 & 0x7f) << 4);
            Cpumem.memr_writes(seg, off + 2, p, 16);
            break;
        case 0x80:
            size = 0x0102;
            p = Cpumem.mem + 0x110000 + 0x80000 + ((code & 0xff) << 4);
            Cpumem.memr_writes(seg, off + 2, p, 16);
            break;
        default:
            size = 0x0202;
            p = Cpumem.mem + 0x110000;
            p += ((code & 0x7f) << 12);
            p += (((code >> 8) - 0x20 & 0x7f) << 4);
            for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++, p++) {
                st8(buf + (i * 2 + 0), ldu8(p));
                st8(buf + (i * 2 + 1), ldu8(p + 0x800));
            }
            Cpumem.memr_writes(seg, off + 2, buf, 32);
            break;
        }
        Cpumem.memr_write16(seg, off, size);
        leave(fp + 32);
        return size;
    }

    public static void bios0x18_1a(int seg, int off, int code) {
        final int fp = enter(32);
        int p = 0;
        final int buf = fp + 0;
        int i = 0;
        if ((code >> 8 & 0x7e) == 0x76) {
            Cpumem.memr_reads(seg, off + 2, buf, 32);
            p = Cpumem.mem + 0x110000;
            p += ((code & 0x7f) << 12);
            p += (((code >> 8) - 0x20 & 0x7f) << 4);
            for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++, p++) {
                st8(p, ldu8(buf + (i * 2 + 0)));
                st8(p + 0x800, ldu8(buf + (i * 2 + 1)));
            }
            st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 0x80);
        }
        leave(fp + 32);
    }

    public static void bios0x18_16(int chr, int atr) {
        int i = 0;
        for (i = 0xa0000; Integer.compareUnsigned(i, 0xa2000) < 0; i += 2) {
            st8(Cpumem.mem + (i + 0), chr);
            st8(Cpumem.mem + (i + 1), 0);
        }
        for (; Integer.compareUnsigned(i, 0xa3fe0) < 0; i += 2) {
            st8(Cpumem.mem + i, atr);
        }
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW);
    }

    public static int bios0x18_30(int rate, int scrn) {
        int crt = 0;
        int master = 0;
        int slave = 0;
        int p = 0;
        if ((rate & 0xf8) != 0x08 || (scrn & ~0x33) != 0 || (scrn & 3) == 3) {
            return 0;
        }
        if ((scrn & 0x30) == 0x30) {
            // 640x480
            // if (rate & 4) {
            if ((rate & 0xc) != 0) {
                // np21w ver0.86 rev47 workaround
                // #if defined(BIOS_IO_EMULATION) && defined(CPUCORE_IA32)
                //  XXX: Windows3.1 DOS�v�����v�g�p �������
                // if (CPU_STAT_PM && CPU_STAT_VM86 && biosioemu.active) {
                // biosioemu_enq8(0x6a, 0x21);
                // mem[MEMB_PRXDUPD] |= 0x80;
                // crt = 4;
                // master = 3 + (scrn & 3);
                // slave = 1;
                // biosioemu_enq8(0x6a, 0x69);
                // }else
                // #endif
                {
                    Gdc.gdc_analogext(1 == 1 ? 1 : 0);
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x80);
                    crt = 4;
                    master = 3 + (scrn & 3);
                    slave = 1;
                    st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) | 1 << Gdc_h.GDCANALOG_256E);
                }
            } else {
                return 0;
            }
        } else {
            if ((scrn & 3) >= 2) {
                return 0;
            }
            if ((rate & 4) != 0) {
                // 31khz
                crt = 2;
                master = 2;
                slave = 4;
            } else if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x40) != 0) {
                // 24khz
                crt = 2;
                master = 1;
                slave = 2;
            } else {
                crt = 0;
                master = 0;
                slave = 0;
            }
            if ((scrn & 0x20) != 0 && (ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & 0x04) != 0) {
                slave += 1;
            } else {
                // #if defined(BIOS_IO_EMULATION) && defined(CPUCORE_IA32)
                //  XXX: Windows3.1 DOS�v�����v�g�p �������
                // if (CPU_STAT_PM && CPU_STAT_VM86 && biosioemu.enable && biosioemu.active) {
                // biosioemu_enq8(0x6a, 0x20); // ����͑ʖ�
                // }else
                // #endif
                {
                    Gdc.gdc_analogext(1 == 0 ? 1 : 0);
                }
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & ~0x80);
            }
            // XXX: Windows3.1 DOS�v�����v�g�p �������
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x6a, 0x68);
            } else {
                st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_256E));
            }
        }
        crt += scrn & 3;
        // #if defined(BIOS_IO_EMULATION) && defined(CPUCORE_IA32)
        //  XXX: Windows3.1 DOS�v�����v�g�p �������
        // if (CPU_STAT_PM && CPU_STAT_VM86) {
        // if (rate & 4) {
        // biosioemu_push8(0x09a8, 0x01);
        // }
        // else {
        // biosioemu_push8(0x09a8, 0x00);
        // }
        // }else
        // #endif
        {
            if ((rate & 4) != 0) {
                st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) | 1 << Gdc_h.GDCDISP_31);
            } else {
                st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) & ~(1 << Gdc_h.GDCDISP_31));
            }
        }
        Libc.memcpy(Iocore.gdc + _GDC.m + _GDCDATA.para, gdcmastersync + master * 8, 8);
        Libc.memset(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL, 0, 4);
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 80);
        p = crtdata + crt * CRTDATA.SIZEOF;
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 9, ldu8(p + CRTDATA.raster));
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10, 0);
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11, (ldu8(p + CRTDATA.raster) << 3) + 3 & 0xff);
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl, ldu8(p + CRTDATA.pl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl, ldu8(p + CRTDATA.bl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl, ldu8(p + CRTDATA.cl));
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl, 0);
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sur, 1);
        st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sdr, 0);
        Libc.memcpy(Iocore.gdc + _GDC.s + _GDCDATA.para, gdcslavesync + slave * 8, 8);
        Libc.memset(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL, 0, 4);
        if ((slave & 1) != 0) {
            // XXX: Windows3.1 DOS�v�����v�g�p �������
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0xa2, Gdc_cmd_h.CMD_PITCH);
                Bios.biosioemu_enq8(0xa0, 80);
            } else {
                st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 80);
            }
            st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) | 3);
            st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x04);
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 15, 0x40);
        } else {
            // XXX: Windows3.1 DOS�v�����v�g�p �������
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0xa2, Gdc_cmd_h.CMD_PITCH);
                Bios.biosioemu_enq8(0xa0, 40);
            } else {
                st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 40);
            }
            st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) & ~3);
            st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & ~0x04);
        }
        if ((scrn & 0x30) == 0x10) {
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 12, 200 * 40 & 0xff);
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 13, 200 * 40 >> 8);
        }
        if ((scrn & 0x20) != 0 || (ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x40) == 0) {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~0x10);
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, 0);
        } else {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x10);
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, 1);
        }
        // XXX: Windows3.1 DOS�v�����v�g�p �������
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
            Bios.biosioemu_enq8(0x6a, 0x40 | ((ldu8(Iocore.gdc + _GDC.display) & 1 << Gdc_h.GDCDISP_PLAZMA) != 0 ? 1 : 0));
            // gdcs.textdisp |= GDCSCRN_EXT; �̑���E�E�E
            Bios.biosioemu_enq8(0x6a, 0x82 | ldu8(Iocore.gdc + _GDC.clock) & 1);
            // gdcs.grphdisp |= GDCSCRN_EXT;
            Bios.biosioemu_enq8(0x62, Gdc_cmd_h.CMD_STOP);
        } else {
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) & ~Gdc_h.GDCSCRN_ENABLE);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
            st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
        }
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Cpumem.mem + 0x597, ldu8(Cpumem.mem + 0x597) & ~3);
        st8(Cpumem.mem + 0x597, ldu8(Cpumem.mem + 0x597) | scrn >> 4 & 3);
        st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & ~0x11);
        if ((scrn & 1) == 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) | 0x01);
        }
        if ((scrn & 2) != 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) | 0x10);
        }
        return 5;
    }

    public static int bios0x18_31al() {
        int rate = 0;
        rate = 0x08 + (ldu8(Iocore.gdc + _GDC.display) >> Gdc_h.GDCDISP_31 - 5 & 4);
        return rate;
    }

    public static int bios0x18_31bh() {
        int scrn = 0;
        scrn = (ldu8(Cpumem.mem + 0x597) & 3) << 4;
        if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & 0x01) == 0) {
            scrn = scrn | 0x01;
        }
        if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & 0x10) != 0) {
            scrn = scrn | 0x02;
        }
        return scrn;
    }

    /**
     * ---- slave
     */
    public static void bios0x18_40() {
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ENABLE);
            st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) | 0x80);
    }

    public static void bios0x18_41() {
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) & ~Gdc_h.GDCSCRN_ENABLE);
            st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
        }
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x7f);
    }

    public static void bios0x18_42(int mode) {
        int crtmode = 0;
        int rate = 0;
        int scrn = 0;
        int slave = 0;
        Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        crtmode = ldu8(modenum + (mode >> 6));
        rate = bios0x18_31al();
        scrn = bios0x18_31bh();
        if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & 0x80) != 0 && ((scrn & 0x30) == 0x30 || crtmode == 3)) {
            bios0x18_30(rate, (crtmode << 4) + 1 & 0xff);
        } else {
            Libc.memset(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL, 0, 4);
            if (crtmode == 2) {
                // ALL
                crtmode = 2;
                if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & 0x24) == 0x20) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) ^ 4);
                    st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) | 3);
                    Libc.memcpy(Iocore.gdc + _GDC.s + _GDCDATA.para, gdcslavesync + 24, 8);
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 80);
                    st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x08);
                }
            } else {
                if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & 0x24) == 0x24) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) ^ 4);
                    st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) & ~3);
                    if ((rate & 4) != 0) {
                        slave = 4;
                    } else {
                        slave = (ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x40) != 0 ? 2 : 0;
                    }
                    Libc.memcpy(Iocore.gdc + _GDC.s + _GDCDATA.para, gdcslavesync + slave * 8, 8);
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 40);
                    st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x08);
                }
                if ((crtmode & 1) != 0) {
                    // UPPER
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 12, 200 * 40 & 0xff);
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 13, 200 * 40 >> 8);
                }
            }
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & 4) != 0) {
                st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 15, 0x40);
            }
            if (crtmode == 2 || (ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x40) == 0) {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                    Bios.biosioemu_enq8(0x68, 0x08);
                    Bios.biosioemu_enq8(0xa2, Gdc_cmd_h.CMD_CSRFORM);
                    Bios.biosioemu_enq8(0xa0, 0x00);
                    Bios.biosioemu_enq8(0xa0, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 10));
                    Bios.biosioemu_enq8(0xa0, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 11));
                } else {
                    st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~0x10);
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, 0);
                }
            } else {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                    Bios.biosioemu_enq8(0x68, 0x09);
                    Bios.biosioemu_enq8(0xa2, Gdc_cmd_h.CMD_CSRFORM);
                    Bios.biosioemu_enq8(0xa0, 0x01);
                    Bios.biosioemu_enq8(0xa0, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 10));
                    Bios.biosioemu_enq8(0xa0, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 11));
                } else {
                    st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x10);
                    st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, 1);
                }
            }
            st8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & ~3);
            st8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) | crtmode);
        }
        if (crtmode != 3) {
            st8(Iocore.gdcs + _GDCS.disp, mode >> 4 & 1);
        }
        if ((mode & 0x20) == 0) {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~0x02);
            st8(Iocore.gdc + _GDC.mode2, ldu8(Iocore.gdc + _GDC.mode2) & ~0x04);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x68, 0x02);
                Bios.biosioemu_enq8(0x6a, 0x04);
            }
        } else {
            st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x02);
            st8(Iocore.gdc + _GDC.mode2, ldu8(Iocore.gdc + _GDC.mode2) | 0x04);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x68, 0x03);
                Bios.biosioemu_enq8(0x6a, 0x05);
            }
        }
        st8(Iocore.gdcs + _GDCS.mode2, ldu8(Iocore.gdc + _GDC.mode2));
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
    }

    public static void setbiosgdc(int csrw, int vect, int ope) {
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 43, csrw & 0xff);
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 44, csrw >>> 8 & 0xff);
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 45, csrw >>> 16 & 0xff);
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_VECTW, ldu8(vect + GDCVECT.ope));
        Gdc.gdc_vectreset(Iocore.gdc + _GDC.s);
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_WRITE, ope);
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & ~3);
        st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | ope);
    }

    /**
     * ����������	������(2ch?)�Ō��J���ꂽ�\�[�X
     */
    public static void bios0x18_45() {
        final int fp = enter(64);
        final int ucw = fp + 0;
        int i = 0;
        final int pat = fp + 44;
        int tmp = 0;
        final int vect = fp + 48;
        int GBSX1 = 0;
        int GBSY1 = 0;
        int GBLNG1 = 0;
        int GBWDPA = 0;
        int csrw = 0;
        int ope = 0;
        // �X���[�u�̏�����
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        // BX�ǂݍ���
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ucw, UCWTBL.SIZEOF);
        // ���
        GBSX1 = ldu8(ucw + UCWTBL.GBSX1) | ldu8(ucw + UCWTBL.GBSX1 + 1) << 8;
        GBSY1 = ldu8(ucw + UCWTBL.GBSY1) | ldu8(ucw + UCWTBL.GBSY1 + 1) << 8;
        GBWDPA = ldu8(ucw + UCWTBL.GBWDPA) | ldu8(ucw + UCWTBL.GBWDPA + 1) << 8;
        GBLNG1 = ldu8(ucw + UCWTBL.GBLNG1) | ldu8(ucw + UCWTBL.GBLNG1 + 1) << 8;
        // 200���C���ł��炷
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0xc0) == 0x40) {
            GBSY1 = GBSY1 + 200 & 0xffff;
        }
        // �`��������E���ɐݒ�
        st8(vect + GDCVECT.ope, 0x02);
        i = 0;
        for (; ; ) {
            // �p�^�[���ǂݍ���
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), GBWDPA + i, pat, 1);
            // �[������(gdcsub_setvect�̕K�v�Ȓl�������g���Č�͓K��)
            if (Integer.compareUnsigned(GBLNG1 - i * 8, 8) < 0) {
                Gdc_sub.gdcsub_setvectl(vect, 1, 1, GBLNG1 - i * 8, 1);
                tmp = 0xFF << 8 - (GBLNG1 - i * 8) & 0xffff;
                tmp = tmp & 0xFF;
                tmp = tmp & ldu8(pat);
                tmp = ldu8(Gdc_sub.gdcbitreverse + (tmp & 0xff)) & 0xFF;
            } else {
                Gdc_sub.gdcsub_setvectl(vect, 1, 1, 8, 1);
                tmp = ldu8(Gdc_sub.gdcbitreverse + (ldu8(pat) & 0xff)) & 0xFF;
            }
            // �`��J�n(0x49�̐^��)
            csrw = GBSY1 * 40 + (GBSX1 + i * 8 >>> 4);
            csrw += (GBSX1 + i * 8 & 0xf) << 20;
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) == 0x30) {
                ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 1) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
                Gdc_sub.gdcsub_vectl(csrw + 0x4000, vect, tmp, ope);
                ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 2) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
                Gdc_sub.gdcsub_vectl(csrw + 0x8000, vect, tmp, ope);
                ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 4) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
                csrw += 0xc000;
                Gdc_sub.gdcsub_vectl(csrw, vect, tmp, ope);
            } else {
                ope = ldu8(ucw + UCWTBL.GBDOTU) & 3;
                csrw += 0x4000 + ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) << 10);
                Gdc_sub.gdcsub_vectl(csrw, vect, tmp, ope);
            }
            // ���̃f�[�^��������Δ�����
            i++;
            if (Integer.compareUnsigned(i * 8, GBLNG1) >= 0) {
                break;
            }
        }
        // �Ō�Ɏg�����z���L��
        setbiosgdc(csrw, vect, ope);
        leave(fp + 64);
    }

    /**
     * �������܂�	������(2ch?)�Ō��J���ꂽ�\�[�X
     */
    public static void bios0x18_47() {
        final int fp = enter(64);
        final int ucw = fp + 0;
        final int vect = fp + 44;
        int GBSX1 = 0;
        int GBSY1 = 0;
        int GBSX2 = 0;
        int GBSY2 = 0;
        int func = 0;
        int csrw = 0;
        int data = 0;
        int data2 = 0;
        int GBMDOTI = 0;
        int ope = 0;
        int dx = 0;
        int dy = 0;
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ucw, UCWTBL.SIZEOF);
        GBSX1 = ldu8(ucw + UCWTBL.GBSX1) | ldu8(ucw + UCWTBL.GBSX1 + 1) << 8;
        GBSY1 = ldu8(ucw + UCWTBL.GBSY1) | ldu8(ucw + UCWTBL.GBSY1 + 1) << 8;
        GBSX2 = ldu8(ucw + UCWTBL.GBSX2) | ldu8(ucw + UCWTBL.GBSX2 + 1) << 8;
        GBSY2 = ldu8(ucw + UCWTBL.GBSY2) | ldu8(ucw + UCWTBL.GBSY2 + 1) << 8;
        Libc.memset(vect, 0, GDCVECT.SIZEOF);
        data = 0;
        data2 = 0;
        if (ldu8(ucw + UCWTBL.GBDTYP) == 0x01) {
            func = Gdc_sub.fp_gdcsub_vectl;
            Gdc_sub.gdcsub_setvectl(vect, GBSX1, GBSY1, GBSX2, GBSY2);
        } else if (ldu8(ucw + UCWTBL.GBDTYP) <= 0x02) {
            func = Gdc_sub.fp_gdcsub_vectr;
            st8(vect + GDCVECT.ope, 0x40 + (ldu8(ucw + UCWTBL.GBDSP) & 7));
            dx = (short) (GBSX2 - GBSX1);
            if (dx < 0) {
                dx = (short) (0 - dx);
            }
            dy = (short) (GBSY2 - GBSY1);
            if (dy < 0) {
                dy = (short) (0 - dy);
            }
            switch (ldu8(ucw + UCWTBL.GBDSP) & 3) {
            case 0:
                data = dy & 0xffff;
                data2 = dx & 0xffff;
                break;
            case 1:
                data2 = (dx & 0xffff) + (dy & 0xffff) & 0xffff;
                data2 = data2 >> 1;
                data = (dx & 0xffff) - (dy & 0xffff) & 0xffff;
                data = data >> 1 & 0x3fff;
                break;
            case 2:
                data = dx & 0xffff;
                data2 = dy & 0xffff;
                break;
            case 3:
                data2 = (dx & 0xffff) + (dy & 0xffff) & 0xffff;
                data2 = data2 >> 1;
                data = (dy & 0xffff) - (dx & 0xffff) & 0xffff;
                data = data >> 1 & 0x3fff;
                break;
            }
            st8(vect + GDCVECT.DC, 3);
            st8(vect + GDCVECT.DC + 1, 3 >> 8);
            st8(vect + GDCVECT.D, data & 0xff);
            st8(vect + GDCVECT.D + 1, data >> 8);
            st8(vect + GDCVECT.D2, data2 & 0xff);
            st8(vect + GDCVECT.D2 + 1, data2 >> 8);
            st8(vect + GDCVECT.D1, 255);
            st8(vect + GDCVECT.D1 + 1, 0xffff >> 8);
            st8(vect + GDCVECT.DM, data & 0xff);
            st8(vect + GDCVECT.DM + 1, data >> 8);
        } else {
            func = Gdc_sub.fp_gdcsub_vectc;
            st8(vect + GDCVECT.ope, 0x20 + (ldu8(ucw + UCWTBL.GBDSP) & 7));
            st8(vect + GDCVECT.DC, ldu8(ucw + UCWTBL.GBLNG1));
            st8(vect + GDCVECT.DC + 1, ldu8(ucw + UCWTBL.GBLNG1 + 1));
            // data = LOADINTELWORD(ucw.GBLNG2) - 1;
            data = (ldu8(ucw + UCWTBL.GBCIR) | ldu8(ucw + UCWTBL.GBCIR + 1) << 8) - 1 & 0xffff;
            st8(vect + GDCVECT.D, data & 0xff);
            st8(vect + GDCVECT.D + 1, data >> 8);
            data = data >> 1;
            st8(vect + GDCVECT.D2, data & 0xff);
            st8(vect + GDCVECT.D2 + 1, data >> 8);
            st8(vect + GDCVECT.D1, 255);
            st8(vect + GDCVECT.D1 + 1, 0x3fff >> 8);
            if (ldu8(ucw + UCWTBL.GBDTYP) == 0x04) {
                st8(vect + GDCVECT.DM, ldu8(ucw + UCWTBL.GBMDOT));
                st8(vect + GDCVECT.DM + 1, ldu8(ucw + UCWTBL.GBMDOT + 1));
            }
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0xc0) == 0x40) {
            GBSY1 = GBSY1 + 200 & 0xffff;
        }
        csrw = GBSY1 * 40 + (GBSX1 >> 4);
        csrw += (GBSX1 & 0xf) << 20;
        GBMDOTI = (ldu8(Gdc_sub.gdcbitreverse + (ldu8(ucw + UCWTBL.GBMDOTI) & 0xff)) << 8) + ldu8(Gdc_sub.gdcbitreverse + (ldu8(ucw + UCWTBL.GBMDOTI + 1) & 0xff));
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) == 0x30) {
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 1) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            Fn.V_IIII(func).call(csrw + 0x4000, vect, GBMDOTI, ope);
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 2) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            Fn.V_IIII(func).call(csrw + 0x8000, vect, GBMDOTI, ope);
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 4) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            csrw += 0xc000;
            Fn.V_IIII(func).call(csrw, vect, GBMDOTI, ope);
        } else {
            ope = ldu8(ucw + UCWTBL.GBDOTU) & 3;
            csrw += 0x4000 + ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) << 10);
            Fn.V_IIII(func).call(csrw, vect, GBMDOTI, ope);
        }
        // �Ō�Ɏg�����z���L��
        st16(Cpumem.mem + Biosmem_h.MEMW_PRXGLS, ldu16(ucw + UCWTBL.GBMDOTI));
        st8(Cpumem.mem + Gdc_cmd_h.GDC_TEXTW, GBMDOTI & 0xff);
        st8(Cpumem.mem + Gdc_cmd_h.GDC_TEXTW + 1, GBMDOTI >> 8);
        setbiosgdc(csrw, vect, ope);
        leave(fp + 64);
    }

    public static void bios0x18_49() {
        final int fp = enter(64);
        final int ucw = fp + 0;
        int i = 0;
        final int pat = fp + 44;
        int tmp = 0;
        final int vect = fp + 52;
        int GBSX1 = 0;
        int GBSY1 = 0;
        int csrw = 0;
        int ope = 0;
        Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ucw, UCWTBL.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st8(Cpumem.mem + (Biosmem_h.MEMW_PRXGLS + i), ldu8(ucw + UCWTBL.GBMDOTI + i));
            st8(pat + i, ldu8(Gdc_sub.gdcbitreverse + (ldu8(ucw + UCWTBL.GBMDOTI + i) & 0xff)));
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + (Gdc_cmd_h.GDC_TEXTW + i), ldu8(pat + i));
        }
        st8(vect + GDCVECT.ope, 0x10 + (ldu8(ucw + UCWTBL.GBDSP) & 7));
        if (ldu16(ucw + UCWTBL.GBLNG1) != 0) {
            tmp = (ldu8(ucw + UCWTBL.GBLNG2) | ldu8(ucw + UCWTBL.GBLNG2 + 1) << 8) - 1 & 0x3fff;
            st8(vect + GDCVECT.DC, tmp & 0xff);
            st8(vect + GDCVECT.DC + 1, tmp >> 8);
            st8(vect + GDCVECT.D, ldu8(ucw + UCWTBL.GBLNG1));
            st8(vect + GDCVECT.D + 1, ldu8(ucw + UCWTBL.GBLNG1 + 1));
        } else {
            st8(vect + GDCVECT.DC, 7);
            st8(vect + GDCVECT.DC + 1, 7 >> 8);
            st8(vect + GDCVECT.D, 7);
            st8(vect + GDCVECT.D + 1, 7 >> 8);
        }
        GBSX1 = ldu8(ucw + UCWTBL.GBSX1) | ldu8(ucw + UCWTBL.GBSX1 + 1) << 8;
        GBSY1 = ldu8(ucw + UCWTBL.GBSY1) | ldu8(ucw + UCWTBL.GBSY1 + 1) << 8;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0xc0) == 0x40) {
            GBSY1 = GBSY1 + 200 & 0xffff;
        }
        csrw = GBSY1 * 40 + (GBSX1 >> 4);
        csrw += (GBSX1 & 0xf) << 20;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) == 0x30) {
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 1) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            Gdc_sub.gdcsub_text(csrw + 0x4000, vect, pat, ope);
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 2) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            Gdc_sub.gdcsub_text(csrw + 0x8000, vect, pat, ope);
            ope = (ldu8(ucw + UCWTBL.GBON_PTN) & 4) != 0 ? Gdc_sub_h.GDCOPE_SET : Gdc_sub_h.GDCOPE_CLEAR;
            csrw += 0xc000;
            Gdc_sub.gdcsub_text(csrw, vect, pat, ope);
        } else {
            ope = ldu8(ucw + UCWTBL.GBDOTU) & 3;
            csrw += 0x4000 + ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x30) << 10);
            Gdc_sub.gdcsub_text(csrw, vect, pat, ope);
        }
        // �Ō�Ɏg�����z���L��
        setbiosgdc(csrw, vect, ope);
        leave(fp + 64);
    }

    public static void bios0x18_4d(int mode) {
        if ((ldu8(Cpumem.mem + 0x45c) & 0x40) != 0 && (ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & 3) == 2) {
            if (mode == 0) {
                Gdc.gdc_analogext(1 == 0 ? 1 : 0);
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & ~0x7f);
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x04);
            } else if (mode == 1) {
                Gdc.gdc_analogext(1 == 1 ? 1 : 0);
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x80);
            } else {
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x04);
            }
        }
    }

    public static void bios0x18() {
        final int fp = enter(16);
        final int tmp = fp + 0;
        int i = 0;
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h)) {
        case 0x00:
            if (bioskbd_read8(Biosmem_h.MEMB_KB_COUNT) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, keyget());
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, -1);
                break;
            }
            break;
        case 0x01:
            if (bioskbd_read8(Biosmem_h.MEMB_KB_COUNT) != 0) {
                st32(tmp + Anon_Bios18.d, bioskbd_read16(Biosmem_h.MEMW_KB_BUF_HEAD));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, bioskbd_read16(ld32(tmp + Anon_Bios18.d)));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 1);
            } else {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0);
            }
            break;
        case 0x02:
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, bioskbd_read8(Biosmem_h.MEMB_SHIFT_STS));
            break;
        case 0x03:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x43, 0x3a);
                Bios.biosioemu_enq8(0x43, 0x32);
                Bios.biosioemu_enq8(0x43, 0x16);
            } else {
                Iocore.iocore_out8(0x43, 0x3a);
                Iocore.iocore_out8(0x43, 0x32);
                Iocore.iocore_out8(0x43, 0x16);
            }
            // 呼びだし元のメモリ空間のメモリをセット
            bioskbd_clear(0x00502, 0x20);
            bioskbd_clear(0x00528, 0x13);
            bioskbd_write16(Biosmem_h.MEMW_KB_SHIFT_TBL, 0x0e00);
            bioskbd_write16(Biosmem_h.MEMW_KB_BUF_HEAD, 0x0502);
            bioskbd_write16(Biosmem_h.MEMW_KB_BUF_TAIL, 0x0502);
            bioskbd_write16(Biosmem_h.MEMW_KB_CODE_OFF, 0x0e00);
            bioskbd_write16(Biosmem_h.MEMW_KB_CODE_SEG, 0xfd80);
            break;
        case 0x04:
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, bioskbd_read8(Biosmem_h.MEMX_KB_KY_STS + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x0f)));
            break;
        case 0x05:
            if (bioskbd_read8(Biosmem_h.MEMB_KB_COUNT) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, keyget());
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 1);
            } else {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0);
            }
            break;
        case 0x0a:
            bios0x18_0a(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
            break;
        case 0x0b:
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG));
            break;
        case 0x0c:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                }
                Bios.biosioemu_push8(0x62, Gdc_cmd_h.CMD_START);
            } else {
                bios0x18_0c();
            }
            break;
        case 0x0d:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                }
                Bios.biosioemu_push8(0x62, Gdc_cmd_h.CMD_STOP);
            } else {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) & ~Gdc_h.GDCSCRN_ENABLE);
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                }
            }
            break;
        case 0x0e:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            Libc.memset(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL, 0, 16);
            st16(tmp + Anon_Bios18.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 1);
            st16(Cpumem.mem + Biosmem_h.MEMW_CRT_W_VRAMADR, ldu16(tmp + Anon_Bios18.w));
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL, ldu16(tmp + Anon_Bios18.w) & 0xff);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1, ldu16(tmp + Anon_Bios18.w) >> 8);
            st16(tmp + Anon_Bios18.w, 200 << 4);
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & 0x80) != 0) {
                st16(tmp + Anon_Bios18.w, ldu16(tmp + Anon_Bios18.w) << 1 & 0xffff);
            }
            st16(Cpumem.mem + Biosmem_h.MEMW_CRT_W_RASTER, ldu16(tmp + Anon_Bios18.w));
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2, ldu16(tmp + Anon_Bios18.w) & 0xff);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1, ldu16(tmp + Anon_Bios18.w) >> 8);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            // pcstat.screenupdate |= 2;
            break;
        case 0x0f:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            bios0x18_0f(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            break;
        case 0x10:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            bios0x18_10(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 1);
            break;
        case 0x11:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            if (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) != (ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER) | 0x80)) {
                st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER) | 0x80);
            }
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | (Gdc_h.GDCSCRN_ALLDRAW | Gdc_h.GDCSCRN_EXT));
            break;
        case 0x12:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            if (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) != ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER)) {
                st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_RASTER));
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | (Gdc_h.GDCSCRN_ALLDRAW | Gdc_h.GDCSCRN_EXT));
            }
            break;
        case 0x13:
            Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
            st16(tmp + Anon_Bios18.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 1);
            if ((ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8) != ldu16(tmp + Anon_Bios18.w)) {
                st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW, ldu16(tmp + Anon_Bios18.w) & 0xff);
                st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1, ldu16(tmp + Anon_Bios18.w) >> 8);
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
            }
            break;
        case 0x14:
            bios0x18_14(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            break;
        case 0x15:
            break;
        case 0x16:
            bios0x18_16(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h));
            break;
        case 0x17:
            Iocore.iocore_out8(0x37, 0x06);
            break;
        case 0x18:
            Iocore.iocore_out8(0x37, 0x07);
            break;
        case 0x19:
            break;
        case 0x1a:
            bios0x18_1a(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            break;
        case 0x1b:
            switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l)) {
            case 0:
                st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) & ~0x08);
                st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~0x20);
                Gdc.gdc_restorekacmode();
                break;
            case 1:
                st8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_STS_FLAG) | 0x08);
                st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | 0x20);
                Gdc.gdc_restorekacmode();
                break;
            }
            break;
        case 0x30:
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & 0x80) != 0) {
                Gdc.gdc_forceready(Gdc_h.GDCWORK_MASTER);
                Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
                st8(tmp + Anon_Bios18.r8, bios0x18_30(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h)));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ldu8(tmp + Anon_Bios18.r8));
                if (ldu8(tmp + Anon_Bios18.r8) == 0x05) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, 0);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, 1);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 1);
                }
            }
            break;
        case 0x31:
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_CRT_BIOS) & 0x80) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, bios0x18_31al());
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, bios0x18_31bh());
            }
            break;
        case 0x40:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
                if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                }
                Bios.biosioemu_push8(0xa2, Gdc_cmd_h.CMD_START);
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) | 0x80);
            } else {
                bios0x18_40();
            }
            break;
        case 0x41:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Gdc.gdc_forceready(Gdc_h.GDCWORK_SLAVE);
                if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                }
                Bios.biosioemu_push8(0xa2, Gdc_cmd_h.CMD_STOP);
                st8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x7f);
            } else {
                bios0x18_41();
            }
            break;
        case 0x42:
            bios0x18_42(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h));
            break;
        case 0x43:
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + (0 + UCWTBL.GBCPC), tmp + Anon_Bios18.col, 4);
            for (i = 0; i < 4; i++) {
                Gdc.gdc_setdegitalpal(6 - i * 2, ldu8(tmp + Anon_Bios18.col + i) >> 4);
                Gdc.gdc_setdegitalpal(7 - i * 2, ldu8(tmp + Anon_Bios18.col + i) & 15);
            }
            break;
        case 0x44:
            break;
        case 0x45:
            bios0x18_45();
            break;
        case 0x46:
            break;
        case 0x47:
        case 0x48:
            bios0x18_47();
            break;
        case 0x49:
            bios0x18_49();
            break;
        case 0x4a:
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x01) == 0) {
                st8(Iocore.gdc + _GDC.s + _GDCDATA.para, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h));
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 0x10) != 0) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) & ~0x08);
                } else {
                    st8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD, ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXDUPD) | 0x08);
                }
            }
            break;
        case 0x4d:
            bios0x18_4d(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h));
            break;
        }
        leave(fp + 16);
    }
}
