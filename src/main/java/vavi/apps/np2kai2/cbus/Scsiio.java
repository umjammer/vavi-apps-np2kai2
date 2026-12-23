// ported from np2kai: cbus/scsiio.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._SCSIIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scsiio.c
 */
@SuppressWarnings("unused")
public final class Scsiio {

    private Scsiio() {}

    public static final int scsiio = alloc(_SCSIIO.SIZEOF, 4);
    public static final int scsiirq = alloc(8, 4);

    public static final int fp_scsiio_bind = fn((Fn.V_) Scsiio::scsiio_bind);
    public static final int fp_scsiio_icc0 = fn((Fn.I_I) Scsiio::scsiio_icc0);
    public static final int fp_scsiio_icc2 = fn((Fn.I_I) Scsiio::scsiio_icc2);
    public static final int fp_scsiio_icc4 = fn((Fn.I_I) Scsiio::scsiio_icc4);
    public static final int fp_scsiio_icc6 = fn((Fn.I_I) Scsiio::scsiio_icc6);
    public static final int fp_scsiio_occ0 = fn((Fn.V_II) Scsiio::scsiio_occ0);
    public static final int fp_scsiio_occ2 = fn((Fn.V_II) Scsiio::scsiio_occ2);
    public static final int fp_scsiio_occ4 = fn((Fn.V_II) Scsiio::scsiio_occ4);
    public static final int fp_scsiio_occ6 = fn((Fn.V_II) Scsiio::scsiio_occ6);
    public static final int fp_scsiio_reset = fn((Fn.V_I) Scsiio::scsiio_reset);
    public static final int fp_scsiioint = fn((Fn.V_I) Scsiio::scsiioint);

    static final int s_0 = cstr("scsi.rom");

    /** initial values of the static data */
    public static void init_() {
        init8(scsiirq, 0x03, 0x05, 0x06, 0x09, 0x0c, 0x0d, 3, 3);
    }

    public static void scsiioint(int item) {
        if ((ldu8(scsiio + _SCSIIO.membank) & 4) != 0) {
            Pic.pic_setirq(ldu8(scsiirq + (ldu8(scsiio + _SCSIIO.resent) >> 3 & 7)));
        }
        st8(scsiio + _SCSIIO.auxstatus, 0x80);
    }

