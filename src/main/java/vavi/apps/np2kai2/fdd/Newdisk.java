// ported from np2kai: fdd/newdisk.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.codecnv.Ucs2sjis;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.HDIHDR;
import vavi.apps.np2kai2.struct.NHDHDR;
import vavi.apps.np2kai2.struct.SASIHDD;
import vavi.apps.np2kai2.struct.VHDHDR;
import vavi.apps.np2kai2.struct.VPCVHDDDH;
import vavi.apps.np2kai2.struct.VPCVHDFOOTER;
import vavi.apps.np2kai2.struct._D88HEAD;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * newdisk.c
 */
@SuppressWarnings("unused")
public final class Newdisk {

    private Newdisk() {}

    public static final int vpcvhd_sig = alloc(9, 4);
    public static final int vpcvhd_sigDH = alloc(9, 4);
    public static final int vpcvhd_creator = alloc(5, 4);
    public static final int vpcvhd_os = alloc(5, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(vpcvhd_sig, "conectix");
        stz(vpcvhd_sigDH, "cxsparse");
        stz(vpcvhd_creator, "vpc ");
        stz(vpcvhd_os, "Wi2k");
    }

    /**
     * ---- fdd
     */
    public static void newdisk_fdd(int fname, int type, int label) {
        final int fp = enter(688);
        final int d88head = fp + 0;
        int fh = 0;
        Libc.memset(d88head, 0, _D88HEAD.SIZEOF);
        st8(d88head + _D88HEAD.fd_size, _D88HEAD.SIZEOF & 0xff);
        st8(d88head + _D88HEAD.fd_size + 1, _D88HEAD.SIZEOF >> 8);
        st8(d88head + _D88HEAD.fd_size + 2, _D88HEAD.SIZEOF >> 16);
        st8(d88head + _D88HEAD.fd_size + 3, _D88HEAD.SIZEOF >> 24);
        Ucs2sjis.codecnv_utf8tosjis(d88head + _D88HEAD.fd_name, 17, label, 0xffffffff);
        st8(d88head + _D88HEAD.fd_type, type);
        fh = Dosio.file_create(fname);
        if (fh != 0) {
            Dosio.file_write(fh, d88head, _D88HEAD.SIZEOF);
            Dosio.file_close(fh);
        }
        leave(fp + 688);
    }

    public static void newdisk_123mb_fdd(int fname) {
        final int fp = enter(8192);
        int fh = 0;
        final int databuf = fp + 0;
        fill(databuf, 0, 8192);
        st8(databuf, 0);
        int fdsize = 1261568;
        fh = Dosio.file_create(fname);
        if (fh != 0) {
            while (fdsize != 0) {
                if (Integer.compareUnsigned(fdsize, 8192) < 0) {
                    Dosio.file_write(fh, databuf, fdsize);
                    break;
                } else {
                    Dosio.file_write(fh, databuf, 8192);
                    fdsize = fdsize - 8192;
                }
            }
            Dosio.file_close(fh);
        }
        leave(fp + 8192);
    }

    public static void newdisk_144mb_fdd(int fname) {
        final int fp = enter(8192);
        int fh = 0;
        final int databuf = fp + 0;
        fill(databuf, 0, 8192);
        st8(databuf, 0);
        int fdsize = 1474560;
        fh = Dosio.file_create(fname);
        if (fh != 0) {
            while (fdsize != 0) {
                if (Integer.compareUnsigned(fdsize, 8192) < 0) {
                    Dosio.file_write(fh, databuf, fdsize);
                    break;
                } else {
                    Dosio.file_write(fh, databuf, 8192);
                    fdsize = fdsize - 8192;
                }
            }
            Dosio.file_close(fh);
        }
        leave(fp + 8192);
    }

    /**
     * ---- hdd
     */
    public static int writezero(int fh, long size) {
        final int fp = enter(256);
        final int work = fp + 0;
        long wsize = 0;
        Libc.memset(work, 0, 256);
        while (size != 0) {
            wsize = size < 256L ? size : 256L;
            if ((Dosio.file_write(fh, work, (int) wsize) & 0xffffffffL) != wsize) {
                leave(fp + 256);
                return Common_h.FAILURE;
            }
            size -= wsize;
        }
        leave(fp + 256);
        return Common_h.SUCCESS;
    }

