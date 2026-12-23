// ported from np2kai: diskimage/fd/fdd_xdf.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct.FDIHDR;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.fdinfo;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_xdf.c
 */
@SuppressWarnings("unused")
public final class Fdd_xdf {

    private Fdd_xdf() {}

    /**
     * BKDSK(DD6)、BKDSK(DDB)判定用
     * static const OEMCHAR str_dd6[] = OEMTEXT("dd6");	//
     * 未使用なのでコメント(kai9)
     */
    public static final int str_ddb = alloc(4, 4);
    public static final int supportxdf = alloc(14 * _XDFINFO.SIZEOF, 4);

    public static final int fp_fdd_formatinit_xdf = fn((Fn.I_I) Fdd_xdf::fdd_formatinit_xdf);
    public static final int fp_fdd_read_xdf = fn((Fn.I_I) Fdd_xdf::fdd_read_xdf);
    public static final int fp_fdd_write_xdf = fn((Fn.I_I) Fdd_xdf::fdd_write_xdf);

    /** initial values of the static data */
    public static void init_() {
        stz(str_ddb, "ddb");
        st8(supportxdf + _XDFINFO.tracks, 160);
        st8(supportxdf + _XDFINFO.sectors, 15);
        st8(supportxdf + _XDFINFO.n, 2);
        st8(supportxdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 1 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 154);
        st8(supportxdf + 1 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 1 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 1 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 2 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 2 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 18);
        st8(supportxdf + 2 * _XDFINFO.SIZEOF + _XDFINFO.n, 2);
        st8(supportxdf + 2 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 2 * _XDFINFO.SIZEOF + _XDFINFO.rpm, 1);
        st8(supportxdf + 3 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 3 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 21);
        st8(supportxdf + 3 * _XDFINFO.SIZEOF + _XDFINFO.n, 2);
        st8(supportxdf + 3 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 3 * _XDFINFO.SIZEOF + _XDFINFO.rpm, 1);
        st8(supportxdf + 4 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 154);
        st8(supportxdf + 4 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 26);
        st8(supportxdf + 4 * _XDFINFO.SIZEOF + _XDFINFO.n, 1);
        st8(supportxdf + 4 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 5 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 154);
        st8(supportxdf + 5 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 9);
        st8(supportxdf + 5 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 5 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 6 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 6 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 6 * _XDFINFO.SIZEOF + _XDFINFO.n, 2);
        st8(supportxdf + 6 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st8(supportxdf + 7 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 7 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 9);
        st8(supportxdf + 7 * _XDFINFO.SIZEOF + _XDFINFO.n, 2);
        st8(supportxdf + 7 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st8(supportxdf + 8 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 8 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 16);
        st8(supportxdf + 8 * _XDFINFO.SIZEOF + _XDFINFO.n, 1);
        st8(supportxdf + 8 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st32(supportxdf + 9 * _XDFINFO.SIZEOF + _XDFINFO.headersize, 256);
        st8(supportxdf + 9 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 154);
        st8(supportxdf + 9 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 9 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 9 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st32(supportxdf + 10 * _XDFINFO.SIZEOF + _XDFINFO.headersize, 256);
        st8(supportxdf + 10 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 154);
        st8(supportxdf + 10 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 26);
        st8(supportxdf + 10 * _XDFINFO.SIZEOF + _XDFINFO.n, 1);
        st8(supportxdf + 10 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 11 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 156);
        st8(supportxdf + 11 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 11 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 11 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 12 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 158);
        st8(supportxdf + 12 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 12 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 12 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportxdf + 13 * _XDFINFO.SIZEOF + _XDFINFO.tracks, 160);
        st8(supportxdf + 13 * _XDFINFO.SIZEOF + _XDFINFO.sectors, 8);
        st8(supportxdf + 13 * _XDFINFO.SIZEOF + _XDFINFO.n, 3);
        st8(supportxdf + 13 * _XDFINFO.SIZEOF + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
    }

    /**
     * BRESULT fddxdf_set(FDDFILE fdd, const OEMCHAR *fname, int ro) {
     */
    public static int fdd_set_xdf(int fdd, int fdd_fn, int fname, int ro) {
        int xdf = 0;
        int attr = 0;
        int fh = 0;
        int fdsize = 0;
        int size = 0;
        int p = 0;
        // BKDSK(DD6) or BKDSK(DDB)判定用
        attr = Dosio.file_attr(fname);
        if ((attr & 0x18) != 0) {
            return Common_h.FAILURE;
        }
        if (ro == 0) {
            if ((attr & Dosio_h.FILEATTR_READONLY) != 0) {
                ro = 1;
            }
        }
        if (ro != 0) {
            fh = Dosio.file_open_rb(fname);
        } else {
            fh = Dosio.file_open(fname);
        }
        if (fh == 0) {
            return Common_h.FAILURE;
        }
        fdsize = (int) Dosio.file_getsize(fh);
        Dosio.file_close(fh);
        p = Dosio.file_getext(fname);
        // BKDSK(DD6) or BKDSK(DDB)判定用
        xdf = supportxdf;
        while (xdf < supportxdf + 14 * _XDFINFO.SIZEOF) {
            size = ldu8(xdf + _XDFINFO.tracks);
            size *= ldu8(xdf + _XDFINFO.sectors);
            size <<= 7 + ldu8(xdf + _XDFINFO.n);
            // ヘッダサイズを考慮するように
            size += ld32(xdf + _XDFINFO.headersize);
            if (size == fdsize) {
                // BKDSK(DD6)とBKDSK(DDB)が同一サイズのため、拡張子で判定
                if (Milstr.milutf8_cmp(p, str_ddb) == 0 && ldu8(xdf + _XDFINFO.sectors) == 8) {
                    xdf += _XDFINFO.SIZEOF;
                    continue;
                }
                st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_BETA);
                st8(fdd + _FDDFILE.protect, (attr & 1) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
                copy(fdd + _FDDFILE.inf + fdinfo.xdf, xdf, _XDFINFO.SIZEOF);
                // 処理関数群を登録(kai9)
                st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
                // fdd_fn->diskaccess	= fdd_diskaccess_xdf;
                // fdd_fn->seek		= fdd_seek_xdf;
                // fdd_fn->seeksector	= fdd_seeksector_xdf;
                st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
                st32(fdd_fn + _FDDFUNC.seek, Fddfile.fp_fdd_seek_common);
                st32(fdd_fn + _FDDFUNC.seeksector, Fddfile.fp_fdd_seeksector_common);
                st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_xdf);
                st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_xdf);
                // fdd_fn->readid		= fdd_readid_xdf;
                st32(fdd_fn + _FDDFUNC.readid, Fddfile.fp_fdd_readid_common);
                st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
                st32(fdd_fn + _FDDFUNC.formatinit, fp_fdd_formatinit_xdf);
                // 170107 to support format command
                st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
                st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
                return Common_h.SUCCESS;
            }
            xdf += _XDFINFO.SIZEOF;
        }
        return Common_h.FAILURE;
    }

    /**
     * こっそり対応したりして
     * BRESULT fddxdf_setfdi(FDDFILE fdd, const OEMCHAR *fname, int ro) {
     */
    public static int fdd_set_fdi(int fdd, int fdd_fn, int fname, int ro) {
        final int fp = enter(32);
        int attr = 0;
        int fh = 0;
        int fdsize = 0;
        int r = 0;
        final int fdi = fp + 0;
        int fddtype = 0;
        int headersize = 0;
        int size = 0;
        int sectors = 0;
        int surfaces = 0;
        int cylinders = 0;
        int n = 0;
        int disktype = 0;
        int rpm = 0;
        attr = Dosio.file_attr(fname);
        if ((attr & 0x18) != 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        fdsize = 0;
        r = 0;
        if (ro == 0) {
            if ((attr & Dosio_h.FILEATTR_READONLY) != 0) {
                ro = 1;
            }
        }
        if (ro != 0) {
            fh = Dosio.file_open_rb(fname);
        } else {
            fh = Dosio.file_open(fname);
        }
        if (fh != 0) {
            fdsize = (int) Dosio.file_getsize(fh);
            r = Dosio.file_read(fh, fdi, FDIHDR.SIZEOF);
            Dosio.file_close(fh);
        }
        if (r != FDIHDR.SIZEOF) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        fddtype = ldu8(fdi + FDIHDR.fddtype) | ldu8(fdi + FDIHDR.fddtype + 1) << 8 | ldu8(fdi + FDIHDR.fddtype + 2) << 16 | ldu8(fdi + FDIHDR.fddtype + 3) << 24;
        headersize = ldu8(fdi + FDIHDR.headersize) | ldu8(fdi + FDIHDR.headersize + 1) << 8 | ldu8(fdi + FDIHDR.headersize + 2) << 16 | ldu8(fdi + FDIHDR.headersize + 3) << 24;
        size = ldu8(fdi + FDIHDR.sectorsize) | ldu8(fdi + FDIHDR.sectorsize + 1) << 8 | ldu8(fdi + FDIHDR.sectorsize + 2) << 16 | ldu8(fdi + FDIHDR.sectorsize + 3) << 24;
        sectors = ldu8(fdi + FDIHDR.sectors) | ldu8(fdi + FDIHDR.sectors + 1) << 8 | ldu8(fdi + FDIHDR.sectors + 2) << 16 | ldu8(fdi + FDIHDR.sectors + 3) << 24;
        surfaces = ldu8(fdi + FDIHDR.surfaces) | ldu8(fdi + FDIHDR.surfaces + 1) << 8 | ldu8(fdi + FDIHDR.surfaces + 2) << 16 | ldu8(fdi + FDIHDR.surfaces + 3) << 24;
        cylinders = ldu8(fdi + FDIHDR.cylinders) | ldu8(fdi + FDIHDR.cylinders + 1) << 8 | ldu8(fdi + FDIHDR.cylinders + 2) << 16 | ldu8(fdi + FDIHDR.cylinders + 3) << 24;
        if ((size & size - 1) != 0 || (size & 0x7f80) == 0 || sectors == 0 || Integer.compareUnsigned(sectors, 256) >= 0 || surfaces != 2 || cylinders == 0 || Integer.compareUnsigned(cylinders, 128) >= 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (fdsize != headersize + size * sectors * surfaces * cylinders) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        size >>>= 8;
        n = 0;
        while (size != 0) {
            size >>>= 1;
            n = n + 1 & 0xff;
        }
        disktype = Fddfile_h.DISKTYPE_2HD;
        rpm = 0;
        switch (fddtype & 0xf0) {
        case 0x10:
        case 0x70:
        case 0xf0:
            disktype = Fddfile_h.DISKTYPE_2DD;
            break;
        case 0x30:
        case 0xb0:
            rpm = 1;
            break;
        case 0x50:
        case 0xd0:
            disktype = Fddfile_h.DISKTYPE_2D;
            break;
        case 0x90:
            break;
        default:
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_BETA);
        st8(fdd + _FDDFILE.protect, (attr & 1) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
        st32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize, headersize);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks, cylinders * 2 & 0xff);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors, sectors & 0xff);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n, n);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, disktype);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, rpm);
        // 処理関数群を登録(kai9)
        st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
        st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
        st32(fdd_fn + _FDDFUNC.seek, Fddfile.fp_fdd_seek_common);
        st32(fdd_fn + _FDDFUNC.seeksector, Fddfile.fp_fdd_seeksector_common);
        st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_xdf);
        st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_xdf);
        st32(fdd_fn + _FDDFUNC.readid, Fddfile.fp_fdd_readid_common);
        st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formatinit, fp_fdd_formatinit_xdf);
        // 170107 modified to work on Windows 9x/2000
        st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
        st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fddxdf_read(FDDFILE fdd) {
     */
    public static int fdd_read_xdf(int fdd) {
        int hdl = 0;
        int seekp = 0;
        int secsize = 0;
        Fddfile.fddlasterror = 0x00;
        // if (fddxdf_seeksector(fdd)) {
        if (Fddfile.fdd_seeksector_common(fdd) != 0) {
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n)) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        // * 170101 ST modified to work on Windows 9x/2000 form ... * /
        // if (fdc.eot < fdd->inf.xdf.sectors) {
        // fddlasterror = 0xc0;
        // return(FAILURE);
        // }
        // * 170101 ST modified to work on Windows 9x/2000 ... to * /
        seekp = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        seekp *= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors);
        seekp += ldu8(Iocore.fdc + _FDC.R) - 1;
        seekp <<= 7 + ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
        seekp = seekp + ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize);
        secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(hdl, (long) seekp, 0) != (long) seekp || Dosio.file_read(hdl, Iocore.fdc + _FDC.buf, secsize) != secsize) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fddxdf_write(FDDFILE fdd) {
     */
    public static int fdd_write_xdf(int fdd) {
        int hdl = 0;
        int seekp = 0;
        int secsize = 0;
        Fddfile.fddlasterror = 0x00;
        // if (fddxdf_seeksector(fdd)) {
        if (Fddfile.fdd_seeksector_common(fdd) != 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n)) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        // 170101 ST modified to work on Windows 9x/2000 form ...
        if (ldu8(Iocore.fdc + _FDC.eot) > ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors)) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        // 170101 ST modified to work on Windows 9x/2000 ... to
        seekp = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        seekp *= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors);
        seekp += ldu8(Iocore.fdc + _FDC.R) - 1;
        seekp <<= 7 + ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
        seekp = seekp + ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize);
        secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(hdl, (long) seekp, 0) != (long) seekp || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, secsize) != secsize) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    /**
     * 170107 modified to work on Windows 9x/2000 form ...
     * 実装補足
     * 先頭からのオフセット値は単純にトラック数ｘ1トラック当たりのセクタ数ｘセクタサイズ
     * で行っているため、トラックごとに異なるセクタ構造を持つフォーマットには対応できません
     * 元々ファイルのデータ構造的にサポートできません
     */
    public static int fdd_formatinit_xdf(int fdd) {
        final int fp = enter(32);
        int hdl = 0;
        final int fdi = fp + 0;
        int fddtype = 0;
        int cylinders = 0;
        int seekp = 0;
        int size = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        size = (128 << ldu8(Iocore.fdc + _FDC.N)) * ldu8(Iocore.fdc + _FDC.sc);
        seekp = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        seekp = seekp * size;
        seekp = seekp + ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize);
        Libc.memset(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.d), size);
        if (Dosio.file_seek(hdl, (long) seekp, 0) != (long) seekp || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, size) != size) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (seekp == ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize)) {
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
            cylinders = 77;
            switch (ldu8(Iocore.fdc + _FDC.N)) {
            case 1:
                fddtype = 0x10;
                break;
            case 2:
                fddtype = 0x30;
                if (ldu8(Iocore.fdc + _FDC.sc) < 10) {
                    fddtype = 0x70;
                    st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
                } else if (ldu8(Iocore.fdc + _FDC.sc) < 18) {
                    fddtype = 0x90;
                }
                cylinders = 80;
                break;
            default:
                fddtype = 0x90;
                break;
            }
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks, cylinders * 2 & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors, ldu8(Iocore.fdc + _FDC.sc));
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n, ldu8(Iocore.fdc + _FDC.N));
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)));
            if (ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize) != 0) {
                // for FDI
                if (Dosio.file_seek(hdl, 0L, 0) == 0L && Dosio.file_read(hdl, fdi, FDIHDR.SIZEOF) == FDIHDR.SIZEOF) {
                    if (ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize) == (ldu8(fdi + FDIHDR.headersize) | ldu8(fdi + FDIHDR.headersize + 1) << 8 | ldu8(fdi + FDIHDR.headersize + 2) << 16 | ldu8(fdi + FDIHDR.headersize + 3) << 24)) {
                        st8(fdi + FDIHDR.fddtype, fddtype & 0xff);
                        st8(fdi + FDIHDR.fddtype + 1, fddtype >>> 8 & 0xff);
                        st8(fdi + FDIHDR.fddtype + 2, fddtype >>> 16 & 0xff);
                        st8(fdi + FDIHDR.fddtype + 3, fddtype >>> 24);
                        st8(fdi + FDIHDR.fddsize, size * cylinders * 2 & 0xff);
                        st8(fdi + FDIHDR.fddsize + 1, size * cylinders * 2 >>> 8 & 0xff);
                        st8(fdi + FDIHDR.fddsize + 2, size * cylinders * 2 >>> 16 & 0xff);
                        st8(fdi + FDIHDR.fddsize + 3, size * cylinders * 2 >>> 24);
                        st8(fdi + FDIHDR.sectorsize, 128 << ldu8(Iocore.fdc + _FDC.N) & 0xff);
                        st8(fdi + FDIHDR.sectorsize + 1, 128 << ldu8(Iocore.fdc + _FDC.N) >> 8 & 0xff);
                        st8(fdi + FDIHDR.sectorsize + 2, 128 << ldu8(Iocore.fdc + _FDC.N) >> 16 & 0xff);
                        st8(fdi + FDIHDR.sectorsize + 3, 128 << ldu8(Iocore.fdc + _FDC.N) >> 24 & 0xff);
                        st8(fdi + FDIHDR.sectors, ldu8(Iocore.fdc + _FDC.sc));
                        st8(fdi + FDIHDR.sectors + 1, ldu8(Iocore.fdc + _FDC.sc) >> 8);
                        st8(fdi + FDIHDR.sectors + 2, ldu8(Iocore.fdc + _FDC.sc) >> 16);
                        st8(fdi + FDIHDR.sectors + 3, ldu8(Iocore.fdc + _FDC.sc) >> 24);
                        st8(fdi + FDIHDR.surfaces, 2);
                        st8(fdi + FDIHDR.surfaces + 1, 2 >> 8);
                        st8(fdi + FDIHDR.surfaces + 2, 2 >> 16);
                        st8(fdi + FDIHDR.surfaces + 3, 2 >> 24);
                        st8(fdi + FDIHDR.cylinders, cylinders & 0xff);
                        st8(fdi + FDIHDR.cylinders + 1, cylinders >>> 8 & 0xff);
                        st8(fdi + FDIHDR.cylinders + 2, cylinders >>> 16 & 0xff);
                        st8(fdi + FDIHDR.cylinders + 3, cylinders >>> 24);
                        Dosio.file_seek(hdl, 0L, 0);
                        Dosio.file_write(hdl, fdi, FDIHDR.SIZEOF);
                    }
                }
            }
            // trim media image
            seekp = ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks) * size + ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize);
            Dosio.file_seek(hdl, (long) seekp, 0);
            Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, 0);
        }
        Dosio.file_close(hdl);
        Fddfile.fddlasterror = 0x00;
        leave(fp + 32);
        return Common_h.SUCCESS;
    }
}
