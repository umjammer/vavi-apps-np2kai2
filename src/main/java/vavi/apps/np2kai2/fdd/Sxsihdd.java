// ported from np2kai: fdd/sxsihdd.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.HDIHDR;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NHDHDR;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.SASIHDD;
import vavi.apps.np2kai2.struct.SLHHDR;
import vavi.apps.np2kai2.struct.THDHDR;
import vavi.apps.np2kai2.struct.VHDHDR;
import vavi.apps.np2kai2.struct.VPCVHDFOOTER;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsihdd.c
 */
@SuppressWarnings("unused")
public final class Sxsihdd {

    private Sxsihdd() {}

    public static final int sig_vhd = alloc(8, 4);
    public static final int sig_nhd = alloc(15, 4);
    public static final int sig_slh = alloc(5, 4);
    public static final int sasihdd = alloc(7 * SASIHDD.SIZEOF, 4);

    public static final int fp_hdd_close = fn((Fn.V_I) Sxsihdd::hdd_close);
    public static final int fp_hdd_format = fn((Fn.I_IJ) Sxsihdd::hdd_format);
    public static final int fp_hdd_read = fn((Fn.I_IJII) Sxsihdd::hdd_read);
    public static final int fp_hdd_reopen = fn((Fn.I_I) Sxsihdd::hdd_reopen);
    public static final int fp_hdd_write = fn((Fn.I_IJII) Sxsihdd::hdd_write);

    /** initial values of the static data */
    public static void init_() {
        stz(sig_vhd, "VHD1.00");
        stz(sig_nhd, "T98HDDIMAGE.R0");
        stz(sig_slh, "HDIM");
        st8(sasihdd + SASIHDD.sectors, 33);
        st8(sasihdd + SASIHDD.surfaces, 4);
        st16(sasihdd + SASIHDD.cylinders, 153);
        st8(sasihdd + 1 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 1 * SASIHDD.SIZEOF + SASIHDD.surfaces, 4);
        st16(sasihdd + 1 * SASIHDD.SIZEOF + SASIHDD.cylinders, 310);
        st8(sasihdd + 2 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 2 * SASIHDD.SIZEOF + SASIHDD.surfaces, 6);
        st16(sasihdd + 2 * SASIHDD.SIZEOF + SASIHDD.cylinders, 310);
        st8(sasihdd + 3 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 3 * SASIHDD.SIZEOF + SASIHDD.surfaces, 8);
        st16(sasihdd + 3 * SASIHDD.SIZEOF + SASIHDD.cylinders, 310);
        st8(sasihdd + 4 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 4 * SASIHDD.SIZEOF + SASIHDD.surfaces, 4);
        st16(sasihdd + 4 * SASIHDD.SIZEOF + SASIHDD.cylinders, 615);
        st8(sasihdd + 5 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 5 * SASIHDD.SIZEOF + SASIHDD.surfaces, 6);
        st16(sasihdd + 5 * SASIHDD.SIZEOF + SASIHDD.cylinders, 615);
        st8(sasihdd + 6 * SASIHDD.SIZEOF + SASIHDD.sectors, 33);
        st8(sasihdd + 6 * SASIHDD.SIZEOF + SASIHDD.surfaces, 8);
        st16(sasihdd + 6 * SASIHDD.SIZEOF + SASIHDD.cylinders, 615);
    }

