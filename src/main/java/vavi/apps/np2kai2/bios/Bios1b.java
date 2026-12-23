// ported from np2kai: bios/bios1b.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.cbus.Ideio_h;
import vavi.apps.np2kai2.cbus.Scsicmd;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.fdd.Fdd_mtr;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Fdc;
import vavi.apps.np2kai2.io.Fdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.Anon_Bios1b;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.IDEIO;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDMTR;
import vavi.apps.np2kai2.struct._NFDINFO;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.fdinfo;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios1b.c
 */
@SuppressWarnings("unused")
public final class Bios1b {

    private Bios1b() {}

    public static final int CACHE_TABLES = 4;
    public static final int CACHE_BUFFER = 32768;
    public static final int FDCBIOS_NORESULT = 0;
    public static final int FDCBIOS_SUCCESS = 1;
    public static final int FDCBIOS_SEEKSUCCESS = 2;
    public static final int FDCBIOS_ERROR = 3;
    public static final int FDCBIOS_SEEKERROR = 4;
    public static final int FDCBIOS_READERROR = 5;
    public static final int FDCBIOS_WRITEERROR = 6;
    public static final int FDCBIOS_NONREADY = 7;
    public static final int FDCBIOS_WRITEPROTECT = 8;

    public static final int b0p = alloc(Anon_Bios1b.SIZEOF, 4);
    public static int bios0x1b_wait_int_timeout = 0;

    /**
     * ---- FDD
     */
    public static int setfdcmode(int drv, int type, int rpm) {
        if (drv >= 4) {
            return Common_h.FAILURE;
        }
        if (rpm != 0 && ldu8(Iocore.fdc + _FDC.support144) == 0) {
            return Common_h.FAILURE;
        }
        if (((ldu8(Iocore.fdc + _FDC.chgreg) ^ type) & 1) != 0) {
            return Common_h.FAILURE;
        }
        st8(Iocore.fdc + _FDC.chgreg, type);
        st8(Iocore.fdc + _FDC.rpm + drv, rpm);
        if ((type & 2) != 0) {
            st8(Iocore.fdc + _FDC.ctrlfd, Fddfile_h.DISKTYPE_2HD);
        } else {
            st8(Iocore.fdc + _FDC.ctrlfd, Fddfile_h.DISKTYPE_2DD);
        }
        return Common_h.SUCCESS;
    }

