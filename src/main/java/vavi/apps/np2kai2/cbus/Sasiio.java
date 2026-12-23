// ported from np2kai: cbus/sasiio.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.bios.Bios;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._SASIIO;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sasiio.c
 */
@SuppressWarnings("unused")
public final class Sasiio {

    private Sasiio() {}

    public static final int SASI_IRQ = 9;
    public static final int SASI_DMACH = 0;
    public static final int SASIPHASE_FREE = 0;
    public static final int SASIPHASE_CMD = 1;
    public static final int SASIPHASE_C2 = 2;
    public static final int SASIPHASE_SENSE = 3;
    public static final int SASIPHASE_READ = 4;
    public static final int SASIPHASE_WRITE = 5;
    public static final int SASIPHASE_STAT = 6;
    public static final int SASIPHASE_MSG = 7;
    public static final int SASIOCR_INTE = 1;
    public static final int SASIOCR_DMAE = 2;
    public static final int SASIOCR_RST = 8;
    public static final int SASIOCR_SEL = 32;
    public static final int SASIOCR_NRDSW = 64;
    public static final int SASIOCR_CHEN = 128;
    public static final int SASIISR_INT = 1;
    public static final int SASIISR_IXO = 4;
    public static final int SASIISR_CXD = 8;
    public static final int SASIISR_MSG = 16;
    public static final int SASIISR_BSY = 32;
    public static final int SASIISR_ACK = 64;
    public static final int SASIISR_REQ = 128;

    public static final int sasiio = alloc(_SASIIO.SIZEOF, 4);

    public static final int fp_sasi_dataread = fn((Fn.I_) Sasiio::sasi_dataread);
    public static final int fp_sasi_datawrite = fn((Fn.V_I) Sasiio::sasi_datawrite);
    public static final int fp_sasi_dmafunc = fn((Fn.I_I) Sasiio::sasi_dmafunc);
    public static final int fp_sasiio_bind = fn((Fn.V_) Sasiio::sasiio_bind);
    public static final int fp_sasiio_i80 = fn((Fn.I_I) Sasiio::sasiio_i80);
    public static final int fp_sasiio_i82 = fn((Fn.I_I) Sasiio::sasiio_i82);
    public static final int fp_sasiio_o80 = fn((Fn.V_II) Sasiio::sasiio_o80);
    public static final int fp_sasiio_o82 = fn((Fn.V_II) Sasiio::sasiio_o82);
    public static final int fp_sasiio_reset = fn((Fn.V_I) Sasiio::sasiio_reset);
    public static final int fp_sasiioint = fn((Fn.V_I) Sasiio::sasiioint);

    static final int s_0 = cstr("sasi.rom");

    public static int sasiseek() {
        int sxsi = 0;
        st32(sasiio + _SASIIO.datpos, 0);
        st32(sasiio + _SASIIO.datsize, 0);
        sxsi = Sxsi.sxsi_getptr(ldu8(sasiio + _SASIIO.unit));
        if (sxsi == 0 || ldu16(sxsi + _SXSIDEV.size) != 256 || Sxsi.sxsi_read(ldu8(sasiio + _SASIIO.unit), ld32(sasiio + _SASIIO.sector) & 0xffffffffL, sasiio + _SASIIO.dat, ldu16(sxsi + _SXSIDEV.size)) != 0) {
            return Common_h.FAILURE;
        }
        st32(sasiio + _SASIIO.datsize, ldu16(sxsi + _SXSIDEV.size));
        return Common_h.SUCCESS;
    }