    public static void scsiintr(int status) {
        st8(scsiio + _SCSIIO.scsistatus, status);
        Nevent.nevent_set(Nevent_h.NEVENT_SCSIIO, 4000, fp_scsiioint, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void scsicmd(int cmd) {
        int ret = 0;
        int id = 0;
        id = ldu8(scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_DSTID) & 7;
        switch (cmd) {
        case Scsiio_tbl.SCSICMD_RESET:
            scsiintr(Scsiio_tbl.SCSISTAT_RESET);
            break;
        case Scsiio_tbl.SCSICMD_NEGATE:
            ret = Scsicmd.scsicmd_negate(id);
            scsiintr(ret);
            break;
        case Scsiio_tbl.SCSICMD_SEL:
            ret = Scsicmd.scsicmd_select(id);
            if ((ret & 0x80) != 0) {
                scsiintr(0x11);
            } else {
                scsiintr(ret);
            }
            break;
        case Scsiio_tbl.SCSICMD_SEL_TR:
            ret = Scsicmd.scsicmd_transfer(id, scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_CDB);
            if (ret != 0xff) {
                scsiintr(ret);
            }
            break;
        }
    }

    public static void scsiio_occ0(int port, int dat) {
        st32(scsiio + _SCSIIO.port, dat);
    }

    public static void scsiio_occ2(int port, int dat) {
        int bit = 0;
        if (Integer.compareUnsigned(ld32(scsiio + _SCSIIO.port), 0x40) < 0) {
        }
        if (Integer.compareUnsigned(ld32(scsiio + _SCSIIO.port), 0x19) <= 0) {
            st8(scsiio + _SCSIIO.reg + ld32(scsiio + _SCSIIO.port), dat);
            if (ld32(scsiio + _SCSIIO.port) == Scsiio_tbl.SCSICTR_CMD) {
                scsicmd(dat);
            }
            st32(scsiio + _SCSIIO.port, ld32(scsiio + _SCSIIO.port) + 1);
        } else {
            switch (ld32(scsiio + _SCSIIO.port)) {
            case Scsiio_tbl.SCSICTR_MEMBANK:
                st8(scsiio + _SCSIIO.membank, dat);
                if ((dat & 0x40) == 0) {
                    Libc.memcpy(Cpumem.mem + 0xd2000, scsiio + _SCSIIO.bios, 0x2000);
                } else {
                    Libc.memcpy(Cpumem.mem + 0xd2000, scsiio + _SCSIIO.bios + 8192, 0x2000);
                }
                break;
            case 0x3f:
                bit = 1 << (dat & 7);
                if ((dat & 8) != 0) {
                    st8(scsiio + _SCSIIO.datmap, ldu8(scsiio + _SCSIIO.datmap) | bit);
                } else {
                    if ((ldu8(scsiio + _SCSIIO.datmap) & bit) != 0) {
                        st8(scsiio + _SCSIIO.datmap, ldu8(scsiio + _SCSIIO.datmap) & ~bit);
                        if (bit == 1 << 1) {
                            st32(scsiio + _SCSIIO.wrdatpos, 0);
                        } else if (bit == 1 << 5) {
                            st32(scsiio + _SCSIIO.rddatpos, 0);
                        }
                    }
                }
                break;
            }
        }
    }

    public static void scsiio_occ4(int port, int dat) {
    }

    public static void scsiio_occ6(int port, int dat) {
        st8(scsiio + _SCSIIO.data + (ld32(scsiio + _SCSIIO.wrdatpos) & 0x7fff), dat);
        st32(scsiio + _SCSIIO.wrdatpos, ld32(scsiio + _SCSIIO.wrdatpos) + 1);
    }

    public static int scsiio_icc0(int port) {
        int ret = 0;
        ret = ldu8(scsiio + _SCSIIO.auxstatus);
        st8(scsiio + _SCSIIO.auxstatus, 0);
        return ret;
    }

    public static int scsiio_icc2(int port) {
        int ret = 0;
        switch (ld32(scsiio + _SCSIIO.port)) {
        case Scsiio_tbl.SCSICTR_STATUS:
            st32(scsiio + _SCSIIO.port, ld32(scsiio + _SCSIIO.port) + 1);
            return ldu8(scsiio + _SCSIIO.scsistatus);
        case Scsiio_tbl.SCSICTR_MEMBANK:
            return ldu8(scsiio + _SCSIIO.membank);
        case Scsiio_tbl.SCSICTR_MEMWND:
            return ldu8(scsiio + _SCSIIO.memwnd);
        case Scsiio_tbl.SCSICTR_RESENT:
            return ldu8(scsiio + _SCSIIO.resent);
        case 0x36:
            return 0;
        }
        if (Integer.compareUnsigned(ld32(scsiio + _SCSIIO.port), 0x19) <= 0) {
            ret = ldu8(scsiio + _SCSIIO.reg + ld32(scsiio + _SCSIIO.port));
            st32(scsiio + _SCSIIO.port, ld32(scsiio + _SCSIIO.port) + 1);
            return ret;
        }
        return 0xff;
    }

    public static int scsiio_icc4(int port) {
        return 0x00;
    }

    public static int scsiio_icc6(int port) {
        int ret = 0;
        ret = ldu8(scsiio + _SCSIIO.data + (ld32(scsiio + _SCSIIO.rddatpos) & 0x7fff));
        st32(scsiio + _SCSIIO.rddatpos, ld32(scsiio + _SCSIIO.rddatpos) + 1);
        return ret;
    }

    public static void scsiio_reset(int pConfig) {
        int fh = 0;
        int r = 0;
        Libc.memset(scsiio, 0, _SCSIIO.SIZEOF);
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SCSI) != 0) {
            st8(scsiio + _SCSIIO.memwnd, (0xd200 & 0x0e00) >> 9);
            st8(scsiio + _SCSIIO.resent, (3 << 3) + (7 << 0));
            st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) | 3 << 2);
            // ramにする
            fh = Dosio.file_open_rb_c(s_0);
            r = 0;
            if (fh != 0) {
                r = Dosio.file_read(fh, scsiio + _SCSIIO.bios, 0x4000);
                Dosio.file_close(fh);
            }
            if (r != 0) {
                // if (r == 0x4000) {
            } else {
                Libc.memset(Cpumem.mem + 0xd2000, 0, 0x4000);
                Libc.memcpy(scsiio + _SCSIIO.bios, Scsibios_res.scsibios, 164);
            }
            Libc.memcpy(Cpumem.mem + 0xd2000, scsiio + _SCSIIO.bios, 0x2000);
        }
    }

    public static void scsiio_bind() {
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SCSI) != 0) {
            Iocore.iocore_attachout(0x0cc0, fp_scsiio_occ0);
            Iocore.iocore_attachout(0x0cc2, fp_scsiio_occ2);
            Iocore.iocore_attachout(0x0cc4, fp_scsiio_occ4);
            Iocore.iocore_attachout(0x0cc6, fp_scsiio_occ6);
            Iocore.iocore_attachinp(0x0cc0, fp_scsiio_icc0);
            Iocore.iocore_attachinp(0x0cc2, fp_scsiio_icc2);
            Iocore.iocore_attachinp(0x0cc4, fp_scsiio_icc4);
            Iocore.iocore_attachinp(0x0cc6, fp_scsiio_icc6);
        }
    }
}