    public static int writehddiplex2(int fh, int ssize, long tsize, int blank, int progress, int cancel) {
        int work = 0;
        long size = 0;
        long progtotal = 0;
        int worksize = 65536;
        if (tsize < (long) worksize) {
            worksize = (int) tsize;
        }
        if (tsize > (long) (1024 * 1024)) {
            worksize = 1024 * 1024;
        }
        if (tsize > (long) (8 * 1024 * 1024)) {
            worksize = 8 * 1024 * 1024;
        }
        if (Integer.compareUnsigned(worksize, 166) < 0) {
            worksize = 166;
        }
        work = Libc.malloc(worksize);
        if (work == 0) {
            return Common_h.FAILURE;
        }
        progtotal = tsize;
        st32(progress, 0);
        Libc.memset(work, 0, worksize);
        if (blank == 0) {
            Libc.memcpy(work, Hddboot_res.hdddiskboot, 166);
            if (Integer.compareUnsigned(ssize, 1024) < 0) {
                st8(work + (ssize - 2), 0x55);
                st8(work + (ssize - 1), 0xaa);
            }
        }
        if (Dosio.file_write(fh, work, worksize) != worksize) {
            Libc.free(work);
            return Common_h.FAILURE;
        }
        if (tsize > (long) worksize) {
            tsize -= (long) worksize;
            Libc.memset(work, 0, worksize);
            while (tsize != 0) {
                size = tsize < (long) worksize ? tsize : (long) worksize;
                tsize -= size;
                if ((Dosio.file_write(fh, work, (int) size) & 0xffffffffL) != size) {
                    Libc.free(work);
                    return Common_h.FAILURE;
                }
                st32(progress, (int) ((progtotal - tsize) * 100L / progtotal));
                if (ld32(cancel) != 0) {
                    Libc.free(work);
                    return Common_h.FAILURE;
                }
            }
        }
        Libc.free(work);
        return Common_h.SUCCESS;
    }

    public static int writehddiplex(int fh, int ssize, long tsize, int progress, int cancel) {
        return writehddiplex2(fh, ssize, tsize, 0, progress, cancel);
    }

    public static int writehddipl(int fh, int ssize, long tsize) {
        final int fp = enter(16);
        final int progress_p = fp + 0;
        final int cancel_p = fp + 4;
        st32(cancel_p, 0);
        return leave(fp + 16, writehddiplex(fh, ssize, tsize, progress_p, cancel_p));
    }

    public static void hddsize2CHS(int hddsizeMB, int C, int H, int S, int SS) {
        long size = 0;
        if (Integer.compareUnsigned(hddsizeMB, 4351) <= 0) {
            size = (hddsizeMB & 0xffffffffL) * 15L;
            st32(C, (int) size);
            st16(H, 8);
            st16(S, 17);
            st16(SS, 512);
        } else if (Integer.compareUnsigned(hddsizeMB, 32255) <= 0) {
            size = (hddsizeMB & 0xffffffffL) * 15L * 17L / 2L / 63L;
            st32(C, (int) size);
            st16(H, 16);
            st16(S, 63);
            st16(SS, 512);
        } else {
            size = (hddsizeMB & 0xffffffffL) * 15L * 17L / 2L / 255L;
            st32(C, (int) size);
            st16(H, 16);
            st16(S, 255);
            st16(SS, 512);
        }
    }

    public static void newdisk_thd(int fname, int hddsize) {
        final int fp = enter(256);
        int fh = 0;
        final int work = fp + 0;
        int size = 0;
        int r = 0;
        L1: {
            if (fname == 0 || Integer.compareUnsigned(hddsize, 5) < 0 || Integer.compareUnsigned(hddsize, 256) > 0) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            Libc.memset(work, 0, 256);
            size = Integer.divideUnsigned(hddsize * (1024 * 1024 / 8 / 256), 33);
            st8(work, size & 0xff);
            st8(work + 1, size >>> 8 & 0xff);
            r = Dosio.file_write(fh, work, 256) == 256 ? Common_h.SUCCESS : Common_h.FAILURE;
            r |= writehddipl(fh, 256, 0L);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 256);
        return;
    }