    public static int sasiflash() {
        int sxsi = 0;
        st32(sasiio + _SASIIO.datpos, 0);
        st32(sasiio + _SASIIO.datsize, 0);
        sxsi = Sxsi.sxsi_getptr(ldu8(sasiio + _SASIIO.unit));
        if (sxsi == 0 || ldu16(sxsi + _SXSIDEV.size) != 256 || Sxsi.sxsi_write(ldu8(sasiio + _SASIIO.unit), ld32(sasiio + _SASIIO.sector) & 0xffffffffL, sasiio + _SASIIO.dat, ldu16(sxsi + _SXSIDEV.size)) != 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static void sasidmac() {
        int en = 0;
        if ((ldu8(sasiio + _SASIIO.ocr) & SASIOCR_DMAE) != 0 && (ldu8(sasiio + _SASIIO.phase) == SASIPHASE_READ || ldu8(sasiio + _SASIIO.phase) == SASIPHASE_WRITE)) {
            en = 1 == 1 ? 1 : 0;
        } else {
            en = 1 == 0 ? 1 : 0;
        }
        st8(Iocore.dmac + _DMAC.dmach + _DMACH.ready, en);
        Dmac.dmac_check();
    }

    public static void sasiioint(int item) {
        st8(sasiio + _SASIIO.phase, SASIPHASE_STAT);
        st8(sasiio + _SASIIO.isrint, SASIISR_INT);
        if ((ldu8(sasiio + _SASIIO.ocr) & SASIOCR_INTE) != 0) {
            Pic.pic_setirq(SASI_IRQ);
        }
        sasidmac();
    }

    public static void sasisetstat(int errorcode) {
        st8(sasiio + _SASIIO.error, errorcode);
        Nevent.nevent_set(Nevent_h.NEVENT_SASIIO, 4000, fp_sasiioint, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void checkcmd() {
        int unit = 0;
        unit = ld32(Bios.sxsi_unittbl + (ldu8(sasiio + _SASIIO.cmd + 1) >> 5 & 1) * 4) & 0xff;
        st8(sasiio + _SASIIO.unit, unit);
        switch (ldu8(sasiio + _SASIIO.cmd)) {
        case 0x00:
            if (Sxsi.sxsi_getptr(unit) != 0) {
                st8(sasiio + _SASIIO.stat, 0x00);
                sasisetstat(0x00);
            } else {
                st8(sasiio + _SASIIO.stat, 0x02);
                sasisetstat(0x7f);
            }
            break;
        case 0x01:
            if (Sxsi.sxsi_getptr(unit) != 0) {
                st32(sasiio + _SASIIO.sector, 0);
                st8(sasiio + _SASIIO.stat, 0x00);
                sasisetstat(0x00);
            } else {
                st8(sasiio + _SASIIO.stat, 0x02);
                sasisetstat(0x7f);
            }
            break;
        case 0x03:
            st8(sasiio + _SASIIO.phase, SASIPHASE_SENSE);
            st32(sasiio + _SASIIO.senspos, 0);
            st8(sasiio + _SASIIO.sens, ldu8(sasiio + _SASIIO.error));
            st8(sasiio + _SASIIO.sens + 1, (ldu8(sasiio + _SASIIO.unit) << 5) + (ld32(sasiio + _SASIIO.sector) >>> 16 & 0x1f) & 0xff);
            st8(sasiio + _SASIIO.sens + 2, ld32(sasiio + _SASIIO.sector) >>> 8 & 0xff);
            st8(sasiio + _SASIIO.sens + 3, ld32(sasiio + _SASIIO.sector) & 0xff);
            st8(sasiio + _SASIIO.error, 0x00);
            st8(sasiio + _SASIIO.stat, 0x00);
            break;
        case 0x04:
            st32(sasiio + _SASIIO.sector, 0);
            st8(sasiio + _SASIIO.stat, 0);
            sasisetstat(0x0f);
            break;
        case 0x06:
            st32(sasiio + _SASIIO.sector, (ldu8(sasiio + _SASIIO.cmd + 1) & 0x1f) << 16);
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + (ldu8(sasiio + _SASIIO.cmd + 2) << 8));
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + ldu8(sasiio + _SASIIO.cmd + 3));
            st32(sasiio + _SASIIO.blocks, ldu8(sasiio + _SASIIO.cmd + 4));
            st8(sasiio + _SASIIO.stat, 0);
            if (Sxsi.sxsi_format(unit, ld32(sasiio + _SASIIO.sector) & 0xffffffffL) == 0) {
                sasisetstat(0x00);
            } else {
                sasisetstat(0x0f);
            }
            break;
        case 0x08:
            st32(sasiio + _SASIIO.sector, (ldu8(sasiio + _SASIIO.cmd + 1) & 0x1f) << 16);
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + (ldu8(sasiio + _SASIIO.cmd + 2) << 8));
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + ldu8(sasiio + _SASIIO.cmd + 3));
            st32(sasiio + _SASIIO.blocks, ldu8(sasiio + _SASIIO.cmd + 4));
            st8(sasiio + _SASIIO.stat, 0);
            if (ld32(sasiio + _SASIIO.blocks) != 0 && sasiseek() == Common_h.SUCCESS) {
                st8(sasiio + _SASIIO.phase, SASIPHASE_READ);
                sasidmac();
            } else {
                sasisetstat(0x0f);
            }
            break;
        case 0x0a:
            st32(sasiio + _SASIIO.sector, (ldu8(sasiio + _SASIIO.cmd + 1) & 0x1f) << 16);
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + (ldu8(sasiio + _SASIIO.cmd + 2) << 8));
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + ldu8(sasiio + _SASIIO.cmd + 3));
            st32(sasiio + _SASIIO.blocks, ldu8(sasiio + _SASIIO.cmd + 4));
            st8(sasiio + _SASIIO.stat, 0);
            if (ld32(sasiio + _SASIIO.blocks) != 0 && sasiseek() == Common_h.SUCCESS) {
                st8(sasiio + _SASIIO.phase, SASIPHASE_WRITE);
                sasidmac();
            } else {
                sasisetstat(0x0f);
            }
            break;
        case 0x0b:
            st32(sasiio + _SASIIO.sector, (ldu8(sasiio + _SASIIO.cmd + 1) & 0x1f) << 16);
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + (ldu8(sasiio + _SASIIO.cmd + 2) << 8));
            st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + ldu8(sasiio + _SASIIO.cmd + 3));
            st32(sasiio + _SASIIO.blocks, ldu8(sasiio + _SASIIO.cmd + 4));
            st8(sasiio + _SASIIO.stat, 0x00);
            sasisetstat(0x00);
            break;
        case 0xc2:
            st8(sasiio + _SASIIO.phase, SASIPHASE_C2);
            st32(sasiio + _SASIIO.c2pos, 0);
            st8(sasiio + _SASIIO.stat, 0x00);
            break;
        default:
            sasisetstat(0x00);
            break;
        }
    }

    public static int sasi_dmafunc(int func) {
        switch (func) {
        case Dmac_h.DMAEXT_START:
            return 1;
        case Dmac_h.DMAEXT_BREAK:
            break;
        }
        return 0;
    }

    public static int sasi_dataread() {
        int ret = 0;
        if (ldu8(sasiio + _SASIIO.phase) == SASIPHASE_READ) {
            ret = ldu8(sasiio + _SASIIO.dat + ld32(sasiio + _SASIIO.datpos));
            st32(sasiio + _SASIIO.datpos, ld32(sasiio + _SASIIO.datpos) + 1);
            if (Integer.compareUnsigned(ld32(sasiio + _SASIIO.datpos), ld32(sasiio + _SASIIO.datsize)) >= 0) {
                st32(sasiio + _SASIIO.blocks, ld32(sasiio + _SASIIO.blocks) - 1);
                if (ld32(sasiio + _SASIIO.blocks) == 0) {
                    sasisetstat(0x00);
                } else {
                    st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + 1);
                    if (sasiseek() != Common_h.SUCCESS) {
                        sasisetstat(0x0f);
                    }
                }
            }
        } else {
            ret = 0;
        }
        return ret;
    }

    public static void sasi_datawrite(int data) {
        if (ldu8(sasiio + _SASIIO.phase) == SASIPHASE_WRITE) {
            st8(sasiio + _SASIIO.dat + ld32(sasiio + _SASIIO.datpos), data);
            st32(sasiio + _SASIIO.datpos, ld32(sasiio + _SASIIO.datpos) + 1);
            if (Integer.compareUnsigned(ld32(sasiio + _SASIIO.datpos), ld32(sasiio + _SASIIO.datsize)) >= 0) {
                if (sasiflash() != Common_h.SUCCESS) {
                    sasisetstat(0x0f);
                } else {
                    st32(sasiio + _SASIIO.blocks, ld32(sasiio + _SASIIO.blocks) - 1);
                    if (ld32(sasiio + _SASIIO.blocks) == 0) {
                        sasisetstat(0x00);
                    } else {
                        st32(sasiio + _SASIIO.sector, ld32(sasiio + _SASIIO.sector) + 1);
                        if (sasiseek() != Common_h.SUCCESS) {
                            sasisetstat(0x0f);
                        }
                    }
                }
            }
        }
    }

    public static void sasiio_o80(int port, int dat) {
        switch (ldu8(sasiio + _SASIIO.phase)) {
        case SASIPHASE_FREE:
            if (dat == 1) {
                // TRACEOUT(("select controller - 1"));
                st8(sasiio + _SASIIO.phase, SASIPHASE_CMD);
                st32(sasiio + _SASIIO.cmdpos, 0);
            }
            break;
        case SASIPHASE_CMD:
            st8(sasiio + _SASIIO.cmd + ld32(sasiio + _SASIIO.cmdpos), dat);
            st32(sasiio + _SASIIO.cmdpos, ld32(sasiio + _SASIIO.cmdpos) + 1);
            if (Integer.compareUnsigned(ld32(sasiio + _SASIIO.cmdpos), 6) >= 0) {
                checkcmd();
            }
            break;
        case SASIPHASE_C2:
            st32(sasiio + _SASIIO.c2pos, ld32(sasiio + _SASIIO.c2pos) + 1);
            if (Integer.compareUnsigned(ld32(sasiio + _SASIIO.c2pos), 10) >= 0) {
                sasisetstat(0x00);
            }
            break;
        case SASIPHASE_WRITE:
            sasi_datawrite(dat);
            break;
        }
    }

    public static void sasiio_o82(int port, int dat) {
        int oldocr = 0;
        oldocr = ldu8(sasiio + _SASIIO.ocr);
        st8(sasiio + _SASIIO.ocr, dat);
        if ((oldocr & SASIOCR_RST) != 0 && (dat & SASIOCR_RST) == 0) {
            st8(sasiio + _SASIIO.phase, SASIPHASE_FREE);
        }
        sasidmac();
    }

    public static int sasiio_i80(int port) {
        int ret = 0;
        ret = 0;
        switch (ldu8(sasiio + _SASIIO.phase)) {
        case SASIPHASE_READ:
            ret = sasi_dataread();
            break;
        case SASIPHASE_STAT:
            if (ldu8(sasiio + _SASIIO.error) == 0) {
                ret = ldu8(sasiio + _SASIIO.stat);
            } else {
                ret = 0x02;
            }
            st8(sasiio + _SASIIO.phase, SASIPHASE_MSG);
            break;
        case SASIPHASE_MSG:
            st8(sasiio + _SASIIO.phase, SASIPHASE_FREE);
            break;
        case SASIPHASE_SENSE:
            ret = ldu8(sasiio + _SASIIO.sens + ld32(sasiio + _SASIIO.senspos));
            st32(sasiio + _SASIIO.senspos, ld32(sasiio + _SASIIO.senspos) + 1);
            if (Integer.compareUnsigned(ld32(sasiio + _SASIIO.senspos), 4) >= 0) {
                sasisetstat(0x00);
            }
            break;
        }
        return ret;
    }

    public static int sasiio_i82(int port) {
        int ret = 0;
        int sxsi = 0;
        if ((ldu8(sasiio + _SASIIO.ocr) & SASIOCR_NRDSW) != 0) {
            ret = ldu8(sasiio + _SASIIO.isrint);
            st8(sasiio + _SASIIO.isrint, 0);
            if (ldu8(sasiio + _SASIIO.phase) != SASIPHASE_FREE) {
                ret = ret + SASIISR_BSY & 0xff;
                ret = ret + SASIISR_REQ & 0xff;
                switch (ldu8(sasiio + _SASIIO.phase)) {
                case SASIPHASE_CMD:
                    ret = ret + SASIISR_CXD & 0xff;
                    break;
                case SASIPHASE_SENSE:
                case SASIPHASE_READ:
                    ret = ret + SASIISR_IXO & 0xff;
                    break;
                case SASIPHASE_STAT:
                    ret = ret + (SASIISR_CXD + SASIISR_IXO) & 0xff;
                    break;
                case SASIPHASE_MSG:
                    ret = ret + (SASIISR_MSG + SASIISR_CXD + SASIISR_IXO) & 0xff;
                    break;
                }
            }
        } else {
            ret = 0;
            sxsi = Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl) & 0xff);
            // SASI-1
            if (sxsi != 0) {
                ret = ret | (ldu8(sxsi + _SXSIDEV.mediatype) & 7) << 3;
            } else {
                ret = ret | 7 << 3;
            }
            sxsi = Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + 4) & 0xff);
            // SASI-2
            if (sxsi != 0) {
                ret = ret | ldu8(sxsi + _SXSIDEV.mediatype) & 7;
            } else {
                ret = ret | 7;
            }
        }
        return ret;
    }

    public static void sasiio_reset(int pConfig) {
        int fh = 0;
        int r = 0;
        Libc.memset(sasiio, 0, _SASIIO.SIZEOF);
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SASI) != 0) {
            Dmac.dmac_attach(Dmac_h.DMADEV_SASI, SASI_DMACH);
            st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & ~(1 << 0));
            fh = Dosio.file_open_rb_c(s_0);
            r = 0;
            if (fh != 0) {
                r = Dosio.file_read(fh, Cpumem.mem + 0xd0000, 0x1000);
                Dosio.file_close(fh);
            }
            if (r == 0x1000) {
            } else {
                Libc.memcpy(Cpumem.mem + 0xd0000, Sasibios_res.sasibios, 215);
            }
        }
    }

    public static void sasiio_bind() {
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SASI) != 0) {
            Iocore.iocore_attachout(0x0080, fp_sasiio_o80);
            Iocore.iocore_attachout(0x0082, fp_sasiio_o82);
            Iocore.iocore_attachinp(0x0080, fp_sasiio_i80);
            Iocore.iocore_attachinp(0x0082, fp_sasiio_i82);
        }
    }
}
