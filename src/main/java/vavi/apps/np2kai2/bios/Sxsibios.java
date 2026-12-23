// ported from np2kai: bios/sxsibios.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Keystat_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.Timing;
import vavi.apps.np2kai2.cbus.Scsicmd;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.B1BREG;
import vavi.apps.np2kai2.struct.BIOSIOEMU;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.KEYSTAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.REGBAK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsibios.c
 */
@SuppressWarnings("unused")
public final class Sxsibios {

    private Sxsibios() {}

    public static final int sasifunc = alloc(64, 4);
    public static final int scsifunc = alloc(64, 4);

    public static final int fp_np2sysp_sasi = fn((Fn.V_II) Sxsibios::np2sysp_sasi);
    public static final int fp_np2sysp_scsi = fn((Fn.V_II) Sxsibios::np2sysp_scsi);
    public static final int fp_np2sysp_scsidev = fn((Fn.V_II) Sxsibios::np2sysp_scsidev);
    public static final int fp_sasibios_format = fn((Fn.I_II) Sxsibios::sasibios_format);
    public static final int fp_sasibios_init = fn((Fn.I_II) Sxsibios::sasibios_init);
    public static final int fp_sasibios_read = fn((Fn.I_II) Sxsibios::sasibios_read);
    public static final int fp_sasibios_sense = fn((Fn.I_II) Sxsibios::sasibios_sense);
    public static final int fp_sasibios_write = fn((Fn.I_II) Sxsibios::sasibios_write);
    public static final int fp_scsibios_chginf = fn((Fn.I_II) Sxsibios::scsibios_chginf);
    public static final int fp_scsibios_format = fn((Fn.I_II) Sxsibios::scsibios_format);
    public static final int fp_scsibios_init = fn((Fn.I_II) Sxsibios::scsibios_init);
    public static final int fp_scsibios_read = fn((Fn.I_II) Sxsibios::scsibios_read);
    public static final int fp_scsibios_sense = fn((Fn.I_II) Sxsibios::scsibios_sense);
    public static final int fp_scsibios_setsec = fn((Fn.I_II) Sxsibios::scsibios_setsec);
    public static final int fp_scsibios_write = fn((Fn.I_II) Sxsibios::scsibios_write);
    public static final int fp_sxsibios_failed = fn((Fn.I_II) Sxsibios::sxsibios_failed);
    public static final int fp_sxsibios_succeed = fn((Fn.I_II) Sxsibios::sxsibios_succeed);

    /** initial values of the static data */
    public static void init_() {
        init32(sasifunc, fp_sxsibios_failed, fp_sxsibios_succeed, fp_sxsibios_failed, fp_sasibios_init, fp_sasibios_sense, fp_sasibios_write, fp_sasibios_read, fp_sxsibios_succeed, fp_sxsibios_failed, fp_sxsibios_failed, fp_sxsibios_failed, fp_sxsibios_failed, fp_sxsibios_failed, fp_sasibios_format, fp_sxsibios_failed, fp_sxsibios_succeed);
        init32(scsifunc, fp_sxsibios_failed, fp_sxsibios_succeed, fp_sxsibios_failed, fp_scsibios_init, fp_scsibios_sense, fp_scsibios_write, fp_scsibios_read, fp_sxsibios_succeed, fp_sxsibios_failed, fp_sxsibios_failed, fp_scsibios_setsec, fp_sxsibios_failed, fp_scsibios_chginf, fp_scsibios_format, fp_sxsibios_failed, fp_sxsibios_succeed);
    }

