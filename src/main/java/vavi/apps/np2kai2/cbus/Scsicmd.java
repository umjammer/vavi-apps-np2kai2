// ported from np2kai: cbus/scsicmd.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._SCSIIO;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scsicmd.c
 */
@SuppressWarnings("unused")
public final class Scsicmd {

    private Scsicmd() {}

    public static final int hdd_inquiry = alloc(32, 4);
    /**
     * ---- BIOS から
     */
    public static final int stat2ret = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(hdd_inquiry,
                0x00, 0x00, 0x02, 0x02, 0x1c, 0x00, 0x00, 0x18, 'N', 'E', 'C', 0x20, 0x20, 0x20, 0x20, 0x20,
                'N', 'P', '2', '-', 'H', 'D', 'D', 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20, 0x20);
        init8(stat2ret, 0x40, 0x00, 0x10, 0x00, 0x20, 0x00, 0x10, 0x00, 0x30, 0x00, 0x10, 0x00, 0x20, 0x00, 0x10, 0x00);
    }

    public static int scsicmd_datain(int sxsi, int cdb) {
        int length = 0;
        switch (ldu8(cdb)) {
        case 0x12:
            // Logical unit number = cdb[1] >> 5;
            // EVPD = cdb[1] & 1;
            // Page code = cdb[2];
            length = ldu8(cdb + 4);
            if (length != 0) {
                Libc.memcpy(Scsiio.scsiio + _SCSIIO.data, hdd_inquiry, Integer.compareUnsigned(length, 0x20) < 0 ? length : 0x20);
            }
            break;
        default:
            length = 0;
        }
        return length;
    }

    public static int scsicmd_negate(int id) {
        st32(Scsiio.scsiio + _SCSIIO.phase, 0);
        return 0x85;
    }

    public static int scsicmd_select(int id) {
        int sxsi = 0;
        if ((ldu8(Scsiio.scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_TARGETLUN) & 7) != 0) {
            return 0x42;
        }
        sxsi = Sxsi.sxsi_getptr(0x20 + id & 0xff);
        if (sxsi != 0 && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
            st32(Scsiio.scsiio + _SCSIIO.phase, Scsiio_tbl.SCSIPH_COMMAND);
            return 0x8a;
        }
        return 0x42;
    }

    public static int scsicmd_transfer(int id, int cdb) {
        int sxsi = 0;
        int leng = 0;
        if ((ldu8(Scsiio.scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_TARGETLUN) & 7) != 0) {
            return 0x42;
        }
        sxsi = Sxsi.sxsi_getptr(0x20 + id & 0xff);
        if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            return 0x42;
        }
        switch (ldu8(cdb)) {
        case 0x00:
            return 0x16;
            // Succeed
        case 0x12:
            leng = scsicmd_datain(sxsi, cdb);
            // Abort
            // Pause
            return 0x16;
        }
        return 0xff;
    }

    public static int scsicmd_cmd(int id) {
        int sxsi = 0;
        if ((ldu8(Scsiio.scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_TARGETLUN) & 7) != 0) {
            return 0x42;
        }
        sxsi = Sxsi.sxsi_getptr(0x20 + id & 0xff);
        if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            return 0x42;
        }
        switch (ldu8(Scsiio.scsiio + _SCSIIO.cmd)) {
        case 0x00:
            return 0x8b;
            // Transfer Status要求
        case 0x12:
            scsicmd_datain(sxsi, Scsiio.scsiio + _SCSIIO.cmd);
            st32(Scsiio.scsiio + _SCSIIO.phase, Scsiio_tbl.SCSIPH_DATAIN);
            return 0x89;
        }
        return 0xff;
    }

    public static int scsicmd_send() {
        switch (ld32(Scsiio.scsiio + _SCSIIO.phase)) {
        case Scsiio_tbl.SCSIPH_COMMAND:
            st32(Scsiio.scsiio + _SCSIIO.cmdpos, 0);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static int bios1bc_seltrans(int id) {
        final int fp = enter(16);
        final int cdb = fp + 0;
        int ret = 0;
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), cdb, 16);
        st8(Scsiio.scsiio + _SCSIIO.reg + Scsiio_tbl.SCSICTR_TARGETLUN, ldu8(cdb));
        if ((ldu8(cdb + 1) & 0x0c) == 0x08) {
            // OUT
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), Scsiio.scsiio + _SCSIIO.data, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        }
        ret = scsicmd_transfer(id, cdb + 4);
        if ((ldu8(cdb + 1) & 0x0c) == 0x04) {
            // IN
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), Scsiio.scsiio + _SCSIIO.data, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        }
        leave(fp + 16);
        return ret;
    }

    public static void scsicmd_bios() {
        int flag = 0;
        int ret = 0;
        int stat = 0;
        int cmd = 0;
        int dstid = 0;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0) {
            // エラーぽ
            return;
        }
        flag = Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4) & 0xbe;
        ret = ldu8(Cpumem.mem + 0x0483);
        cmd = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x1f;
        dstid = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 7;
        if ((ret & 0x80) != 0) {
            st8(Cpumem.mem + 0x0483, ldu8(Cpumem.mem + 0x0483) & 0x7f);
        } else if (Integer.compareUnsigned(cmd, 0x18) < 0) {
            switch (cmd) {
            case 0x00:
                stat = 0x00;
                break;
            case 0x03:
                stat = scsicmd_negate(dstid);
                break;
            case 0x07:
                stat = scsicmd_select(dstid);
                break;
            case 0x09:
                stat = bios1bc_seltrans(dstid);
                break;
            default:
                stat = 0x42;
                break;
            }
            ret = ldu8(stat2ret + (stat >> 4)) + (stat & 0x0f) & 0xff;
            st8(Cpumem.mem + 0x0483, ret);
        } else {
            if (((ret ^ cmd) & 0x0f) != 0) {
                ret = (cmd | 0x80) & 0xff;
            } else {
                switch (cmd) {
                case 0x19:
                    Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), Scsiio.scsiio + _SCSIIO.data, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Scsiio.scsiio + _SCSIIO.phase, Scsiio_tbl.SCSIPH_STATUS);
                    stat = 0x8b;
                    break;
                case 0x1a:
                    Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), Scsiio.scsiio + _SCSIIO.cmd, 12);
                    stat = scsicmd_cmd(dstid);
                    break;
                case 0x1b:
                    st32(Scsiio.scsiio + _SCSIIO.phase, Scsiio_tbl.SCSIPH_MSGIN);
                    stat = 0x8f;
                    break;
                case 0x1f:
                    st32(Scsiio.scsiio + _SCSIIO.phase, 0);
                    stat = 0x80;
                    break;
                default:
                    stat = 0x42;
                    break;
                }
                ret = ldu8(stat2ret + (stat >> 4)) + (stat & 0x0f) & 0xff;
            }
            st8(Cpumem.mem + 0x0483, ret);
        }
        flag = flag | ret & 1 << 6;
        if ((ret & 0x80) != 0) {
            flag = flag | 1 << 0;
            ret = ret & 0x7f;
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ret);
        Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4, flag);
    }
}