    public static int hdd_reopen(int sxsi) {
        int fh = 0;
        fh = Dosio.file_open(sxsi + _SXSIDEV.fname);
        if (fh != 0) {
            st32(sxsi + _SXSIDEV.hdl, fh);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static int hdd_read(int sxsi, long pos, int buf, int size) {
        int fh = 0;
        long r = 0;
        int rsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size) + (ld32(sxsi + _SXSIDEV.headersize) & 0xffffffffL);
        fh = ld32(sxsi + _SXSIDEV.hdl);
        r = Dosio.file_seek(fh, pos, 0);
        if (pos != r) {
            return 0xd0;
        }
        while (size != 0) {
            rsize = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, buf, rsize) != rsize) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
        }
        return 0x00;
    }

    public static int hdd_write(int sxsi, long pos, int buf, int size) {
        int fh = 0;
        long r = 0;
        int wsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size) + (ld32(sxsi + _SXSIDEV.headersize) & 0xffffffffL);
        fh = ld32(sxsi + _SXSIDEV.hdl);
        r = Dosio.file_seek(fh, pos, 0);
        if (pos != r) {
            return 0xd0;
        }
        while (size != 0) {
            wsize = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - wsize);
            if (Dosio.file_write(fh, buf, wsize) != wsize) {
                return 0x70;
            }
            buf += wsize;
            size -= wsize;
        }
        return 0x00;
    }

    public static int hdd_format(int sxsi, long pos) {
        final int fp = enter(256);
        int fh = 0;
        long r = 0;
        int i = 0;
        final int work = fp + 0;
        int size = 0;
        int wsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            leave(fp + 256);
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            leave(fp + 256);
            return 0x40;
        }
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size) + (ld32(sxsi + _SXSIDEV.headersize) & 0xffffffffL);
        fh = ld32(sxsi + _SXSIDEV.hdl);
        r = Dosio.file_seek(fh, pos, 0);
        if (pos != r) {
            leave(fp + 256);
            return 0xd0;
        }
        Libc.memset(work, 0xe5, 256);
        for (i = 0; i < ldu8(sxsi + _SXSIDEV.sectors); i = i + 1 & 0xffff) {
            size = ldu16(sxsi + _SXSIDEV.size);
            while (size != 0) {
                wsize = Integer.compareUnsigned(size, 256) < 0 ? size : 256;
                size -= wsize;
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - wsize);
                if (Dosio.file_write(fh, work, wsize) != wsize) {
                    leave(fp + 256);
                    return 0x70;
                }
            }
        }
        leave(fp + 256);
        return 0x00;
    }

    public static void hdd_close(int sxsi) {
        Dosio.file_close(ld32(sxsi + _SXSIDEV.hdl));
    }

    /**
     * SASI規格HDDかチェック
     */
    public static int gethddtype(int sxsi) {
        int sasi = 0;
        int i = 0;
        if (ldu16(sxsi + _SXSIDEV.size) == 256) {
            sasi = sasihdd;
            for (i = 0; Integer.compareUnsigned(i, 7 * SASIHDD.SIZEOF / SASIHDD.SIZEOF) < 0; i++, sasi += SASIHDD.SIZEOF) {
                if (ldu8(sxsi + _SXSIDEV.sectors) == ldu8(sasi + SASIHDD.sectors) && ldu8(sxsi + _SXSIDEV.surfaces) == ldu8(sasi + SASIHDD.surfaces) && ldu16(sxsi + _SXSIDEV.cylinders) == ldu16(sasi + SASIHDD.cylinders)) {
                    return i & 0xff;
                }
            }
        }
        return Sxsihdd_h.SXSIMEDIA_INVSASI + 7;
    }

    public static int sxsihdd_open(int sxsi, int fname) {
        final int fp = enter(864);
        int fh = 0;
        int ext = 0;
        int iftype = 0;
        long totals = 0;
        int headersize = 0;
        int surfaces = 0;
        int cylinders = 0;
        int sectors = 0;
        int size = 0;
        L2: {
            L1: {
                fh = Dosio.file_open(fname);
                if (fh == 0) {
                    break L2;
                }
                ext = Dosio.file_getext(fname);
                iftype = ldu8(sxsi + _SXSIDEV.drv) & Sxsi_h.SXSIDRV_IFMASK;
                if (iftype == Sxsi_h.SXSIDRV_SASI && Milstr.milutf8_cmp(ext, Strres.str_thd) == 0) {
                    final int thd = fp + 0;
                    // T98 HDD (IDE)
                    if (Dosio.file_read(fh, thd, THDHDR.SIZEOF) != THDHDR.SIZEOF) {
                        break L1;
                    }
                    headersize = 256;
                    surfaces = 8;
                    cylinders = ldu8(thd + THDHDR.cylinders) | ldu8(thd + THDHDR.cylinders + 1) << 8;
                    sectors = 33;
                    size = 256;
                    totals = (cylinders & 0xffffffffL) * (sectors & 0xffffffffL) * (surfaces & 0xffffffffL);
                } else if ((iftype == Sxsi_h.SXSIDRV_SASI || iftype == Sxsi_h.SXSIDRV_SCSI) && Milstr.milutf8_cmp(ext, Strres.str_nhd) == 0) {
                    final int nhd = fp + 4;
                    // T98Next HDD (IDE)
                    if (Dosio.file_read(fh, nhd, NHDHDR.SIZEOF) != NHDHDR.SIZEOF || Libc.memcmp(nhd + NHDHDR.sig, sig_nhd, 15) != 0) {
                        break L1;
                    }
                    headersize = ldu8(nhd + NHDHDR.headersize) | ldu8(nhd + NHDHDR.headersize + 1) << 8 | ldu8(nhd + NHDHDR.headersize + 2) << 16 | ldu8(nhd + NHDHDR.headersize + 3) << 24;
                    surfaces = ldu8(nhd + NHDHDR.surfaces) | ldu8(nhd + NHDHDR.surfaces + 1) << 8;
                    cylinders = ldu8(nhd + NHDHDR.cylinders) | ldu8(nhd + NHDHDR.cylinders + 1) << 8 | ldu8(nhd + NHDHDR.cylinders + 2) << 16 | ldu8(nhd + NHDHDR.cylinders + 3) << 24;
                    sectors = ldu8(nhd + NHDHDR.sectors) | ldu8(nhd + NHDHDR.sectors + 1) << 8;
                    size = ldu8(nhd + NHDHDR.sectorsize) | ldu8(nhd + NHDHDR.sectorsize + 1) << 8;
                    totals = (cylinders & 0xffffffffL) * (sectors & 0xffffffffL) * (surfaces & 0xffffffffL);
                } else if ((iftype == Sxsi_h.SXSIDRV_SASI || iftype == Sxsi_h.SXSIDRV_SCSI) && Milstr.milutf8_cmp(ext, Strres.str_hdi) == 0) {
                    final int hdi = fp + 516;
                    // ANEX86 HDD (SASI) thanx Mamiya
                    if (Dosio.file_read(fh, hdi, HDIHDR.SIZEOF) != HDIHDR.SIZEOF) {
                        break L1;
                    }
                    headersize = ldu8(hdi + HDIHDR.headersize) | ldu8(hdi + HDIHDR.headersize + 1) << 8 | ldu8(hdi + HDIHDR.headersize + 2) << 16 | ldu8(hdi + HDIHDR.headersize + 3) << 24;
                    surfaces = ldu8(hdi + HDIHDR.surfaces) | ldu8(hdi + HDIHDR.surfaces + 1) << 8 | ldu8(hdi + HDIHDR.surfaces + 2) << 16 | ldu8(hdi + HDIHDR.surfaces + 3) << 24;
                    cylinders = ldu8(hdi + HDIHDR.cylinders) | ldu8(hdi + HDIHDR.cylinders + 1) << 8 | ldu8(hdi + HDIHDR.cylinders + 2) << 16 | ldu8(hdi + HDIHDR.cylinders + 3) << 24;
                    sectors = ldu8(hdi + HDIHDR.sectors) | ldu8(hdi + HDIHDR.sectors + 1) << 8 | ldu8(hdi + HDIHDR.sectors + 2) << 16 | ldu8(hdi + HDIHDR.sectors + 3) << 24;
                    size = ldu8(hdi + HDIHDR.sectorsize) | ldu8(hdi + HDIHDR.sectorsize + 1) << 8 | ldu8(hdi + HDIHDR.sectorsize + 2) << 16 | ldu8(hdi + HDIHDR.sectorsize + 3) << 24;
                    totals = (cylinders & 0xffffffffL) * (sectors & 0xffffffffL) * (surfaces & 0xffffffffL);
                } else if (iftype == Sxsi_h.SXSIDRV_SCSI && Milstr.milutf8_cmp(ext, Strres.str_hdd) == 0) {
                    final int vhd = fp + 548;
                    // Virtual98 HDD (SCSI)
                    if (Dosio.file_read(fh, vhd, VHDHDR.SIZEOF) != VHDHDR.SIZEOF || Libc.memcmp(vhd + VHDHDR.sig, sig_vhd, 5) != 0) {
                        break L1;
                    }
                    headersize = VHDHDR.SIZEOF;
                    surfaces = ldu8(vhd + VHDHDR.surfaces);
                    cylinders = ldu8(vhd + VHDHDR.cylinders) | ldu8(vhd + VHDHDR.cylinders + 1) << 8;
                    sectors = ldu8(vhd + VHDHDR.sectors);
                    size = ldu8(vhd + VHDHDR.sectorsize) | ldu8(vhd + VHDHDR.sectorsize + 1) << 8;
                    totals = (long) (ldu8(vhd + VHDHDR.totals) | ldu8(vhd + VHDHDR.totals + 1) << 8 | ldu8(vhd + VHDHDR.totals + 2) << 16 | ldu8(vhd + VHDHDR.totals + 3) << 24);
                } else if (iftype == Sxsi_h.SXSIDRV_SCSI && Milstr.milutf8_cmp(ext, Strres.str_hdn) == 0) {
                    // RaSCSI flat disk image for NEC PC-9801-55
                    long fsize = Dosio.file_getsize(fh);
                    headersize = 0;
                    size = 512;
                    surfaces = 8;
                    if (ldu8(Pccore.np2cfg + NP2CFG.rascsi92) != 0) {
                        sectors = 32;
                    } else {
                        sectors = 25;
                    }
                    cylinders = (int) (fsize / ((sectors & 0xffffffffL) * (surfaces & 0xffffffffL) * (size & 0xffffffffL)));
                    totals = fsize / (size & 0xffffffffL);
                } else if (iftype == Sxsi_h.SXSIDRV_SCSI && Milstr.milutf8_cmp(ext, Strres.str_hds) == 0) {
                    // RaSCSI flat disk image
                    long fsize = Dosio.file_getsize(fh);
                    headersize = 0;
                    size = 512;
                    surfaces = 8;
                    sectors = 32;
                    cylinders = (int) (fsize / ((sectors & 0xffffffffL) * (surfaces & 0xffffffffL) * (size & 0xffffffffL)));
                    totals = fsize / (size & 0xffffffffL);
                } else if (iftype == Sxsi_h.SXSIDRV_SASI && Milstr.milutf8_cmp(ext, Strres.str_slh) == 0) {
                    final int slh = fp + 768;
                    // SL9821 HDD (IDE)
                    if (Dosio.file_read(fh, slh, SLHHDR.SIZEOF) != SLHHDR.SIZEOF || Libc.memcmp(slh + SLHHDR.sig, sig_slh, 4) != 0) {
                        break L1;
                    }
                    headersize = 512;
                    surfaces = ldu8(slh + SLHHDR.surfaces) | ldu8(slh + SLHHDR.surfaces + 1) << 8 | ldu8(slh + SLHHDR.surfaces + 2) << 16 | ldu8(slh + SLHHDR.surfaces + 3) << 24;
                    cylinders = ldu8(slh + SLHHDR.cylinders) | ldu8(slh + SLHHDR.cylinders + 1) << 8 | ldu8(slh + SLHHDR.cylinders + 2) << 16 | ldu8(slh + SLHHDR.cylinders + 3) << 24;
                    sectors = ldu8(slh + SLHHDR.sectors) | ldu8(slh + SLHHDR.sectors + 1) << 8 | ldu8(slh + SLHHDR.sectors + 2) << 16 | ldu8(slh + SLHHDR.sectors + 3) << 24;
                    size = ldu8(slh + SLHHDR.sectorsize) | ldu8(slh + SLHHDR.sectorsize + 1) << 8 | ldu8(slh + SLHHDR.sectorsize + 2) << 16 | ldu8(slh + SLHHDR.sectorsize + 3) << 24;
                    totals = (cylinders & 0xffffffffL) * (sectors & 0xffffffffL) * (surfaces & 0xffffffffL);
                } else if ((iftype == Sxsi_h.SXSIDRV_SASI || iftype == Sxsi_h.SXSIDRV_SCSI) && Milstr.milutf8_cmp(ext, Strres.str_vhd) == 0) {
                    // Microsoft VirtualPC VHD (SASI/IDE)
                    int rc = sxsihdd_vpcvhd_mount(sxsi, fh);
                    if (rc == Common_h.FAILURE) {
                        Dosio.file_close(fh);
                    }
                    leave(fp + 864);
                    return rc;
                } else {
                    break L1;
                }
                // フォーマット確認〜
                if (surfaces == 0 || Integer.compareUnsigned(surfaces, 256) >= 0 || cylinders == 0 || Integer.compareUnsigned(cylinders, 65536) >= 0 || sectors == 0 || Integer.compareUnsigned(sectors, 256) >= 0 || size == 0 || (size & size - 1) != 0) {
                    break L1;
                }
                if (iftype == Sxsi_h.SXSIDRV_SCSI) {
                    if ((size & 0x700) == 0) {
                        // not 256,512,1024
                        break L1;
                    }
                }
                st32(sxsi + _SXSIDEV.reopen, fp_hdd_reopen);
                st32(sxsi + _SXSIDEV.read, fp_hdd_read);
                st32(sxsi + _SXSIDEV.write, fp_hdd_write);
                st32(sxsi + _SXSIDEV.format, fp_hdd_format);
                st32(sxsi + _SXSIDEV.close, fp_hdd_close);
                st32(sxsi + _SXSIDEV.hdl, fh);
                st64(sxsi + _SXSIDEV.totals, totals);
                st16(sxsi + _SXSIDEV.cylinders, cylinders & 0xffff);
                st16(sxsi + _SXSIDEV.size, size & 0xffff);
                st8(sxsi + _SXSIDEV.sectors, sectors & 0xff);
                st8(sxsi + _SXSIDEV.surfaces, surfaces & 0xff);
                st32(sxsi + _SXSIDEV.headersize, headersize);
                st8(sxsi + _SXSIDEV.mediatype, gethddtype(sxsi));
                leave(fp + 864);
                return Common_h.SUCCESS;
            }
            Dosio.file_close(fh);
        }
        leave(fp + 864);
        return Common_h.FAILURE;
    }

    public static int sxsihdd_vpcvhd_mount(int sxsi, int fh) {
        final int fp = enter(544);
        final int footer = fp + 0;
        final int footer_pos_p = fp + 512;
        final int vhdlen_p = fp + 520;
        final int footerlen_p = fp + 528;
        int disktype = 0;
        int formatversion = 0;
        int surfaces = 0;
        int cylinders = 0;
        int sectors = 0;
        long totals = 0;
        final int footer_recovered_p = fp + 532;
        if (Hdd_vhd_h.vpcvhd_read_footer_recover(fh, footer, footer_pos_p, footerlen_p, vhdlen_p, footer_recovered_p) != Common_h.SUCCESS) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        formatversion = ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 3) | ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 2) << 8 | ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 1) << 16 | ldu8(footer + VPCVHDFOOTER.FileFormatVersion) << 24;
        disktype = ldu8(footer + VPCVHDFOOTER.DiskType + 3) | ldu8(footer + VPCVHDFOOTER.DiskType + 2) << 8 | ldu8(footer + VPCVHDFOOTER.DiskType + 1) << 16 | ldu8(footer + VPCVHDFOOTER.DiskType) << 24;
        sectors = ldu8(footer + VPCVHDFOOTER.SectorsPerCylinder);
        surfaces = ldu8(footer + VPCVHDFOOTER.Heads);
        cylinders = ldu8(footer + VPCVHDFOOTER.Cylinder + 1) | ldu8(footer + VPCVHDFOOTER.Cylinder) << 8;
        if (formatversion != 0x00010000) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        if (disktype != Hdd_vpc_h.VPCVHD_DISK_FIXED && disktype != Hdd_vpc_h.VPCVHD_DISK_DYNAMIC) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        // NVL.DLLが使えるならそちらを使う
        if (disktype == Hdd_vpc_h.VPCVHD_DISK_DYNAMIC && Sxsihdd_nvl.nvl_check() != 0) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        if (sectors == 0 || surfaces == 0 || cylinders == 0) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        totals = (sectors & 0xffffffffL) * (surfaces & 0xffffffffL) * (cylinders & 0xffffffffL);
        // QEMU hack for old fixed images with CHS rounded one cylinder up.
        if (disktype == Hdd_vpc_h.VPCVHD_DISK_FIXED && Libc.memcmp(footer + VPCVHDFOOTER.CreatorApplication, Hdd_vhd_h.CookieVPCQEMUCreator, 4) == 0 && Long.compareUnsigned(totals * 512L + (ld32(footerlen_p) & 0xffffffffL), ld64(vhdlen_p)) > 0) {
            cylinders--;
            totals = (sectors & 0xffffffffL) * (surfaces & 0xffffffffL) * (cylinders & 0xffffffffL);
        }
        if (disktype == Hdd_vpc_h.VPCVHD_DISK_FIXED) {
            // 容量固定
            if (ldu8(footer_recovered_p) != 0) {
                leave(fp + 544);
                return Common_h.FAILURE;
            }
            if (Long.compareUnsigned(totals * 512L + (ld32(footerlen_p) & 0xffffffffL), ld64(vhdlen_p)) > 0) {
                leave(fp + 544);
                return Common_h.FAILURE;
            }
            st64(sxsi + _SXSIDEV.totals, totals);
            // the simplest way: reuse built-in methods for fixed image
            st32(sxsi + _SXSIDEV.reopen, fp_hdd_reopen);
            st32(sxsi + _SXSIDEV.read, fp_hdd_read);
            st32(sxsi + _SXSIDEV.write, fp_hdd_write);
            st32(sxsi + _SXSIDEV.format, fp_hdd_format);
            st32(sxsi + _SXSIDEV.close, fp_hdd_close);
            st32(sxsi + _SXSIDEV.hdl, fh);
            st16(sxsi + _SXSIDEV.cylinders, cylinders & 0xffff);
            st16(sxsi + _SXSIDEV.size, 512);
            st8(sxsi + _SXSIDEV.sectors, sectors & 0xff);
            st8(sxsi + _SXSIDEV.surfaces, surfaces & 0xff);
            st32(sxsi + _SXSIDEV.headersize, 0);
            st8(sxsi + _SXSIDEV.mediatype, gethddtype(sxsi));
            Dosio.file_seek(fh, 0L, 0);
            leave(fp + 544);
            return Common_h.SUCCESS;
        } else {
            // 容量可変
            int vhd = 0;
            long current_size = 0;
            long current_totals = 0;
            current_size = (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 7) | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 6) << 8 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 5) << 16 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 4) << 24 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 3) << 32 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 2) << 40 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 1) << 48 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize) << 56;
            if (current_size == 0L || (current_size & (long) (512 - 1)) != 0L) {
                leave(fp + 544);
                return Common_h.FAILURE;
            }
            current_totals = Long.divideUnsigned(current_size, 512L);
            st64(sxsi + _SXSIDEV.totals, current_totals);
            vhd = Hdd_vhd_h.vpcvhd_dynamic_open_file(fh, footer, ld64(footer_pos_p), ld32(footerlen_p), ld64(vhdlen_p), ldu8(footer_recovered_p));
            if (vhd == 0) {
                leave(fp + 544);
                return Common_h.FAILURE;
            }
            st32(sxsi + _SXSIDEV.reopen, Hdd_vhd_h.fp_vpcvhd_dynamic_reopen);
            st32(sxsi + _SXSIDEV.read, Hdd_vhd_h.fp_vpcvhd_dynamic_read);
            st32(sxsi + _SXSIDEV.write, Hdd_vhd_h.fp_vpcvhd_dynamic_write);
            st32(sxsi + _SXSIDEV.format, Hdd_vhd_h.fp_vpcvhd_dynamic_format);
            st32(sxsi + _SXSIDEV.close, Hdd_vhd_h.fp_vpcvhd_dynamic_close);
            st32(sxsi + _SXSIDEV.hdl, vhd);
            st16(sxsi + _SXSIDEV.cylinders, cylinders & 0xffff);
            st16(sxsi + _SXSIDEV.size, 512);
            st8(sxsi + _SXSIDEV.sectors, sectors & 0xff);
            st8(sxsi + _SXSIDEV.surfaces, surfaces & 0xff);
            st32(sxsi + _SXSIDEV.headersize, 0);
            st8(sxsi + _SXSIDEV.mediatype, gethddtype(sxsi));
            leave(fp + 544);
            return Common_h.SUCCESS;
        }
    }
}