    public static int sxsi_pos(int type, int sxsi, int ppos) {
        int ret = 0;
        long pos = 0;
        ret = 0;
        pos = 0L;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x80) != 0) {
            if (ld64(sxsi + _SXSIDEV.totals) > (long) (65535 * 16 * 255)) {
                if ((long) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >= ld64(sxsi + _SXSIDEV.totals) / 255L / 255L) {
                    ret = 0xd0;
                }
                pos = ((long) (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) * 255) + (long) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h)) * 255L + (long) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            } else {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l) >= ldu8(sxsi + _SXSIDEV.sectors) || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h) >= ldu8(sxsi + _SXSIDEV.surfaces) || ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >= ldu16(sxsi + _SXSIDEV.cylinders)) {
                    ret = 0xd0;
                }
                pos = ((long) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) * (long) ldu8(sxsi + _SXSIDEV.surfaces) + (long) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h)) * (long) ldu8(sxsi + _SXSIDEV.sectors) + (long) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            }
        } else {
            if (ld64(sxsi + _SXSIDEV.totals) > (long) 0xffffff) {
                // 大容量ディスク用
                pos = (long) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) << 16 | (long) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            } else {
                pos = (long) (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l) << 16 | ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            }
            if (type == Sxsibios_h.SXSIBIOS_SASI) {
                pos &= (long) 0x1fffff;
            }
            if (pos >= ld64(sxsi + _SXSIDEV.totals)) {
                ret = 0xd0;
            }
        }
        st64(ppos, pos);
        if (ldu16(sxsi + _SXSIDEV.size) > 4096) {
            ret = 0xd0;
        }
        return ret;
    }

    public static int sasibios_write(int type, int sxsi) {
        final int fp = enter(4112);
        int ret = 0;
        int size = 0;
        final int pos_p = fp + 0;
        int addr = 0;
        int r = 0;
        final int work = fp + 8;
        size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        if (size == 0) {
            size = 0x10000;
        }
        ret = sxsi_pos(type, sxsi, pos_p);
        if (ret == 0) {
            addr = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) << 4) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            while (size != 0) {
                r = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
                Cpumem.meml_reads(addr, work, r);
                ret = Sxsi.sxsi_write(ld32(Bios.sxsi_unittbl + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) * 4) & 0xff, ld64(pos_p), work, r);
                if (ret >= 0x20) {
                    break;
                }
                addr += r;
                size -= r;
                st64(pos_p, ld64(pos_p) + 1);
            }
        }
        leave(fp + 4112);
        return ret;
    }

    public static int scsibios_write(int type, int sxsi) {
        final int fp = enter(4112);
        int ret = 0;
        int size = 0;
        final int pos_p = fp + 0;
        int addr = 0;
        int r = 0;
        final int work = fp + 8;
        size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        if (size == 0) {
            size = 0x10000;
        }
        ret = sxsi_pos(type, sxsi, pos_p);
        if (ret == 0) {
            addr = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) << 4) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            while (size != 0) {
                r = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
                Cpumem.meml_reads(addr, work, r);
                ret = Sxsi.sxsi_write(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ld64(pos_p), work, r);
                if (ret >= 0x20) {
                    break;
                }
                addr += r;
                size -= r;
                st64(pos_p, ld64(pos_p) + 1);
            }
        }
        leave(fp + 4112);
        return ret;
    }

    public static int sasibios_read(int type, int sxsi) {
        final int fp = enter(4112);
        int ret = 0;
        int size = 0;
        final int pos_p = fp + 0;
        int addr = 0;
        int r = 0;
        final int work = fp + 8;
        long posbase = 0;
        int oldAL = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        if (size == 0) {
            size = 0x10000;
        }
        ret = sxsi_pos(type, sxsi, pos_p);
        posbase = ld64(pos_p);
        if (ret == 0) {
            addr = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) << 4) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            while (size != 0) {
                r = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
                ret = Sxsi.sxsi_read(ld32(Bios.sxsi_unittbl + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) * 4) & 0xff, ld64(pos_p), work, r);
                if (ret >= 0x20) {
                    break;
                }
                Cpumem.meml_writes(addr, work, r);
                addr += r;
                size -= r;
                st64(pos_p, ld64(pos_p) + 1);
            }
        }
        if ((oldAL & 0xf0) == 0x80) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                if (ld64(sxsi + _SXSIDEV.totals) > (long) 0xffffff) {
                    // 大容量ディスク用
                    // for Windows 9x IDE Driver
                    int sn = 0;
                    int cy = 0;
                    int hd = 0;
                    sn = (int) (posbase % 255L + 1L) & 0xff;
                    posbase /= 255L;
                    hd = (int) (posbase % 255L) & 0xff;
                    posbase /= 255L;
                    cy = (int) (posbase & (long) 0xffff);
                    // LIFOなので逆順注意
                    Bios.biosioemu_push8(0x644, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) / 512 & 0xff);
                    Bios.biosioemu_push8(0x646, sn);
                    Bios.biosioemu_push8(0x64a, cy >> 8 & 0xff);
                    Bios.biosioemu_push8(0x648, cy & 0xff);
                    Bios.biosioemu_push8_read(0x64e);
                    Bios.biosioemu_push8(0x64c, 0xA0 | (ld32(Bios.sxsi_unittbl + (oldAL & 0x3) * 4) & 0x1) << 4 | hd & 0x0f);
                    Bios.biosioemu_push8_read(0x432);
                    if ((ld32(Bios.sxsi_unittbl + (oldAL & 0x3) * 4) & 0xf) >= 0x2) {
                        Bios.biosioemu_push8(0x432, 0x01);
                    } else {
                        Bios.biosioemu_push8(0x432, 0x00);
                    }
                    Bios.biosioemu_push8_read(0x430);
                } else {
                    // for Windows 9x IDE Driver
                    int sn = 0;
                    int cy = 0;
                    int hd = 0;
                    sn = (int) (posbase % (long) ldu8(sxsi + _SXSIDEV.sectors) + 1L) & 0xff;
                    posbase /= (long) ldu8(sxsi + _SXSIDEV.sectors);
                    hd = (int) (posbase % (long) ldu8(sxsi + _SXSIDEV.surfaces)) & 0xff;
                    posbase /= (long) ldu8(sxsi + _SXSIDEV.surfaces);
                    cy = (int) (posbase & (long) 0xffff);
                    // LIFOなので逆順注意
                    Bios.biosioemu_push8(0x644, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) / 512 & 0xff);
                    Bios.biosioemu_push8(0x646, sn);
                    Bios.biosioemu_push8(0x64a, cy >> 8 & 0xff);
                    Bios.biosioemu_push8(0x648, cy & 0xff);
                    Bios.biosioemu_push8_read(0x64e);
                    Bios.biosioemu_push8(0x64c, 0xA0 | (ld32(Bios.sxsi_unittbl + (oldAL & 0x3) * 4) & 0x1) << 4 | hd & 0x0f);
                    Bios.biosioemu_push8_read(0x432);
                    if ((ld32(Bios.sxsi_unittbl + (oldAL & 0x3) * 4) & 0xf) >= 0x2) {
                        Bios.biosioemu_push8(0x432, 0x01);
                    } else {
                        Bios.biosioemu_push8(0x432, 0x00);
                    }
                    Bios.biosioemu_push8_read(0x430);
                }
                // XXX: WORKAROUND for WinNT4.0 正常な接続フラグに書き戻す
                if (ldu8(Cpumem.mem + 0x05bb) != 0) {
                    st8(Cpumem.mem + 0x05ba, ldu8(Cpumem.mem + 0x05bb));
                    st8(Cpumem.mem + 0x05bb, 0);
                }
            }
        }
        leave(fp + 4112);
        return ret;
    }

    public static int scsibios_read(int type, int sxsi) {
        final int fp = enter(4112);
        int ret = 0;
        int size = 0;
        final int pos_p = fp + 0;
        int addr = 0;
        int r = 0;
        final int work = fp + 8;
        long posbase = 0;
        int oldAL = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        if (size == 0) {
            size = 0x10000;
        }
        ret = sxsi_pos(type, sxsi, pos_p);
        posbase = ld64(pos_p);
        if (ret == 0) {
            addr = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) << 4) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            while (size != 0) {
                r = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
                ret = Sxsi.sxsi_read(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ld64(pos_p), work, r);
                if (ret >= 0x20) {
                    break;
                }
                Cpumem.meml_writes(addr, work, r);
                addr += r;
                size -= r;
                st64(pos_p, ld64(pos_p) + 1);
            }
        }
        leave(fp + 4112);
        return ret;
    }

    public static int sasibios_format(int type, int sxsi) {
        final int fp = enter(16);
        int ret = 0;
        final int pos_p = fp + 0;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0) {
            if (type == Sxsibios_h.SXSIBIOS_SCSI) {
                // とりあえずSCSIのみ
                int count = 0;
                long posmax = 0;
                count = Timing.timing_getcount();
                // 時間を止める
                ret = 0;
                st64(pos_p, 0L);
                posmax = (long) ldu8(sxsi + _SXSIDEV.surfaces) * (long) ldu16(sxsi + _SXSIDEV.cylinders);
                while (ld64(pos_p) < posmax) {
                    ret = Sxsi.sxsi_format(ld32(Bios.sxsi_unittbl + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) * 4) & 0xff, ld64(pos_p) * (long) ldu8(sxsi + _SXSIDEV.sectors));
                    if (ret != 0) {
                        break;
                    }
                    st64(pos_p, ld64(pos_p) + 1);
                }
                Timing.timing_setcount(count);
            } else {
                ret = 0xd0;
            }
        } else {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l) != 0) {
                ret = 0x30;
            } else {
                // i286_memstr_read(CPU_ES, CPU_BP, work, CPU_BX);
                ret = sxsi_pos(type, sxsi, pos_p);
                if (ret == 0) {
                    ret = Sxsi.sxsi_format(ld32(Bios.sxsi_unittbl + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) * 4) & 0xff, ld64(pos_p));
                }
            }
        }
        leave(fp + 16);
        return ret;
    }

    public static int scsibios_format(int type, int sxsi) {
        final int fp = enter(16);
        int ret = 0;
        final int pos_p = fp + 0;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0) {
            if (type == Sxsibios_h.SXSIBIOS_SCSI) {
                // とりあえずSCSIのみ
                int count = 0;
                long posmax = 0;
                count = Timing.timing_getcount();
                // 時間を止める
                ret = 0;
                st64(pos_p, 0L);
                posmax = (long) ldu8(sxsi + _SXSIDEV.surfaces) * (long) ldu16(sxsi + _SXSIDEV.cylinders);
                while (ld64(pos_p) < posmax) {
                    ret = Sxsi.sxsi_format(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ld64(pos_p) * (long) ldu8(sxsi + _SXSIDEV.sectors));
                    if (ret != 0) {
                        break;
                    }
                    st64(pos_p, ld64(pos_p) + 1);
                }
                Timing.timing_setcount(count);
            } else {
                ret = 0xd0;
            }
        } else {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l) != 0) {
                ret = 0x30;
            } else {
                // i286_memstr_read(CPU_ES, CPU_BP, work, CPU_BX);
                ret = sxsi_pos(type, sxsi, pos_p);
                if (ret == 0) {
                    ret = Sxsi.sxsi_format(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ld64(pos_p));
                }
            }
        }
        leave(fp + 16);
        return ret;
    }

    public static int sxsibios_succeed(int type, int sxsi) {
        return 0x00;
    }

    public static int sxsibios_failed(int type, int sxsi) {
        return 0x40;
    }

    /**
     * ---- sasi & IDE
     */
    public static int sasibios_init(int type, int sxsi) {
        int diskequip = 0;
        int i = 0;
        int bit = 0;
        diskequip = ldu16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP);
        diskequip = diskequip & 0xf0ff;
        for (i = 0x00, bit = 0x0100; i < 0x04; i = i + 1 & 0xff, bit = bit << 1 & 0xffff) {
            // sxsi = sxsi_getptr(i);
            // if ((sxsi) && ((sxsi->flag & SXSIFLAG_READY) &&
            // sxsi->devtype==SXSIDEV_HDD || sxsi->devtype==SXSIDEV_CDROM)) { diskequip
            // |= bit;
            // }
            sxsi = Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + i * 4) & 0xff);
            if (sxsi != 0 && ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0 && ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD)) {
                diskequip = diskequip | bit;
            }
        }
        st16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP, diskequip);
        return 0x00;
    }

    public static int sasibios_sense(int type, int sxsi) {
        if (type == Sxsibios_h.SXSIBIOS_SASI) {
            return ldu8(sxsi + _SXSIDEV.mediatype) & 7;
        } else {
            int lbasize = 0;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0x84) {
                if (ld64(sxsi + _SXSIDEV.totals) > (long) (65535 * 16 * 255)) {
                    long tmpCyl = (int) (ld64(sxsi + _SXSIDEV.totals) / 255L / 255L) & 0xffffffffL;
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(sxsi + _SXSIDEV.size));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, (int) (tmpCyl < (long) 0xffff ? tmpCyl : (long) 0xffff) & 0xffff);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h, 255);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l, 255);
                } else {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(sxsi + _SXSIDEV.size));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(sxsi + _SXSIDEV.cylinders));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h, ldu8(sxsi + _SXSIDEV.surfaces));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l, ldu8(sxsi + _SXSIDEV.sectors));
                }
            }
            if (ldu8(sxsi + _SXSIDEV.sectors) == 33 && ldu8(sxsi + _SXSIDEV.surfaces) <= 8) {
                // SASIっぽい
                lbasize = ldu16(sxsi + _SXSIDEV.cylinders) * ldu8(sxsi + _SXSIDEV.surfaces) * ldu8(sxsi + _SXSIDEV.sectors) * ldu16(sxsi + _SXSIDEV.size);
                if (Integer.compareUnsigned(lbasize, 10475520) < 0) {
                    return 0;
                } else if (Integer.compareUnsigned(lbasize, 15713280) < 0) {
                    return 1;
                } else if (Integer.compareUnsigned(lbasize, 20275200) < 0) {
                    return 2;
                } else if (Integer.compareUnsigned(lbasize, 41564160) < 0) {
                    return 3;
                } else if (lbasize == 41564160) {
                    return 4;
                } else {
                    return 0x0f;
                }
            } else {
                return 0x0f;
            }
        }
    }

    public static int sasibios_operate() {
        int type = 0;
        int sxsi = 0;
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            type = Sxsibios_h.SXSIBIOS_IDE;
        } else if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SASI) != 0) {
            type = Sxsibios_h.SXSIBIOS_SASI;
        } else {
            return 0x60;
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) != 0x03) {
            // sxsi = sxsi_getptr(CPU_AL);
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x0f) >= Sxsi_h.SASIHDD_MAX) {
                return 0x60;
            }
            sxsi = Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) * 4) & 0xff);
            if (sxsi == 0) {
                return 0x60;
            }
            if (ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_CDROM && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
                return 0x60;
            }
            // XXX: WORKAROUND for Win9x boot menu & PC-98 HDD boot menu
            if (Bios.sxsi_workaround_bootwait > 0) {
                Bios.sxsi_workaround_bootwait--;
                if (ldu8(Keystat.keystat + KEYSTAT.ref + 0x1c) != Keystat_h.NKEYREF_NC || ldu8(Keystat.keystat + KEYSTAT.ref + 0x0f) != Keystat_h.NKEYREF_NC) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, -1);
                    if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) == 4) {
                        // sasibios_sense
                        st8(Keystat.keystat + KEYSTAT.ref + 0x1c, Keystat_h.NKEYREF_NC);
                        // keystat_keyup(0x1c);
                        Bios.sxsi_workaround_bootwait = 0;
                    }
                }
            }
        }
        return Fn.I_II(ld32(sasifunc + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) * 4)).call(type, sxsi);
    }

    public static void scsibios_set(int drv, int sectors, int surfaces, int cylinders, int size, int hwsec) {
        int scsiinf = 0;
        int inf = 0;
        scsiinf = Cpumem.mem + 0x00460 + (drv & 7) * 4;
        inf = 0;
        inf = cylinders & 0xfff;
        if (cylinders >= 0x1000) {
            inf = inf | 0x4000;
            surfaces = surfaces | cylinders >> 8 & 0xf0;
        }
        if (size == 512) {
            inf = inf | 0x1000;
        } else if (size == 1024) {
            inf = inf | 0x2000;
        }
        if (hwsec != 0) {
            inf = inf | 0x8000;
        }
        st8(scsiinf, sectors);
        st8(scsiinf + 1, surfaces);
        st8(scsiinf + 2, inf & 0xff);
        st8(scsiinf + 2 + 1, inf >> 8);
    }

    public static int scsibios_init(int type, int sxsi) {
        int i = 0;
        int bit = 0;
        st8(Cpumem.mem + Biosmem_h.MEMB_DISK_EQUIPS, 0);
        Libc.memset(Cpumem.mem + 0x00460, 0, 0x20);
        for (i = 0, bit = 1; i < 4; i = i + 1 & 0xff, bit = bit << 1 & 0xff) {
            sxsi = Sxsi.sxsi_getptr(0x20 + i & 0xff);
            if (sxsi != 0 && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_EQUIPS, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_EQUIPS) | bit);
                scsibios_set(i, ldu8(sxsi + _SXSIDEV.sectors), ldu8(sxsi + _SXSIDEV.surfaces), ldu16(sxsi + _SXSIDEV.cylinders), ldu16(sxsi + _SXSIDEV.size), 1 == 1 ? 1 : 0);
            }
        }
        return 0x00;
    }

    public static int scsibios_sense(int type, int sxsi) {
        int scsiinf = 0;
        scsiinf = Cpumem.mem + 0x00460 + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 7) * 4;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0x24) {
            scsibios_set(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), 1 == 0 ? 1 : 0);
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0x44) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, (ldu8(scsiinf + 3) & 0x80) != 0 ? 2 : 1);
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0x84) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l, ldu8(scsiinf));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h, ldu8(scsiinf + 1) & 0x0f);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(scsiinf + 2) + ((ldu8(scsiinf + 3) & 0xf) << 8));
            if ((ldu8(scsiinf + 3) & 0x40) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ((ldu8(scsiinf + 1) & 0xf0) << 8) & 0xffff);
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 256 << (ldu8(scsiinf + 3) >> 4 & 3));
        }
        return 0x00;
    }

    public static int scsibios_setsec(int type, int sxsi) {
        if (ldu16(sxsi + _SXSIDEV.size) != 128 << (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h) & 3)) {
            return 0x40;
        }
        return 0x00;
    }

    public static int scsibios_chginf(int type, int sxsi) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 0);
        return 0x00;
    }

    public static int scsibios_operate() {
        int sxsi = 0;
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SCSI) == 0) {
            return 0x60;
        }
        sxsi = Sxsi.sxsi_getptr(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
        if (sxsi == 0) {
            return 0x60;
        }
        return Fn.I_II(ld32(scsifunc + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) * 4)).call(Sxsibios_h.SXSIBIOS_SCSI, sxsi);
    }

    public static void reg_push(int r) {
        st16(r + REGBAK.ax, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.cx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.dx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.bx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.bp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.si, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.di, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        st16(r + REGBAK.es, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
        st16(r + REGBAK.ds, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
        st16(r + REGBAK.flag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w));
    }

    public static void reg_pop(int r) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.ax));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.cx));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.dx));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.bx));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.bp));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.si));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.di));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, ldu16(r + REGBAK.es));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, ldu16(r + REGBAK.ds));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(r + REGBAK.flag));
    }

    public static void reg_load(int seg, int off) {
        final int fp = enter(32);
        final int r = fp + 0;
        Cpumem.memr_reads(seg, off, r, B1BREG.SIZEOF);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, Cpumem.memr_read8(seg, off + 0x16));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_ax) | ldu8(r + B1BREG.r_ax + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_bx) | ldu8(r + B1BREG.r_bx + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_cx) | ldu8(r + B1BREG.r_cx + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_dx) | ldu8(r + B1BREG.r_dx + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_bp) | ldu8(r + B1BREG.r_bp + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, ldu8(r + B1BREG.r_es) | ldu8(r + B1BREG.r_es + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_di) | ldu8(r + B1BREG.r_di + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu8(r + B1BREG.r_si) | ldu8(r + B1BREG.r_si + 1) << 8);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, ldu8(r + B1BREG.r_ds) | ldu8(r + B1BREG.r_ds + 1) << 8);
        leave(fp + 32);
    }

    public static void reg_store(int seg, int off) {
        final int fp = enter(32);
        final int r = fp + 0;
        st8(r + B1BREG.r_ax, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_ax + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_bx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_bx + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_cx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_cx + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_dx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_dx + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_bp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_bp + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_es, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) & 0xff);
        st8(r + B1BREG.r_es + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg) >> 8);
        st8(r + B1BREG.r_di, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_di + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_si, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
        st8(r + B1BREG.r_si + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
        st8(r + B1BREG.r_ds, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6) & 0xff);
        st8(r + B1BREG.r_ds + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6) >> 8);
        Cpumem.memr_writes(seg, off, r, B1BREG.SIZEOF);
        Cpumem.memr_write8(seg, off + 0x16, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l));
        leave(fp + 32);
    }

    public static void np2sysp_sasi(int arg1, int arg2) {
        final int fp = enter(32);
        int seg = 0;
        int off = 0;
        final int regbak = fp + 0;
        int ret = 0;
        seg = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4);
        off = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        reg_push(regbak);
        reg_load(seg, off);
        ret = sasibios_operate();
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ret);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
        if (ret >= 0x20) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
        }
        reg_store(seg, off);
        reg_pop(regbak);
        leave(fp + 32);
    }

    public static void np2sysp_scsi(int arg1, int arg2) {
        final int fp = enter(32);
        int seg = 0;
        int off = 0;
        final int regbak = fp + 0;
        int ret = 0;
        seg = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4);
        off = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        reg_push(regbak);
        reg_load(seg, off);
        ret = scsibios_operate();
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ret);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
        if (ret >= 0x20) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
        }
        reg_store(seg, off);
        reg_pop(regbak);
        leave(fp + 32);
    }

    public static void np2sysp_scsidev(int arg1, int arg2) {
        final int fp = enter(32);
        int seg = 0;
        int off = 0;
        final int regbak = fp + 0;
        seg = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4);
        off = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        reg_push(regbak);
        reg_load(seg, off);
        Scsicmd.scsicmd_bios();
        reg_store(seg, off);
        reg_pop(regbak);
        leave(fp + 32);
    }
}