    public static void newdisk_nhd_ex_CHS(int fname, int C, int H, int S, int SS, int blank, int progress, int cancel) {
        final int fp = enter(512);
        int fh = 0;
        final int nhd = fp + 0;
        long hddsize = 0;
        int r = 0;
        L1: {
            hddsize = (C & 0xffffffffL) * (long) H * (long) S * (long) SS / 1024L / 1024L;
            if (fname == 0 || hddsize < 1L || hddsize > (long) (Integer.divideUnsigned(0xffffffff, 1024) / 2)) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            Libc.memset(nhd, 0, NHDHDR.SIZEOF);
            Libc.memcpy(nhd + NHDHDR.sig, Sxsihdd.sig_nhd, 15);
            st8(nhd + NHDHDR.headersize, NHDHDR.SIZEOF & 0xff);
            st8(nhd + NHDHDR.headersize + 1, NHDHDR.SIZEOF >> 8);
            st8(nhd + NHDHDR.headersize + 2, NHDHDR.SIZEOF >> 16);
            st8(nhd + NHDHDR.headersize + 3, NHDHDR.SIZEOF >> 24);
            st8(nhd + NHDHDR.cylinders, C & 0xff);
            st8(nhd + NHDHDR.cylinders + 1, C >>> 8 & 0xff);
            st8(nhd + NHDHDR.cylinders + 2, C >>> 16 & 0xff);
            st8(nhd + NHDHDR.cylinders + 3, C >>> 24);
            st8(nhd + NHDHDR.surfaces, H & 0xff);
            st8(nhd + NHDHDR.surfaces + 1, H >> 8);
            st8(nhd + NHDHDR.sectors, S & 0xff);
            st8(nhd + NHDHDR.sectors + 1, S >> 8);
            st8(nhd + NHDHDR.sectorsize, SS & 0xff);
            st8(nhd + NHDHDR.sectorsize + 1, SS >> 8);
            r = Dosio.file_write(fh, nhd, NHDHDR.SIZEOF) == NHDHDR.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
            r |= writehddiplex2(fh, SS, (C & 0xffffffffL) * (long) H * (long) S * (long) SS, blank, progress, cancel);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 512);
        return;
    }

    public static void newdisk_nhd_ex(int fname, int hddsize, int blank, int progress, int cancel) {
        final int fp = enter(16);
        final int C_p = fp + 0;
        final int H_p = fp + 4;
        final int S_p = fp + 8;
        final int SS_p = fp + 12;
        hddsize2CHS(hddsize, C_p, H_p, S_p, SS_p);
        newdisk_nhd_ex_CHS(fname, ld32(C_p), ldu16(H_p), ldu16(S_p), ldu16(SS_p), blank, progress, cancel);
        leave(fp + 16);
    }

    public static void newdisk_nhd(int fname, int hddsize) {
        final int fp = enter(16);
        final int progress_p = fp + 0;
        final int cancel_p = fp + 4;
        st32(cancel_p, 0);
        newdisk_nhd_ex(fname, hddsize, 0, progress_p, cancel_p);
        leave(fp + 16);
    }

