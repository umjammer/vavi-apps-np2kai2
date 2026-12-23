// ported from np2kai: diskimage/cddfile.c

package vavi.apps.np2kai2.diskimage;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.fdd.Sxsicd_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct._CDINFO;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cddfile.c
 */
@SuppressWarnings("unused")
public final class Cddfile {

    private Cddfile() {}

    public static final int crcTable = alloc(1024, 4);

    public static final int fp_cd_close = fn((Fn.V_I) Cddfile::cd_close);
    public static final int fp_cd_destroy = fn((Fn.V_I) Cddfile::cd_destroy);
    public static final int fp_cd_reopen = fn((Fn.I_I) Cddfile::cd_reopen);
    public static final int fp_sec2048_read = fn((Fn.I_IJII) Cddfile::sec2048_read);
    public static final int fp_sec2352_read_with_ecc = fn((Fn.I_IJII) Cddfile::sec2352_read_with_ecc);
    public static final int fp_sec2448_read = fn((Fn.I_IJII) Cddfile::sec2448_read);
    public static final int fp_sec_read = fn((Fn.I_IJII) Cddfile::sec_read);

    public static void makeCRCTable() {
        int i = 0;
        int j = 0;
        for (i = 0; Integer.compareUnsigned(i, 256) < 0; i++) {
            int crc = i;
            for (j = 0; Integer.compareUnsigned(j, 8) < 0; j++) {
                crc = crc >>> 1 ^ ((crc & 0x1) != 0 ? 0xD8018001 : 0);
            }
            st32(crcTable + i * 4, crc);
        }
    }