    public static void fddbios_equip(int type, int clear) {
        int diskequip = 0;
        diskequip = ldu16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP);
        if (clear != 0) {
            diskequip = diskequip & 0x0f00;
        }
        if ((type & 1) != 0) {
            diskequip = diskequip & 0xfff0;
            diskequip = diskequip | ldu8(Iocore.fdc + _FDC.equip) & 0x0f;
        } else {
            diskequip = diskequip & 0x0fff;
            diskequip = diskequip | (ldu8(Iocore.fdc + _FDC.equip) & 0x0f) << 12;
        }
        st16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP, diskequip);
    }

    public static void biosfd_setchrn() {
        st8(Iocore.fdc + _FDC.C, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        st8(Iocore.fdc + _FDC.H, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h));
        st8(Iocore.fdc + _FDC.R, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        st8(Iocore.fdc + _FDC.N, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h));
    }

    public static int biosfd_seek(int track, int ndensity) {
        if (ndensity != 0) {
            if (track < 42) {
                track = track << 1 & 0xff;
            } else {
                track = 42 * 2;
            }
        }
        st8(Iocore.fdc + _FDC.ncn, track);
        if (Fddfile.fdd_seek() != 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int fdfmt_biospara(int type, int rpm, int fmt) {
        int seg = 0;
        int off = 0;
        int n = 0;
        n = ldu8(Iocore.fdc + _FDC.N);
        if (n >= 4) {
            n = 3;
        }
        if ((type & 2) != 0) {
            seg = ldu16(Cpumem.mem + Biosmem_h.MEMW_F2HD_P_SEG);
            off = ldu16(Cpumem.mem + Biosmem_h.MEMW_F2HD_P_OFF);
        } else {
            seg = ldu16(Cpumem.mem + Biosmem_h.MEMW_F2DD_P_SEG);
            off = ldu16(Cpumem.mem + Biosmem_h.MEMW_F2DD_P_OFF);
        }
        if (rpm != 0) {
            off = 0x2361;
        }
        off += ldu8(Iocore.fdc + _FDC.us) * 2;
        off = Cpumem.memr_read16(seg, off);
        off += n * 8;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x40) == 0) {
            off += 4;
        }
        if (fmt != 0) {
            off += 2;
        }
        return Cpumem.memr_read16(seg, off);
    }

    public static void fdd_int(int result) {
        if (result == FDCBIOS_NORESULT) {
            return;
        }
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) {
        case 0x00:
        case 0x01:
        case 0x02:
        case 0x05:
        case 0x06:
        case 0x0a:
        case 0x0d:
            break;
        default:
            return;
        }
        // kaiD
        if (Fddfile.fdd_fdcresult() == (1 == 0 ? 1 : 0)) {
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
        }
        switch (result) {
        case FDCBIOS_SUCCESS:
            Fdc.fdcsend_success7();
            break;
        case FDCBIOS_SEEKSUCCESS:
        case FDCBIOS_SEEKERROR:
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) | Fdc_h.FDCRLT_SE);
            Fdc.fdc_interrupt();
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
            st8(Iocore.fdc + _FDC.status, Fdc_h.FDCSTAT_RQM);
            break;
        case FDCBIOS_READERROR:
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) | (Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_ND));
            Fdc.fdcsend_error7();
            break;
        case FDCBIOS_WRITEERROR:
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) | (Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_EN));
            Fdc.fdcsend_error7();
            break;
        case FDCBIOS_NONREADY:
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) | (Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_NR));
            Fdc.fdcsend_error7();
            break;
        case FDCBIOS_WRITEPROTECT:
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) | (Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_NW));
            Fdc.fdcsend_error7();
            break;
        default:
            return;
        }
        if ((ldu8(Iocore.fdc + _FDC.chgreg) & 1) != 0) {
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTL, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTL) & ~(0x01 << ldu8(Iocore.fdc + _FDC.us)));
        } else {
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) & ~(0x10 << ldu8(Iocore.fdc + _FDC.us)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, Bios_h.BIOSOFST_WAIT);
    }

    public static void b0patch() {
        if (ldu8(b0p + Anon_Bios1b.flg) == 0 || ldu16(b0p + Anon_Bios1b.cx) != ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) || ldu16(b0p + Anon_Bios1b.dx) != ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) {
            st8(b0p + Anon_Bios1b.flg, 1 == 1 ? 1 : 0);
            st32(b0p + Anon_Bios1b.pos, 0);
            st16(b0p + Anon_Bios1b.cx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            st16(b0p + Anon_Bios1b.dx, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        } else {
            if (ld32(b0p + Anon_Bios1b.pos) == 0) {
                int addr = 0;
                int size = 0;
                int cnt = 0;
                int c = 0;
                int cl = 0;
                int last = 0;
                addr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                cnt = 0;
                last = 0;
                while (size-- != 0) {
                    c = Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), addr++);
                    cl = 0;
                    do {
                        int now = c & 0x80;
                        c = c << 1 & 0xff;
                        st32(b0p + Anon_Bios1b.pos, ld32(b0p + Anon_Bios1b.pos) + 1);
                        if (now == last) {
                            cnt++;
                            if (Integer.compareUnsigned(cnt, 4) > 0) {
                                break;
                            }
                        } else {
                            cnt = 0;
                            last = now;
                        }
                        cl = cl + 1 & 0xff;
                    } while (cl < 8);
                    if (Integer.compareUnsigned(cnt, 4) > 0) {
                        break;
                    }
                }
            }
            if (ld32(b0p + Anon_Bios1b.pos) >>> 3 < ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) {
                int addr = 0;
                int c = 0;
                addr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + (ld32(b0p + Anon_Bios1b.pos) >>> 3);
                c = Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), addr);
                c = c ^ 1 << (ld32(b0p + Anon_Bios1b.pos) & 7);
                st32(b0p + Anon_Bios1b.pos, ld32(b0p + Anon_Bios1b.pos) + 1);
                Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), addr, c);
            }
        }
    }

    public static void b0clr() {
        st8(b0p + Anon_Bios1b.flg, 1 == 0 ? 1 : 0);
    }

    public static int fdd_operate(int type, int rpm, int ndensity) {
        final int fp = enter(16);
        int ret_ah = 0x60;
        int size = 0;
        int pos = 0;
        int accesssize = 0;
        int secsize = 0;
        int para = 0;
        int s = 0;
        final int ID = fp + 0;
        int hd = 0;
        int result = FDCBIOS_NORESULT;
        int addr = 0;
        int mtr_c = 0;
        int mtr_r = 0;
        int fmode = 0;
        mtr_c = ldu8(Iocore.fdc + _FDC.ncn);
        mtr_r = 0;
        // とりあえずBIOSの時は無視する
        st8(Iocore.fdc + _FDC.mf, 0xff);
        // NFD r1だけBIOS経由のコマンド値を参照する
        if (ldu8(Fddfile.fddfile + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 3) * _FDDFILE.SIZEOF + _FDDFILE.type) == Fddfile_h.DISKTYPE_NFD && ldu8(Fddfile.fddfile + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 3) * _FDDFILE.SIZEOF + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0) {
            Fddfile.fddbioscmd = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f;
        }
        // TRACE_("int 1Bh", CPU_AH);
        if (setfdcmode(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 3, type, rpm) != Common_h.SUCCESS) {
            leave(fp + 16);
            return 0x40;
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) != 0x0a) {
            st8(Iocore.fdc + _FDC.crcn, 0);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) != 0x03) {
            if ((type & 2) != 0) {
                if ((ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr) & Pic_h.PIC_INT42) != 0) {
                    leave(fp + 16);
                    return 0x40;
                }
            } else {
                if ((ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr) & Pic_h.PIC_INT41) != 0) {
                    leave(fp + 16);
                    return 0x40;
                }
            }
            if (ldu8(Iocore.fdc + _FDC.us) != (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x03)) {
                st8(Iocore.fdc + _FDC.us, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x03);
                st8(Iocore.fdc + _FDC.crcn, 0);
            }
            hd = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h) ^ ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) >> 2) & 1;
            if (ldu8(Iocore.fdc + _FDC.hd) != hd) {
                st8(Iocore.fdc + _FDC.hd, hd);
                st8(Iocore.fdc + _FDC.crcn, 0);
            }
            if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) == 0) {
                fdd_int(FDCBIOS_NONREADY);
                ret_ah = 0x60;
                if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & 0x8f40) == 0x8400) {
                    ret_ah = ret_ah | 8;
                    // 1MB/640KB両用ドライブ
                    if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x40) != 0 && ldu8(Iocore.fdc + _FDC.support144) != 0) {
                        ret_ah = ret_ah | 4;
                    }
                }
                leave(fp + 16);
                return ret_ah;
            }
        }
        // モード選択
        //  ver0.78
        fmode = (type & 1) != 0 ? Biosmem_h.MEMB_F2HD_MODE : Biosmem_h.MEMB_F2DD_MODE;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x80) == 0) {
            if ((ldu8(Cpumem.mem + fmode) & 0x10 << ldu8(Iocore.fdc + _FDC.us)) == 0) {
                ndensity = 1 == 1 ? 1 : 0;
            }
        }
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) {
        case 0x00:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                if (biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity) == Common_h.SUCCESS) {
                    result = FDCBIOS_SEEKSUCCESS;
                } else {
                    result = FDCBIOS_SEEKERROR;
                }
            }
            ret_ah = 0x00;
            break;
        case 0x01:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                if (biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity) == Common_h.SUCCESS) {
                    result = FDCBIOS_SEEKSUCCESS;
                } else {
                    ret_ah = 0xe0;
                    result = FDCBIOS_SEEKERROR;
                    break;
                }
            }
            biosfd_setchrn();
            para = fdfmt_biospara(type, rpm, 0);
            if (para == 0) {
                ret_ah = 0xd0;
                break;
            }
            if (ldu8(Iocore.fdc + _FDC.N) < 8) {
                secsize = 128 << ldu8(Iocore.fdc + _FDC.N) & 0xffff;
            } else {
                secsize = 128 << 8;
            }
            size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            while (size != 0) {
                // NFD r1以外は従来通りsecsize単位で処理する
                if (size > secsize) {
                    accesssize = secsize;
                } else {
                    accesssize = size;
                }
                if (Fddfile.fdd_read() != 0) {
                    break;
                }
                // NFD r1特殊読み込みだけ実転送長を使用する
                if (ldu8(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.type) == Fddfile_h.DISKTYPE_NFD && ldu8(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0) {
                    if (ld32(Iocore.fdc + _FDC.bufcnt) <= 0) {
                        break;
                    }
                    accesssize = ld32(Iocore.fdc + _FDC.bufcnt) < size ? ld32(Iocore.fdc + _FDC.bufcnt) & 0xffff : size;
                }
                size = size - accesssize & 0xffff;
                mtr_r += accesssize;
                if (first(ldu8(Iocore.fdc + _FDC.R), st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff)) == (para & 0xff) && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0 && ldu8(Iocore.fdc + _FDC.hd) == 0) {
                    st8(Iocore.fdc + _FDC.hd, 1);
                    st8(Iocore.fdc + _FDC.H, 1);
                    st8(Iocore.fdc + _FDC.R, 1);
                    if (biosfd_seek(ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), 0) != Common_h.SUCCESS) {
                        break;
                    }
                }
            }
            if (size == 0) {
                ret_ah = 0x00;
                result = FDCBIOS_SUCCESS;
            } else {
                ret_ah = 0xc0;
                result = FDCBIOS_READERROR;
            }
            break;
        case 0x03:
            fddbios_equip(type, 1 == 0 ? 1 : 0);
            ret_ah = 0x00;
            break;
        case 0x04:
            ret_ah = 0x00;
            if (Fddfile.fdd_diskprotect(ldu8(Iocore.fdc + _FDC.us)) != 0) {
                ret_ah = 0x10;
            }
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x80) != 0) {
                // 2HD
                ret_ah = ret_ah | 0x01;
            } else {
                // 2DD
                if ((ldu8(Cpumem.mem + fmode) & 0x01 << ldu8(Iocore.fdc + _FDC.us)) != 0) {
                    ret_ah = ret_ah | 0x01;
                }
                if ((ldu8(Cpumem.mem + fmode) & 0x10 << ldu8(Iocore.fdc + _FDC.us)) != 0) {
                    ret_ah = ret_ah | 0x04;
                }
            }
            if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & 0x8f40) == 0x8400) {
                ret_ah = ret_ah | 8;
                // 1MB/640KB両用ドライブ
                if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x40) != 0 && ldu8(Iocore.fdc + _FDC.support144) != 0) {
                    ret_ah = ret_ah | 4;
                }
            }
            break;
        case 0x05:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                if (biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity) == Common_h.SUCCESS) {
                    result = FDCBIOS_SEEKSUCCESS;
                } else {
                    ret_ah = 0xe0;
                    result = FDCBIOS_SEEKERROR;
                    break;
                }
            }
            biosfd_setchrn();
            para = fdfmt_biospara(type, rpm, 0);
            if (para == 0) {
                ret_ah = 0xd0;
                break;
            }
            if (Fddfile.fdd_diskprotect(ldu8(Iocore.fdc + _FDC.us)) != 0) {
                ret_ah = 0x70;
                result = FDCBIOS_WRITEPROTECT;
                break;
            }
            if (ldu8(Iocore.fdc + _FDC.N) < 8) {
                secsize = 128 << ldu8(Iocore.fdc + _FDC.N) & 0xffff;
            } else {
                secsize = 128 << 8;
            }
            size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if ((addr & 0xffff) > (addr + size - 1 & 0xffff)) {
                ret_ah = 0x20;
                result = FDCBIOS_WRITEERROR;
                break;
            }
            while (size != 0) {
                if (size > secsize) {
                    accesssize = secsize;
                } else {
                    accesssize = size;
                }
                Cpumem.meml_reads(addr, Iocore.fdc + _FDC.buf, accesssize);
                if (Fddfile.fdd_write() != 0) {
                    break;
                }
                addr += accesssize;
                size = size - accesssize & 0xffff;
                mtr_r += accesssize;
                if (first(ldu8(Iocore.fdc + _FDC.R), st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff)) == (para & 0xff) && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0 && ldu8(Iocore.fdc + _FDC.hd) == 0) {
                    st8(Iocore.fdc + _FDC.hd, 1);
                    st8(Iocore.fdc + _FDC.H, 1);
                    st8(Iocore.fdc + _FDC.R, 1);
                    if (biosfd_seek(ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), 0) != Common_h.SUCCESS) {
                        break;
                    }
                }
            }
            if (size == 0) {
                ret_ah = 0x00;
                result = FDCBIOS_SUCCESS;
            } else {
                ret_ah = Fddfile.fddlasterror;
                // 0xc0
                result = FDCBIOS_WRITEERROR;
            }
            break;
        case 0x02:
        case 0x06:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                if (biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity) == Common_h.SUCCESS) {
                    result = FDCBIOS_SEEKSUCCESS;
                } else {
                    ret_ah = 0xe0;
                    result = FDCBIOS_SEEKERROR;
                    break;
                }
            }
            biosfd_setchrn();
            para = fdfmt_biospara(type, rpm, 0);
            if (para == 0) {
                ret_ah = 0xd0;
                break;
            }
            if (ldu8(Iocore.fdc + _FDC.N) < 8) {
                secsize = 128 << ldu8(Iocore.fdc + _FDC.N) & 0xffff;
            } else {
                secsize = 128 << 8;
            }
            size = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if ((addr & 0xffff) > (addr + size - 1 & 0xffff)) {
                ret_ah = 0x20;
                result = FDCBIOS_READERROR;
                break;
            }
            while (size != 0) {
                // D88/XDF/DCP/VFDD等は従来通りsecsize単位で処理する
                if (size > secsize) {
                    accesssize = secsize;
                } else {
                    accesssize = size;
                }
                if (Fddfile.fdd_read() != 0) {
                    break;
                }
                if (ldu8(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.type) == Fddfile_h.DISKTYPE_NFD && ldu8(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0) {
                    if (ld32(Iocore.fdc + _FDC.bufcnt) <= 0) {
                        break;
                    }
                    accesssize = ld32(Iocore.fdc + _FDC.bufcnt) < size ? ld32(Iocore.fdc + _FDC.bufcnt) & 0xffff : size;
                }
                Cpumem.meml_writes(addr, Iocore.fdc + _FDC.buf, accesssize);
                addr += accesssize;
                size = size - accesssize & 0xffff;
                mtr_r += accesssize;
                if (first(ldu8(Iocore.fdc + _FDC.R), st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff)) == (para & 0xff)) {
                    if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0 && ldu8(Iocore.fdc + _FDC.hd) == 0) {
                        st8(Iocore.fdc + _FDC.hd, 1);
                        st8(Iocore.fdc + _FDC.H, 1);
                        st8(Iocore.fdc + _FDC.R, 1);
                        if (biosfd_seek(ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), 0) != Common_h.SUCCESS) {
                            break;
                        }
                    } else {
                        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.C) + 1 & 0xff);
                        st8(Iocore.fdc + _FDC.R, 1);
                        break;
                    }
                }
            }
            if (size == 0) {
                ret_ah = Fddfile.fddlasterror;
                // 0x00;
                result = FDCBIOS_SUCCESS;
                if (ret_ah == 0xb0) {
                    b0patch();
                } else {
                    b0clr();
                }
            } else if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) == 0x02) {
                // ARS対策…
                ret_ah = 0x00;
                result = FDCBIOS_READERROR;
            } else {
                ret_ah = Fddfile.fddlasterror;
                // 0xc0;
                result = FDCBIOS_READERROR;
            }
            break;
        case 0x07:
            biosfd_seek(0, 0);
            ret_ah = 0x00;
            result = FDCBIOS_SEEKSUCCESS;
            break;
        case 0x09:
            break;
        case 0x0a:
            st8(Iocore.fdc + _FDC.mf, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x40);
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                if (biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity) == Common_h.SUCCESS) {
                    result = FDCBIOS_SEEKSUCCESS;
                } else {
                    ret_ah = 0xe0;
                    result = FDCBIOS_SEEKERROR;
                    break;
                }
            }
            if (Fddfile.fdd_readid() != 0) {
                ret_ah = Fddfile.fddlasterror;
                // 0xa0;
                break;
            }
            if (ldu8(Iocore.fdc + _FDC.N) < 8) {
                mtr_r += 128 << ldu8(Iocore.fdc + _FDC.N);
            } else {
                mtr_r += 128 << 8;
            }
            ret_ah = 0x00;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l, ldu8(Iocore.fdc + _FDC.C));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h, ldu8(Iocore.fdc + _FDC.H));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l, ldu8(Iocore.fdc + _FDC.R));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h, ldu8(Iocore.fdc + _FDC.N));
            result = FDCBIOS_SUCCESS;
            break;
        case 0x0c:
            break;
        case 0x0d:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) != 0) {
                biosfd_seek(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l), ndensity);
            }
            if (Fddfile.fdd_diskprotect(ldu8(Iocore.fdc + _FDC.us)) != 0) {
                ret_ah = 0x70;
                break;
            }
            st8(Iocore.fdc + _FDC.d, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            st8(Iocore.fdc + _FDC.N, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h));
            para = fdfmt_biospara(type, rpm, 1);
            if (para == 0) {
                ret_ah = 0xd0;
                break;
            }
            st8(Iocore.fdc + _FDC.sc, para & 0xff);
            Fddfile.fdd_formatinit();
            pos = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            for (s = 0; s < ldu8(Iocore.fdc + _FDC.sc); s = s + 1 & 0xff) {
                Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), pos, ID, 4);
                Fddfile.fdd_formating(ID);
                pos = pos + 4 & 0xffff;
                if (ldu8(ID + 3) < 8) {
                    mtr_r += 128 << ldu8(ID + 3);
                } else {
                    mtr_r += 128 << 8;
                }
            }
            ret_ah = 0x00;
            break;
        case 0x0e:
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) != 0) {
                // 密度設定
                st8(Cpumem.mem + fmode, ldu8(Cpumem.mem + fmode) & 0x0f);
                st8(Cpumem.mem + fmode, ldu8(Cpumem.mem + fmode) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f) << 4);
            } else {
                // 面設定
                st8(Cpumem.mem + fmode, ldu8(Cpumem.mem + fmode) & 0xf0);
                st8(Cpumem.mem + fmode, ldu8(Cpumem.mem + fmode) | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x0f);
            }
            ret_ah = 0x00;
            break;
        }
        fdd_int(result);
        if (mtr_c != ldu8(Iocore.fdc + _FDC.ncn)) {
            Fdd_mtr.fddmtr_seek(ldu8(Iocore.fdc + _FDC.us), mtr_c, mtr_r);
        }
        leave(fp + 16);
        return ret_ah;
    }

    /**
     * -------------------------------------------------------------------- BIOS
     */
    public static int boot_fd1(int type, int rpm) {
        int remain = 0;
        int size = 0;
        int pos = 0;
        int bootseg = 0;
        if (setfdcmode(ldu8(Iocore.fdc + _FDC.us), type, rpm) != Common_h.SUCCESS) {
            return 0;
        }
        if (biosfd_seek(0, 0) != Common_h.SUCCESS) {
            return 0;
        }
        st8(Iocore.fdc + _FDC.hd, 0);
        st8(Iocore.fdc + _FDC.mf, 0x40);
        // とりあえず MFMモードでリード
        if (Fddfile.fdd_readid() != 0) {
            st8(Iocore.fdc + _FDC.mf, 0x00);
            // FMモードでリトライ
            if (Fddfile.fdd_readid() != 0) {
                return 0;
            }
        }
        remain = 0x400;
        pos = 0x1fc00;
        if (ldu8(Iocore.fdc + _FDC.N) == 0 || ldu8(Iocore.fdc + _FDC.mf) == 0 || rpm != 0) {
            pos = 0x1fe00;
            remain = 0x200;
        }
        st8(Iocore.fdc + _FDC.R, 1);
        bootseg = pos >>> 4 & 0xffff;
        while (remain != 0) {
            if (Fddfile.fdd_read() != 0) {
                return 0;
            }
            if (ldu8(Iocore.fdc + _FDC.N) < 3) {
                size = 128 << ldu8(Iocore.fdc + _FDC.N);
            } else {
                size = 128 << 3;
            }
            if (Integer.compareUnsigned(remain, size) < 0) {
                Libc.memcpy(Cpumem.mem + pos, Iocore.fdc + _FDC.buf, remain);
                break;
            } else {
                Libc.memcpy(Cpumem.mem + pos, Iocore.fdc + _FDC.buf, size);
                pos += size;
                remain -= size;
                st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff);
            }
        }
        return bootseg;
    }

    public static int boot_fd(int drv, int type) {
        int bootseg = 0;
        if (drv >= 4) {
            return 0;
        }
        st8(Iocore.fdc + _FDC.us, drv);
        if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) == 0) {
            return 0;
        }
        // 2HD
        if ((type & 1) != 0) {
            st8(Iocore.fdc + _FDC.chgreg, ldu8(Iocore.fdc + _FDC.chgreg) | 0x01);
            // 1.25MB
            bootseg = boot_fd1(3, 0);
            if (bootseg != 0) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_BOOT, 0x90 + drv & 0xff);
                fddbios_equip(3, 1 == 1 ? 1 : 0);
                return bootseg;
            }
            // 1.44MB
            bootseg = boot_fd1(3, 1);
            if (bootseg != 0) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_BOOT, 0x30 + drv & 0xff);
                fddbios_equip(3, 1 == 1 ? 1 : 0);
                return bootseg;
            }
        }
        if ((type & 2) != 0) {
            st8(Iocore.fdc + _FDC.chgreg, ldu8(Iocore.fdc + _FDC.chgreg) & ~0x01);
            // 2DD
            bootseg = boot_fd1(0, 0);
            if (bootseg != 0) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_BOOT, 0x70 + drv & 0xff);
                fddbios_equip(0, 1 == 1 ? 1 : 0);
                return bootseg;
            }
        }
        st8(Iocore.fdc + _FDC.chgreg, ldu8(Iocore.fdc + _FDC.chgreg) | 0x01);
        return 0;
    }

    public static int boot_hd(int drv) {
        int ret = 0;
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            ret = Sxsi.sxsi_read(((drv & 0xf0) == 0x80 ? 0x80 | ld32(Bios.sxsi_unittbl + (drv & 0x3) * 4) : drv) & 0xff, 0L, Cpumem.mem + 0x1fc00, 0x400);
        } else {
            ret = Sxsi.sxsi_read(drv, 0L, Cpumem.mem + 0x1fc00, 0x400);
        }
        if (ret < 0x20) {
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_BOOT, drv);
            return 0x1fc0;
        }
        return 0;
    }

    public static int boot_cd(int drv) {
        final int fp = enter(1024);
        int ret = 0;
        final int buf = fp + 0;
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            ret = Sxsi.sxsi_read(((drv & 0xf0) == 0x80 ? 0x80 | ld32(Bios.sxsi_unittbl + (drv & 0x3) * 4) : drv) & 0xff, 0L, buf, 1024);
        } else {
            ret = Sxsi.sxsi_read(drv, 0L, buf, 1024);
        }
        if (ldu8(buf + 1022) != 0x55 || ldu8(buf + 1023) != 0xAA) {
            // ブータブルではない
            leave(fp + 1024);
            return 0;
        }
        Libc.memcpy(Cpumem.mem + 0x1fc00, buf, 1024);
        if (ret < 0x20) {
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_BOOT, drv);
            leave(fp + 1024);
            return 0x1fc0;
        }
        leave(fp + 1024);
        return 0;
    }

    public static int bootstrapload() {
        int i = 0;
        int bootseg = 0;
        // fdmode = 0;
        bootseg = 0;
        // 猫エミュレーションBIOSはAH=0,AL=0でやってくる
        // そうでないなら別の場所からジャンプで来ているのでAH, ALの値に基づいてブート
        if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) != 0) {
            // AL -> AHで探す
            int ii = 0;
            int regAL = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            int regAH = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h);
            int fdsearch = 0;
            for (ii = regAL; ii <= regAH; ii++) {
                // FDD
                if (0x01 <= ii && ii <= 0x04 && fdsearch == 0) {
                    for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                        if (Fddfile.fdd_diskready(i) != 0) {
                            bootseg = boot_fd(i, 3);
                            if (bootseg != 0) {
                                return bootseg;
                            }
                        }
                    }
                    fdsearch = 1;
                }
                // HDD#1
                if (ii == 0x0A) {
                    if (ldu8(Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl) & 0xff) + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD) {
                        bootseg = boot_hd(0x80);
                        if (bootseg != 0) {
                            return bootseg;
                        }
                    }
                }
                // HDD#2
                if (ii == 0x0B) {
                    if (ldu8(Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl) & 0xff) + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD) {
                        bootseg = boot_hd(0x81);
                        if (bootseg != 0) {
                            return bootseg;
                        }
                    }
                }
                // SCSI
                if (ii == 0x0C) {
                    for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                        bootseg = boot_hd(0xa0 + i & 0xff);
                    }
                    if (bootseg != 0) {
                        return bootseg;
                    }
                }
            }
        }
        switch (ldu8(Cpumem.mem + Biosmem_h.MEMB_MSW5) & 0xf0) {
            // うぐぅ…本当はALレジスタの値から
        case 0x00:
            break;
        case 0x20:
            for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                if (Fddfile.fdd_diskready(i) != 0) {
                    bootseg = boot_fd(i, 2);
                }
            }
            break;
        case 0x40:
            for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                if (Fddfile.fdd_diskready(i) != 0) {
                    bootseg = boot_fd(i, 1);
                }
            }
            break;
        case 0x60:
            break;
        case 0xa0:
            bootseg = boot_hd(0x80);
            break;
        case 0xb0:
            bootseg = boot_hd(0x81);
            break;
        case 0xc0:
            for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                bootseg = boot_hd(0xa0 + i & 0xff);
            }
            break;
        default:
            return 0;
        }
        for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
            if (Fddfile.fdd_diskready(i) != 0) {
                bootseg = boot_fd(i, 3);
            }
        }
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                if (ldu8(Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + i * 4) & 0xff) + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_CDROM && (ldu8(Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + i * 4) & 0xff) + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                    bootseg = boot_cd(0x80 + i & 0xff);
                    // MEMW_DISK_EQUIPにブート対象のCD-ROMを含める
                    if (bootseg != 0) {
                        int diskequip = 0;
                        diskequip = ldu16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP);
                        diskequip = (diskequip | 0x0100 << i) & 0xffff;
                        st16(Cpumem.mem + Biosmem_h.MEMW_DISK_EQUIP, diskequip);
                    }
                }
            }
            for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
                if (ldu8(Sxsi.sxsi_getptr(ld32(Bios.sxsi_unittbl + i * 4) & 0xff) + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD) {
                    bootseg = boot_hd(0x80 + i & 0xff);
                }
            }
        } else if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_SASI) != 0) {
            for (i = 0; i < 2 && bootseg == 0; i = i + 1 & 0xff) {
                bootseg = boot_hd(0x80 + i & 0xff);
            }
        }
        for (i = 0; i < 4 && bootseg == 0; i = i + 1 & 0xff) {
            bootseg = boot_hd(0xa0 + i & 0xff);
        }
        return bootseg;
    }

    public static void bios0x1b() {
        int ret_ah = 0;
        int flag = 0;
        int devtype = 0;
        int useidebios = ldu8(Ideio.ideio + IDEIO.bios) == Ideio_h.IDETC_BIOS ? 1 : 0;
        devtype = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0xf0;
        // bypass to disk bios
        if (devtype != 0x20 && devtype != 0xa0 && devtype != 0xc0 && (useidebios != 0 || devtype != 0x80 && devtype != 0x00)) {
            int seg = 0;
            int sp = 0;
            seg = ldu8(Cpumem.mem + (Biosmem_h.MEMX_DISK_XROM + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) >> 4)));
            if (seg != 0) {
                sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 2, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 4, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 6, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 8, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                // +a
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 10, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                // +8
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 12, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                // +6
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 14, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                // +4
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 16, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                // +2
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), sp - 18, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                // +0
                sp -= 18;
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, sp & 0xffff);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, sp & 0xffff);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, 0x0000);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 0x04B0);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, seg << 8);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, seg << 8);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, 0x18);
                return;
            }
        }
        if (devtype == 0xc0) {
            Scsicmd.scsicmd_bios();
            return;
        }
        switch (devtype) {
        case 0x90:
            ret_ah = fdd_operate(3, 0, 1 == 0 ? 1 : 0);
            break;
        case 0x30:
        case 0xb0:
            ret_ah = fdd_operate(3, 1, 1 == 0 ? 1 : 0);
            break;
        case 0x10:
            ret_ah = fdd_operate(1, 0, 1 == 0 ? 1 : 0);
            break;
        case 0x70:
            ret_ah = fdd_operate(0, 0, 1 == 0 ? 1 : 0);
            break;
        case 0xf0:
            ret_ah = fdd_operate(2, 0, 1 == 0 ? 1 : 0);
            break;
        case 0x50:
            ret_ah = fdd_operate(0, 0, 1 == 1 ? 1 : 0);
            break;
        case 0x00:
        case 0x80:
            ret_ah = Sxsibios.sasibios_operate();
            break;
        case 0x20:
        case 0xa0:
            ret_ah = Sxsibios.scsibios_operate();
            break;
        default:
            ret_ah = 0x40;
            break;
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ret_ah);
        flag = Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4) & 0xfe;
        if (ret_ah >= 0x20) {
            flag = flag + 1 & 0xff;
        }
        Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4, flag);
    }

    public static int bios0x1b_wait() {
        int addr = 0;
        int bit = 0;
        // np21w ver0.86 rev51 Win3.1用 暫定無限ループ回避
        if (ld32(Fdd_mtr.fddmtr + _FDDMTR.busy) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, -1);
        } else {
            if ((ldu8(Iocore.fdc + _FDC.chgreg) & 1) != 0) {
                addr = Biosmem_h.MEMB_DISK_INTL;
                bit = 0x01;
            } else {
                addr = Biosmem_h.MEMB_DISK_INTH;
                bit = 0x10;
            }
            bit = bit << ldu8(Iocore.fdc + _FDC.us) & 0xff;
            if ((ldu8(Cpumem.mem + addr) & bit) != 0 || Integer.compareUnsigned(bios0x1b_wait_int_timeout, ld32(Pccore.pccore + PCCORE.realclock) * 3) > 0) {
                st8(Cpumem.mem + addr, ldu8(Cpumem.mem + addr) & ~bit);
                bios0x1b_wait_int_timeout = 0;
                return 0;
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 1000);
                // np21w ver0.86 rev51 Win3.1用 暫定無限ループ回避
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                    bios0x1b_wait_int_timeout += 1000;
                }
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
        return 1;
    }
}