    /**
     * hddtype = 0:5MB / 1:10MB / 2:15MB / 3:20MB / 5:30MB / 6:40MB
     */
    public static void newdisk_hdi(int fname, int hddtype) {
        final int fp = enter(32);
        int sasi = 0;
        int fh = 0;
        final int hdi = fp + 0;
        int size = 0;
        int r = 0;
        L1: {
            hddtype &= 7;
            if (fname == 0 || hddtype == 7) {
                break L1;
            }
            sasi = Sxsihdd.sasihdd + hddtype * SASIHDD.SIZEOF;
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            Libc.memset(hdi, 0, HDIHDR.SIZEOF);
            size = 256 * ldu8(sasi + SASIHDD.sectors) * ldu8(sasi + SASIHDD.surfaces) * ldu16(sasi + SASIHDD.cylinders);
            // STOREINTELDWORD(hdi.hddtype, 0);
            st8(hdi + HDIHDR.headersize, 0);
            st8(hdi + HDIHDR.headersize + 1, 4096 >> 8);
            st8(hdi + HDIHDR.headersize + 2, 4096 >> 16);
            st8(hdi + HDIHDR.headersize + 3, 4096 >> 24);
            st8(hdi + HDIHDR.hddsize, size & 0xff);
            st8(hdi + HDIHDR.hddsize + 1, size >>> 8 & 0xff);
            st8(hdi + HDIHDR.hddsize + 2, size >>> 16 & 0xff);
            st8(hdi + HDIHDR.hddsize + 3, size >>> 24);
            st8(hdi + HDIHDR.sectorsize, 0);
            st8(hdi + HDIHDR.sectorsize + 1, 256 >> 8);
            st8(hdi + HDIHDR.sectorsize + 2, 256 >> 16);
            st8(hdi + HDIHDR.sectorsize + 3, 256 >> 24);
            st8(hdi + HDIHDR.sectors, ldu8(sasi + SASIHDD.sectors));
            st8(hdi + HDIHDR.sectors + 1, ldu8(sasi + SASIHDD.sectors) >> 8);
            st8(hdi + HDIHDR.sectors + 2, ldu8(sasi + SASIHDD.sectors) >> 16);
            st8(hdi + HDIHDR.sectors + 3, ldu8(sasi + SASIHDD.sectors) >> 24);
            st8(hdi + HDIHDR.surfaces, ldu8(sasi + SASIHDD.surfaces));
            st8(hdi + HDIHDR.surfaces + 1, ldu8(sasi + SASIHDD.surfaces) >> 8);
            st8(hdi + HDIHDR.surfaces + 2, ldu8(sasi + SASIHDD.surfaces) >> 16);
            st8(hdi + HDIHDR.surfaces + 3, ldu8(sasi + SASIHDD.surfaces) >> 24);
            st8(hdi + HDIHDR.cylinders, ldu16(sasi + SASIHDD.cylinders) & 0xff);
            st8(hdi + HDIHDR.cylinders + 1, ldu16(sasi + SASIHDD.cylinders) >> 8);
            st8(hdi + HDIHDR.cylinders + 2, ldu16(sasi + SASIHDD.cylinders) >> 16);
            st8(hdi + HDIHDR.cylinders + 3, ldu16(sasi + SASIHDD.cylinders) >> 24);
            r = Dosio.file_write(fh, hdi, HDIHDR.SIZEOF) == HDIHDR.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
            r |= writezero(fh, (long) (4096 - HDIHDR.SIZEOF));
            r |= writehddipl(fh, 256, size & 0xffffffffL);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 32);
        return;
    }