    /**
     * 追加(kaiA)
     */
    public static int isCDImage(int fname) {
        int ext = 0;
        ext = Dosio.file_getext(fname);
        if (Milstr.milutf8_cmp(ext, Img_strres.str_cue) == 0 || Milstr.milutf8_cmp(ext, Img_strres.str_ccd) == 0 || Milstr.milutf8_cmp(ext, Img_strres.str_cdm) == 0 || Milstr.milutf8_cmp(ext, Img_strres.str_mds) == 0 || Milstr.milutf8_cmp(ext, Img_strres.str_nrg) == 0 || Milstr.milutf8_cmp(ext, Img_strres.str_iso) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int issec2048(int fh) {
        long fsize = 0;
        L1: {
            fsize = Dosio.file_getsize(fh);
            if (fsize % 2048L != 0L) {
                break L1;
            }
            return (int) (fsize / 2048L);
        }
        return -1;
    }

    public static int issec2352(int fh) {
        long fsize = 0;
        L1: {
            fsize = Dosio.file_getsize(fh);
            if (fsize % 2352L != 0L) {
                break L1;
            }
            return (int) (fsize / 2352L);
        }
        return -1;
    }

    public static int issec2448(int fh) {
        long fsize = 0;
        L1: {
            fsize = Dosio.file_getsize(fh);
            if (fsize % 2448L != 0L) {
                break L1;
            }
            return (int) (fsize / 2448L);
        }
        return -1;
    }

    public static int issec(int fh, int trk, int trks) {
        int i = 0;
        long fsize = 0;
        int total = 0;
        total = 0;
        if (trks == 1) {
            st16(trk + _CDTRK.sector_size, 2048);
            st32(trk + _CDTRK.str_sec, 0);
            total = issec2048(fh);
            if (total < 0) {
                st16(trk + _CDTRK.sector_size, 2352);
                total = issec2352(fh);
            }
            if (total < 0) {
                st16(trk + _CDTRK.sector_size, 2448);
                total = issec2448(fh);
            }
            if (total < 0) {
                return -1;
            } else {
                st32(trk + _CDTRK.end_sec, total - 1);
                st32(trk + _CDTRK.sectors, total);
                return total;
            }
        }
        fsize = Dosio.file_getsize(fh);
        if (ld32(trk + _CDTRK.pos0) == 0) {
            st32(trk + _CDTRK.str_sec, ld32(trk + _CDTRK.pos));
        } else {
            st32(trk + _CDTRK.str_sec, ld32(trk + _CDTRK.pos0));
        }
        for (i = 1; Integer.compareUnsigned(i, trks) < 0; i++) {
            if (ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos0) == 0) {
                st32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos));
            } else {
                st32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos0));
            }
            st32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec) - 1);
            st32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sectors, ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec) - ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) + 1);
            total = total + ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sectors);
            fsize -= ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sectors) * ldu16(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size) & 0xffffffffL;
        }
        if (fsize % (long) ldu16(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size) != 0L) {
            return -1;
        }
        if (ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos0) == 0) {
            st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos));
        } else {
            st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos0));
        }
        st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec, (int) ((ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) & 0xffffffffL) + fsize / (long) ldu16(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size)));
        st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sectors, ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec) - ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) + 1);
        total = total + ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sectors);
        return total;
    }

    /**
     * ※CDTRK構造体内の
     * UINT32	str_sec;
     * UINT32	end_sec;
     * UINT32	sectors;
     * 等のメンバの設定
     */
    public static int get_extra_pregap_sectors(int prev, int cur) {
        // Only CUE PREGAP creates sectors that exist in the logical disc
        // address space but not in the image file.  Other formats may fill
        // pregap_sectors too, but their pregap is already represented by
        // INDEX 00 / file offsets and must not be subtracted here.
        if (Integer.compareUnsigned(ld32(cur + _CDTRK.pregap_offset_ex), ld32(prev + _CDTRK.pregap_offset_ex)) > 0) {
            return ld32(cur + _CDTRK.pregap_offset_ex) - ld32(prev + _CDTRK.pregap_offset_ex);
        }
        return 0;
    }

    public static int set_trkinfo(int fh, int trk, int trks, long imagesize) {
        int i = 0;
        long fsize = 0;
        long real_sectors = 0;
        long extra_pregap = 0;
        int total = 0;
        if (trks == 1) {
            st16(trk + _CDTRK.sector_size, 2048);
            st32(trk + _CDTRK.str_sec, 0);
            total = issec2048(fh);
            if (total < 0) {
                st16(trk + _CDTRK.sector_size, 2352);
                total = issec2352(fh);
            }
            if (total < 0) {
                st16(trk + _CDTRK.sector_size, 2448);
                total = issec2448(fh);
            }
            if (total < 0) {
                return -1;
            } else {
                st32(trk + _CDTRK.end_sec, total - 1);
                st32(trk + _CDTRK.sectors, total);
                return total;
            }
        }
        if (imagesize == 0L) {
            fsize = Dosio.file_getsize(fh);
        } else {
            fsize = imagesize;
        }
        st32(trk + _CDTRK.str_sec, ld32(trk + _CDTRK.pos0) == 0 ? ld32(trk + _CDTRK.pos) : ld32(trk + _CDTRK.pos0));
        for (i = 1; Integer.compareUnsigned(i, trks) < 0; i++) {
            st32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos0) == 0 ? ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos) : ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos0));
            if (Integer.compareUnsigned(ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec), ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec)) <= 0) {
                return -1;
            }
            st32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec) - 1);
            st32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sectors, ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec) - ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) + 1);
            // CUE PREGAP may exist only in the logical disc address space.
            // It must affect READ TOC / lead-out LBA, but must not be
            // subtracted from the image file size.  CCD INDEX 00 is recorded
            // in the image, so it is not treated as an extra pregap here.
            extra_pregap = (long) get_extra_pregap_sectors(trk + (i - 1) * _CDTRK.SIZEOF, trk + i * _CDTRK.SIZEOF);
            real_sectors = ld32(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sectors) & 0xffffffffL;
            if (real_sectors < extra_pregap) {
                return -1;
            }
            real_sectors -= extra_pregap;
            if (fsize < real_sectors * (long) ldu16(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size)) {
                return -1;
            }
            fsize -= real_sectors * (long) ldu16(trk + (i - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size);
        }
        if (fsize % (long) ldu16(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size) != 0L) {
            return -1;
        }
        st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos0) == 0 ? ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos) : ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pos0));
        real_sectors = fsize / (long) ldu16(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sector_size);
        if (real_sectors == 0L) {
            return -1;
        }
        st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec, (int) ((ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) & 0xffffffffL) + real_sectors - 1L));
        st32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.sectors, ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec) - ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.str_sec) + 1);
        return ld32(trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.end_sec) + 1;
    }

    /**
     * イメージファイル内全トラックセクタ長2048byte用
     */
    public static int sec2048_read(int sxsi, long pos, int buf, int size) {
        int cdinfo = 0;
        int fh = 0;
        int rsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = ld32(cdinfo + _CDINFO.fh);
        pos = pos * 2048L + ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
        if (Dosio.file_seek(fh, pos, 0) != pos) {
            return 0xd0;
        }
        while (size != 0) {
            rsize = Integer.compareUnsigned(size, 2048) < 0 ? size : 2048;
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, buf, rsize) != rsize) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
        }
        return 0x00;
    }

    /**
     * イメージファイル内全トラックセクタ長2352byte用
     */
    public static int sec2352_read(int sxsi, long pos, int buf, int size) {
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int rsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = ld32(cdinfo + _CDINFO.fh);
        while (size != 0) {
            fpos = pos * 2352L + 16L + ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
            if (Dosio.file_seek(fh, fpos, 0) != fpos) {
                return 0xd0;
            }
            rsize = Integer.compareUnsigned(size, 2048) < 0 ? size : 2048;
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, buf, rsize) != rsize) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
            pos++;
        }
        return 0x00;
    }

    public static int calcCRC(int buf, int len) {
        int i = 0;
        int crc = 0x00000000;
        for (i = 0; i < len; i++) {
            crc = crc >>> 8 ^ ld32(crcTable + ((crc ^ ldu8(buf + i)) & 0xff) * 4);
        }
        return crc;
    }

    /**
     * イメージファイル内全トラックセクタ長2352byte用(ECCチェック有効)
     */
    public static int sec2352_read_with_ecc(int sxsi, long pos, int buf, int size) {
        final int fp = enter(2640);
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int rsize = 0;
        final int bufedc = fp + 0;
        final int bufecc = fp + 4;
        final int bufdata = fp + 280;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            leave(fp + 2640);
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            leave(fp + 2640);
            return 0x40;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = ld32(cdinfo + _CDINFO.fh);
        while (size != 0) {
            fpos = pos * 2352L + ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
            if (Dosio.file_seek(fh, fpos, 0) != fpos) {
                leave(fp + 2640);
                return 0xd0;
            }
            rsize = 2352;
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, bufdata, rsize) != rsize) {
                leave(fp + 2640);
                return 0xd0;
            }
            Libc.memcpy(buf, bufdata + 16, Integer.compareUnsigned(size, 2048) < 0 ? size : 2048);
            Libc.memcpy(bufedc, bufdata + 16 + 2048, 4);
            Libc.memcpy(bufecc, bufdata + 16 + 2048 + 4 + 8, 276);
            // Check EDC
            if (calcCRC(bufdata, 2064) != (ldu8(bufedc) | ldu8(bufedc + 1) << 8 | ldu8(bufedc + 2) << 16 | ldu8(bufedc + 3) << 24)) {
                // EDC Error
                // TODO: Check ECC
                // sxsi->cdflag_ecc = (sxsi->cdflag_ecc & ~CD_ECC_BITMASK) | CD_ECC_RECOVERED; // ECC recovered
                st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_ERROR);
            }
            rsize = Integer.compareUnsigned(size, 2048) < 0 ? size : 2048;
            buf += rsize;
            size -= rsize;
            pos++;
        }
        leave(fp + 2640);
        return 0x00;
    }

    /**
     * イメージファイル内全トラックセクタ長2448(2352+96)用
     */
    public static int sec2448_read(int sxsi, long pos, int buf, int size) {
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int rsize = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = ld32(cdinfo + _CDINFO.fh);
        while (size != 0) {
            fpos = pos * 2448L + 16L + ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
            if (Dosio.file_seek(fh, fpos, 0) != fpos) {
                return 0xd0;
            }
            rsize = Integer.compareUnsigned(size, 2048) < 0 ? size : 2048;
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, buf, rsize) != rsize) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
            pos++;
        }
        return 0x00;
    }

    /**
     * イメージファイル内セクタ長混在用
     * 非RAW(2048byte)＋Audio(2352byte)等
     */
    public static int sec_read(int sxsi, long pos, int buf, int size) {
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int rsize = 0;
        int i = 0;
        int secs = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = ld32(cdinfo + _CDINFO.fh);
        while (size != 0) {
            fpos = 0L;
            secs = 0;
            for (i = 0; Integer.compareUnsigned(i, ld32(cdinfo + _CDINFO.trks)) < 0; i++) {
                if (Integer.compareUnsigned(ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec), (int) pos) <= 0 && Integer.compareUnsigned((int) pos, ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.end_sec)) <= 0) {
                    fpos += (pos - (secs & 0xffffffffL)) * (long) ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size);
                    if (ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size) != 2048) {
                        fpos += 16L;
                    }
                    break;
                }
                fpos += ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors) * ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size) & 0xffffffffL;
                secs += ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors);
            }
            fpos += ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
            if (Dosio.file_seek(fh, fpos, 0) != fpos) {
                return 0xd0;
            }
            rsize = Integer.compareUnsigned(size, 2048) < 0 ? size : 2048;
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Dosio.file_read(fh, buf, rsize) != rsize) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
            pos++;
        }
        return 0x00;
    }

    public static int cd_reopen(int sxsi) {
        int cdinfo = 0;
        int fh = 0;
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        fh = Dosio.file_open_rb(cdinfo + _CDINFO.path);
        if (fh != 0) {
            st32(cdinfo + _CDINFO.fh, fh);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static void cd_close(int sxsi) {
        int cdinfo = 0;
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        Dosio.file_close(ld32(cdinfo + _CDINFO.fh));
    }

    public static void cd_destroy(int sxsi) {
        if (ld32(sxsi + _SXSIDEV.hdl) != 0) {
            Libc.free(ld32(sxsi + _SXSIDEV.hdl));
            st32(sxsi + _SXSIDEV.hdl, 0);
        }
    }

    public static void set_secread(int sxsi, int trk, int trks) {
        int i = 0;
        int secsize = 0;
        secsize = ldu16(trk + _CDTRK.sector_size);
        for (i = 1; Integer.compareUnsigned(i, trks) < 0; i++) {
            if (secsize != ldu16(trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size)) {
                secsize = 0;
                break;
            }
        }
        if (secsize != 0) {
            switch (secsize) {
            case 2048:
                st32(sxsi + _SXSIDEV.read, fp_sec2048_read);
                break;
            case 2352:
                st32(sxsi + _SXSIDEV.read, fp_sec2352_read_with_ecc);
                // sec2352_read;
                break;
            case 2448:
                st32(sxsi + _SXSIDEV.read, fp_sec2448_read);
                break;
            }
        } else {
            st32(sxsi + _SXSIDEV.read, fp_sec_read);
        }
    }

    /**
     * イメージファイルの実体を開き、各種情報構築
     */
    public static int setsxsidev(int sxsi, int path, int trk, int trks) {
        int fh = 0;
        int totals = 0;
        int cdinfo = 0;
        int mediatype = 0;
        int i = 0;
        L3: {
            L2: {
                L1: {
                    makeCRCTable();
                    // trk、trksは有効な値が設定済みなのが前提
                    if (trk == 0 || trks == 0) {
                        break L3;
                    }
                    fh = Dosio.file_open_rb(path);
                    if (fh == 0) {
                        break L3;
                    }
                    cdinfo = Libc.malloc(_CDINFO.SIZEOF);
                    if (cdinfo == 0) {
                        break L2;
                    }
                    Libc.memset(cdinfo, 0, _CDINFO.SIZEOF);
                    st32(cdinfo + _CDINFO.fh, fh);
                    trks = Integer.compareUnsigned(trks, 100 * _CDTRK.SIZEOF / _CDTRK.SIZEOF - 1) < 0 ? trks : 100 * _CDTRK.SIZEOF / _CDTRK.SIZEOF - 1;
                    Libc.memcpy(cdinfo + _CDINFO.trk, trk, trks * _CDTRK.SIZEOF);
                    if (ld64(sxsi + _SXSIDEV.totals) == (long) (-1)) {
                        totals = set_trkinfo(fh, cdinfo + _CDINFO.trk, trks, 0L);
                        if (totals < 0) {
                            break L1;
                        }
                        st64(sxsi + _SXSIDEV.totals, (long) totals);
                    }
                    // とりあえず
                    mediatype = 0;
                    for (i = 0; Integer.compareUnsigned(i, trks) < 0; i++) {
                        if (ldu8(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.adr_ctl) == 0x14) {
                            mediatype |= Sxsicd_h.SXSIMEDIA_DATA;
                        } else if (ldu8(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.adr_ctl) == 0x10) {
                            mediatype |= Sxsicd_h.SXSIMEDIA_AUDIO;
                        }
                    }
                    // リードアウトトラックを生成
                    st8(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.adr_ctl, Integer.compareUnsigned(trks, 1) >= 0 ? ldu8(cdinfo + _CDINFO.trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.adr_ctl) : 0x10);
                    st8(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.point, 0xaa);
                    // cdinfo->trk[trks].pos		= totals;
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pos, (int) ld64(sxsi + _SXSIDEV.totals));
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pos0, ld32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pos));
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.str_sec, ld32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pos));
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.end_sec, ld32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pos));
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.sectors, 0);
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pregap_sectors, 0);
                    st32(cdinfo + _CDINFO.trk + trks * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, Integer.compareUnsigned(trks, 1) >= 0 ? ld32(cdinfo + _CDINFO.trk + (trks - 1) * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex) : 0);
                    st32(cdinfo + _CDINFO.trks, trks);
                    Milstr.milutf8_ncpy(cdinfo + _CDINFO.path, path, 4096 / 1);
                    st32(sxsi + _SXSIDEV.reopen, fp_cd_reopen);
                    st32(sxsi + _SXSIDEV.close, fp_cd_close);
                    st32(sxsi + _SXSIDEV.destroy, fp_cd_destroy);
                    st32(sxsi + _SXSIDEV.hdl, cdinfo);
                    // sxsi->totals		= totals;
                    st16(sxsi + _SXSIDEV.cylinders, (int) ((ld64(sxsi + _SXSIDEV.totals) + (long) (17 * 8) - 1L) / (long) (17 * 8)) & 0xffff);
                    st16(sxsi + _SXSIDEV.size, 2048);
                    st8(sxsi + _SXSIDEV.sectors, 8);
                    st8(sxsi + _SXSIDEV.surfaces, 17);
                    st32(sxsi + _SXSIDEV.headersize, 0);
                    st8(sxsi + _SXSIDEV.mediatype, mediatype & 0xff);
                    return Common_h.SUCCESS;
                }
                Libc.free(cdinfo);
            }
            Dosio.file_close(fh);
        }
        return Common_h.FAILURE;
    }
}