    public static void newdisk_hdi_ex_CHS(int fname, int C, int H, int S, int SS, int blank, int progress, int cancel) {
        final int fp = enter(32);
        int fh = 0;
        final int hdi = fp + 0;
        long hddsize = 0;
        int r = 0;
        L1: {
            hddsize = (C & 0xffffffffL) * (long) H * (long) S * (long) SS / 1024L / 1024L;
            if (fname == 0 || hddsize < 1L || hddsize > (long) (Integer.divideUnsigned(0xffffffff, 1024) / 2)) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            Libc.memset(hdi, 0, HDIHDR.SIZEOF);
            hddsize = (long) SS * (long) S * (long) H * (C & 0xffffffffL);
            st8(hdi + HDIHDR.headersize, 0);
            st8(hdi + HDIHDR.headersize + 1, 4096 >> 8);
            st8(hdi + HDIHDR.headersize + 2, 4096 >> 16);
            st8(hdi + HDIHDR.headersize + 3, 4096 >> 24);
            st8(hdi + HDIHDR.hddsize, (int) hddsize & 0xff);
            st8(hdi + HDIHDR.hddsize + 1, (int) (hddsize >> 8) & 0xff);
            st8(hdi + HDIHDR.hddsize + 2, (int) (hddsize >> 16) & 0xff);
            st8(hdi + HDIHDR.hddsize + 3, (int) (hddsize >> 24) & 0xff);
            st8(hdi + HDIHDR.sectorsize, SS & 0xff);
            st8(hdi + HDIHDR.sectorsize + 1, SS >> 8);
            st8(hdi + HDIHDR.sectorsize + 2, SS >> 16);
            st8(hdi + HDIHDR.sectorsize + 3, SS >> 24);
            st8(hdi + HDIHDR.sectors, S & 0xff);
            st8(hdi + HDIHDR.sectors + 1, S >> 8);
            st8(hdi + HDIHDR.sectors + 2, S >> 16);
            st8(hdi + HDIHDR.sectors + 3, S >> 24);
            st8(hdi + HDIHDR.surfaces, H & 0xff);
            st8(hdi + HDIHDR.surfaces + 1, H >> 8);
            st8(hdi + HDIHDR.surfaces + 2, H >> 16);
            st8(hdi + HDIHDR.surfaces + 3, H >> 24);
            st8(hdi + HDIHDR.cylinders, C & 0xff);
            st8(hdi + HDIHDR.cylinders + 1, C >>> 8 & 0xff);
            st8(hdi + HDIHDR.cylinders + 2, C >>> 16 & 0xff);
            st8(hdi + HDIHDR.cylinders + 3, C >>> 24);
            r = Dosio.file_write(fh, hdi, HDIHDR.SIZEOF) == HDIHDR.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
            r |= writezero(fh, (long) (4096 - HDIHDR.SIZEOF));
            r |= writehddiplex2(fh, SS, (C & 0xffffffffL) * (long) H * (long) S * (long) SS, blank, progress, cancel);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 32);
        return;
    }

    public static void newdisk_hdi_ex(int fname, int hddsize, int blank, int progress, int cancel) {
        final int fp = enter(16);
        final int C_p = fp + 0;
        final int H_p = fp + 4;
        final int S_p = fp + 8;
        final int SS_p = fp + 12;
        hddsize2CHS(hddsize, C_p, H_p, S_p, SS_p);
        newdisk_hdi_ex_CHS(fname, ld32(C_p), ldu16(H_p), ldu16(S_p), ldu16(SS_p), blank, progress, cancel);
        leave(fp + 16);
    }

    public static void newdisk_vhd(int fname, int hddsize) {
        final int fp = enter(224);
        int fh = 0;
        final int vhd = fp + 0;
        int tmp = 0;
        int r = 0;
        L1: {
            if (fname == 0 || Integer.compareUnsigned(hddsize, 2) < 0 || Integer.compareUnsigned(hddsize, 512) > 0) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            Libc.memset(vhd, 0, VHDHDR.SIZEOF);
            Libc.memcpy(vhd + VHDHDR.sig, Sxsihdd.sig_vhd, 7);
            st8(vhd + VHDHDR.mbsize, hddsize & 0xffff & 0xff);
            st8(vhd + VHDHDR.mbsize + 1, (hddsize & 0xffff) >> 8);
            st8(vhd + VHDHDR.sectorsize, 0);
            st8(vhd + VHDHDR.sectorsize + 1, 256 >> 8);
            st8(vhd + VHDHDR.sectors, 32);
            st8(vhd + VHDHDR.surfaces, 8);
            tmp = hddsize * 16;
            // = * 1024 * 1024 / (8 * 32 * 256);
            st8(vhd + VHDHDR.cylinders, tmp & 0xffff & 0xff);
            st8(vhd + VHDHDR.cylinders + 1, (tmp & 0xffff) >> 8);
            tmp *= 8 * 32;
            st8(vhd + VHDHDR.totals, tmp & 0xff);
            st8(vhd + VHDHDR.totals + 1, tmp >>> 8 & 0xff);
            st8(vhd + VHDHDR.totals + 2, tmp >>> 16 & 0xff);
            st8(vhd + VHDHDR.totals + 3, tmp >>> 24);
            r = Dosio.file_write(fh, vhd, VHDHDR.SIZEOF) == VHDHDR.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
            r |= writehddipl(fh, 256, 0L);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 224);
        return;
    }

    public static void newdisk_hdn(int fname, int hddsize) {
        int fh = 0;
        long tmp = 0;
        int r = 0;
        L1: {
            // HDN : RaSCSI HD image (suitable for NEC PC-9801-55/92)
            // structure     : flat
            // sectors/track : 25 (fixed)
            // heads         :  8 (fixed)
            // cylinders     : up to 4095 (12bits) (for old BIOS) =  399MiB
            // 65535 (16bits)                = 6399MiB
            if (fname == 0 || Integer.compareUnsigned(hddsize, 2) < 0 || Integer.compareUnsigned(hddsize, 6399) > 0) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            tmp = (hddsize & 0xffffffffL) * 1024L * 1024L;
            // round up
            if (tmp % (long) (512 * 25 * 8) != 0L) {
                tmp = tmp / (long) (512 * 25 * 8) + 1L;
                tmp *= (long) (512 * 25 * 8);
            }
            r = writezero(fh, tmp);
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        return;
    }

    public static void newdisk_vpcvhd_ex_CHS(int fname, int C, int H, int S, int SS, int dynamic, int blank, int progress, int cancel) {
        final int fp = enter(1552);
        int fh = 0;
        final int vpcvhd = fp + 0;
        final int vpcvhd_dh = fp + 512;
        int r = 0;
        long origsize = 0;
        int checksum = 0;
        int footerlen = 0;
        long hddsize = 0;
        L1: {
            r = 0;
            hddsize = (C & 0xffffffffL) * (long) H * (long) S * (long) SS / 1024L / 1024L;
            if (fname == 0 || hddsize < 1L || hddsize > (long) (Integer.divideUnsigned(0xffffffff, 1024) / 2)) {
                break L1;
            }
            fh = Dosio.file_create(fname);
            if (fh == 0) {
                break L1;
            }
            footerlen = VPCVHDFOOTER.SIZEOF;
            Libc.memset(vpcvhd, 0, footerlen);
            Libc.memcpy(vpcvhd + VPCVHDFOOTER.Cookie, vpcvhd_sig, 8);
            st8(vpcvhd + VPCVHDFOOTER.Features + 3, 2);
            st8(vpcvhd + VPCVHDFOOTER.Features + 2, 2 >> 8);
            st8(vpcvhd + VPCVHDFOOTER.Features + 1, 2 >> 16);
            st8(vpcvhd + VPCVHDFOOTER.Features, 2 >> 24);
            st8(vpcvhd + VPCVHDFOOTER.FileFormatVersion + 3, 0);
            st8(vpcvhd + VPCVHDFOOTER.FileFormatVersion + 2, 0x10000 >> 8 & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.FileFormatVersion + 1, 0x10000 >> 16);
            st8(vpcvhd + VPCVHDFOOTER.FileFormatVersion, 0x10000 >> 24);
            Libc.memcpy(vpcvhd + VPCVHDFOOTER.CreatorApplication, vpcvhd_creator, 4);
            st8(vpcvhd + VPCVHDFOOTER.CreatorVersion + 3, 3);
            st8(vpcvhd + VPCVHDFOOTER.CreatorVersion + 2, 0x50003 >> 8 & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.CreatorVersion + 1, 0x50003 >> 16);
            st8(vpcvhd + VPCVHDFOOTER.CreatorVersion, 0x50003 >> 24);
            Libc.memcpy(vpcvhd + VPCVHDFOOTER.CreatorHostOS, vpcvhd_os, 4);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 7, (int) ((long) (-1)) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 6, (int) ((long) (-1) >> 8) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 5, (int) ((long) (-1) >> 16) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 4, (int) ((long) (-1) >> 24) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 3, (int) ((long) (-1) >> 32) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 2, (int) ((long) (-1) >> 40) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset + 1, (int) ((long) (-1) >> 48) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DataOffset, (int) ((long) (-1) >> 56) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.DiskType + 3, 2);
            st8(vpcvhd + VPCVHDFOOTER.DiskType + 2, 2 >> 8);
            st8(vpcvhd + VPCVHDFOOTER.DiskType + 1, 2 >> 16);
            st8(vpcvhd + VPCVHDFOOTER.DiskType, 2 >> 24);
            st8(vpcvhd + VPCVHDFOOTER.Cylinder + 1, (Integer.compareUnsigned(C, 65535) <= 0 ? C & 0xffff : 65535) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.Cylinder, (Integer.compareUnsigned(C, 65535) <= 0 ? C & 0xffff : 65535) >> 8);
            st8(vpcvhd + VPCVHDFOOTER.Heads, H <= 255 ? H & 0xff : 255);
            st8(vpcvhd + VPCVHDFOOTER.SectorsPerCylinder, S <= 255 ? S & 0xff : 255);
            origsize = (C & 0xffffffffL) * (long) H * (long) S * (long) SS;
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 7, (int) origsize & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 6, (int) (origsize >>> 8) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 5, (int) (origsize >>> 16) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 4, (int) (origsize >>> 24) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 3, (int) (origsize >>> 32) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 2, (int) (origsize >>> 40) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize + 1, (int) (origsize >>> 48) & 0xff);
            st8(vpcvhd + VPCVHDFOOTER.OriginalSize, (int) (origsize >>> 56));
            Libc.memcpy(vpcvhd + VPCVHDFOOTER.CurrentSize, vpcvhd + VPCVHDFOOTER.OriginalSize, 8);
            if (dynamic != 0) {
                int blockcount = 0;
                int i = 0;
                int blocksize = 0x00200000;
                final int nodata_p = fp + 1536;
                st32(nodata_p, 0xffffffff);
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 7, (int) ((long) VPCVHDFOOTER.SIZEOF) & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 6, (int) ((long) VPCVHDFOOTER.SIZEOF >> 8));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 5, (int) ((long) VPCVHDFOOTER.SIZEOF >> 16));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 4, (int) ((long) VPCVHDFOOTER.SIZEOF >> 24));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 3, (int) ((long) VPCVHDFOOTER.SIZEOF >> 32));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 2, (int) ((long) VPCVHDFOOTER.SIZEOF >> 40));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset + 1, (int) ((long) VPCVHDFOOTER.SIZEOF >> 48));
                st8(vpcvhd + VPCVHDFOOTER.DataOffset, (int) ((long) VPCVHDFOOTER.SIZEOF >> 56));
                st8(vpcvhd + VPCVHDFOOTER.DiskType + 3, 3);
                st8(vpcvhd + VPCVHDFOOTER.DiskType + 2, 3 >> 8);
                st8(vpcvhd + VPCVHDFOOTER.DiskType + 1, 3 >> 16);
                st8(vpcvhd + VPCVHDFOOTER.DiskType, 3 >> 24);
                checksum = Hdd_vhd_h.vpc_calc_checksum(vpcvhd, footerlen);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 3, checksum & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 2, checksum >>> 8 & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 1, checksum >>> 16 & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum, checksum >>> 24);
                blockcount = (int) Long.divideUnsigned(origsize + (blocksize & 0xffffffffL) - 1L, blocksize & 0xffffffffL);
                Libc.memset(vpcvhd_dh, 0, VPCVHDDDH.SIZEOF);
                Libc.memcpy(vpcvhd_dh + VPCVHDDDH.Cookie, vpcvhd_sigDH, 8);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 7, (int) ((long) (-1)) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 6, (int) ((long) (-1) >> 8) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 5, (int) ((long) (-1) >> 16) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 4, (int) ((long) (-1) >> 24) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 3, (int) ((long) (-1) >> 32) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 2, (int) ((long) (-1) >> 40) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset + 1, (int) ((long) (-1) >> 48) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.DataOffset, (int) ((long) (-1) >> 56) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 7, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF)) & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 6, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 8));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 5, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 16));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 4, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 24));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 3, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 32));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 2, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 40));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset + 1, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 48));
                st8(vpcvhd_dh + VPCVHDDDH.TableOffset, (int) ((long) (VPCVHDFOOTER.SIZEOF + VPCVHDDDH.SIZEOF) >> 56));
                st8(vpcvhd_dh + VPCVHDDDH.HeaderVersion + 3, 0);
                st8(vpcvhd_dh + VPCVHDDDH.HeaderVersion + 2, 0x00010000 >> 8 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.HeaderVersion + 1, 0x00010000 >> 16);
                st8(vpcvhd_dh + VPCVHDDDH.HeaderVersion, 0x00010000 >> 24);
                st8(vpcvhd_dh + VPCVHDDDH.MaxTableEntries + 3, blockcount & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.MaxTableEntries + 2, blockcount >>> 8 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.MaxTableEntries + 1, blockcount >>> 16 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.MaxTableEntries, blockcount >>> 24);
                st8(vpcvhd_dh + VPCVHDDDH.BlockSize + 3, blocksize & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.BlockSize + 2, blocksize >>> 8 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.BlockSize + 1, blocksize >>> 16 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.BlockSize, blocksize >>> 24);
                checksum = Hdd_vhd_h.vpc_calc_checksum(vpcvhd_dh, VPCVHDDDH.SIZEOF);
                st8(vpcvhd_dh + VPCVHDDDH.CheckSum + 3, checksum & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.CheckSum + 2, checksum >>> 8 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.CheckSum + 1, checksum >>> 16 & 0xff);
                st8(vpcvhd_dh + VPCVHDDDH.CheckSum, checksum >>> 24);
                r |= Dosio.file_write(fh, vpcvhd, VPCVHDFOOTER.SIZEOF) == VPCVHDFOOTER.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
                r |= Dosio.file_write(fh, vpcvhd_dh, VPCVHDDDH.SIZEOF) == VPCVHDDDH.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
                for (i = 0; Integer.compareUnsigned(i, blockcount) < 0; i++) {
                    r |= Dosio.file_write(fh, nodata_p, 4) != 0 ? Common_h.SUCCESS : Common_h.FAILURE;
                    st32(progress, Integer.divideUnsigned(100 * i, blockcount));
                }
                blockcount = 512 - Integer.remainderUnsigned(blockcount * 4, 512);
                st32(nodata_p, 0);
                for (i = 0; Integer.compareUnsigned(i, blockcount) < 0; i++) {
                    r |= Dosio.file_write(fh, nodata_p, 1) != 0 ? Common_h.SUCCESS : Common_h.FAILURE;
                    st32(progress, Integer.divideUnsigned(100 * i, blockcount));
                }
            } else {
                checksum = Hdd_vhd_h.vpc_calc_checksum(vpcvhd, footerlen);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 3, checksum & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 2, checksum >>> 8 & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum + 1, checksum >>> 16 & 0xff);
                st8(vpcvhd + VPCVHDFOOTER.CheckSum, checksum >>> 24);
                r = writehddiplex2(fh, SS, origsize, blank, progress, cancel);
            }
            r |= Dosio.file_write(fh, vpcvhd, VPCVHDFOOTER.SIZEOF) == VPCVHDFOOTER.SIZEOF ? Common_h.SUCCESS : Common_h.FAILURE;
            Dosio.file_close(fh);
            if (r != Common_h.SUCCESS) {
                Dosio.file_delete(fname);
            }
        }
        leave(fp + 1552);
        return;
    }

    public static void newdisk_vpcvhd_ex(int fname, int hddsize, int dynamic, int blank, int progress, int cancel) {
        final int fp = enter(16);
        final int C_p = fp + 0;
        final int H_p = fp + 4;
        final int S_p = fp + 8;
        final int SS_p = fp + 12;
        hddsize2CHS(hddsize, C_p, H_p, S_p, SS_p);
        newdisk_vpcvhd_ex_CHS(fname, ld32(C_p), ldu16(H_p), ldu16(S_p), ldu16(SS_p), dynamic, blank, progress, cancel);
        leave(fp + 16);
    }

    public static void newdisk_vpcvhd(int fname, int hddsize) {
        final int fp = enter(16);
        final int progress_p = fp + 0;
        final int cancel_p = fp + 4;
        st32(cancel_p, 0);
        newdisk_vpcvhd_ex(fname, hddsize, 0, 0, progress_p, cancel_p);
        leave(fp + 16);
    }
}
