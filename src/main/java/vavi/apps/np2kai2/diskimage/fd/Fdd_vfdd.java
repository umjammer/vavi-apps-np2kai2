// ported from np2kai: diskimage/fd/fdd_vfdd.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._VFDDINFO;
import vavi.apps.np2kai2.struct._VFDD_HEAD;
import vavi.apps.np2kai2.struct._VFDD_ID;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.fdinfo;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_vfdd.c
 */
@SuppressWarnings("unused")
public final class Fdd_vfdd {

    private Fdd_vfdd() {}

    public static final int vfdd_verID_100 = alloc(8, 4);
    public static final int vfdd_verID_101 = alloc(8, 4);

    public static final int fp_fdd_read_vfdd = fn((Fn.I_I) Fdd_vfdd::fdd_read_vfdd);
    public static final int fp_fdd_readid_vfdd = fn((Fn.I_I) Fdd_vfdd::fdd_readid_vfdd);
    public static final int fp_fdd_write_vfdd = fn((Fn.I_I) Fdd_vfdd::fdd_write_vfdd);

    /** initial values of the static data */
    public static void init_() {
        init8(vfdd_verID_100, 'V', 'F', 'D', '1', '.', '0', '0', 0x00);
        init8(vfdd_verID_101, 'V', 'F', 'D', '1', '.', '0', '1', 0x00);
    }

    public static int fdd_set_vfdd(int fdd, int fdd_fn, int fname, int ro) {
        int sec_vfdd = 0;
        int attr = 0;
        int fh = 0;
        int rsize = 0;
        int i = 0;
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
        rsize = Dosio.file_read(fh, fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head, Fdd_head_vfdd_h.VFDD_HEADERSIZE);
        // VFDDヘッダ読込
        Dosio.file_close(fh);
        if (rsize != Fdd_head_vfdd_h.VFDD_HEADERSIZE) {
            return Common_h.FAILURE;
        }
        // バージョンＩＤチェック
        if (Libc.memcmp(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head + _VFDD_HEAD.verID, vfdd_verID_100, 8) != 0) {
            if (Libc.memcmp(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head + _VFDD_HEAD.verID, vfdd_verID_101, 8) != 0) {
                // 1.01もとりあえず対象に(kaiF)
                return Common_h.FAILURE;
            }
        }
        st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_VFDD);
        st8(fdd + _FDDFILE.protect, (attr & 0x01) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
        if ((ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head + _VFDD_HEAD.write_protect) | ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head + _VFDD_HEAD.write_protect + 1) << 8) != 0) {
            st8(fdd + _FDDFILE.protect, 1 == 1 ? 1 : 0);
        }
        // 最大値入れて平気？
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks, Fdd_head_vfdd_h.VFDD_TRKMAX);
        st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors, Fdd_head_vfdd_h.VFDD_SECMAX);
        sec_vfdd = fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id;
        // ディスクアクセス時用に各セクタのオフセットを算出
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_vfdd_h.VFDD_TRKMAX * Fdd_head_vfdd_h.VFDD_SECMAX) < 0; i++) {
            if (ldu8(sec_vfdd + _VFDD_ID.C) != 0xff) {
                st32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + ((ldu8(sec_vfdd + _VFDD_ID.C) << 1) + ldu8(sec_vfdd + _VFDD_ID.H)) * 104 + (ldu8(sec_vfdd + _VFDD_ID.R) - 1) * 4, ldu8(sec_vfdd + _VFDD_ID.dataPoint) | ldu8(sec_vfdd + _VFDD_ID.dataPoint + 1) << 8 | ldu8(sec_vfdd + _VFDD_ID.dataPoint + 2) << 16 | ldu8(sec_vfdd + _VFDD_ID.dataPoint + 3) << 24);
            }
            sec_vfdd += _VFDD_ID.SIZEOF;
        }
        // 先頭格納セクタを見て決め打ち
        // …2DD/2HD混在フォーマットでまずい気がする
        sec_vfdd = fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id;
        if (ldu8(sec_vfdd + _VFDD_ID.flHD) != 0) {
            // 1.2M
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 0);
            sec_vfdd = fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + 17 * _VFDD_ID.SIZEOF;
            if (ldu8(sec_vfdd + _VFDD_ID.flMF) == 0x01 && ldu8(sec_vfdd + _VFDD_ID.flHD) == 0x01) {
                // 1.44M(暫定)
                st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 1);
            }
        } else {
            // 640K
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 0);
        }
        // 処理関数群を登録
        st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
        st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
        st32(fdd_fn + _FDDFUNC.seek, Fddfile.fp_fdd_seek_common);
        st32(fdd_fn + _FDDFUNC.seeksector, Fddfile.fp_fdd_seeksector_common);
        st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_vfdd);
        st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_vfdd);
        st32(fdd_fn + _FDDFUNC.readid, fp_fdd_readid_vfdd);
        st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formatinit, Fddfile.fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
        st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
        return Common_h.SUCCESS;
    }

    public static int fdd_read_vfdd(int fdd) {
        int hdl = 0;
        int trk = 0;
        int sec = 0;
        int secR = 0;
        int secsize = 0;
        int seekp = 0;
        int i = 0;
        Fddfile.fddlasterror = 0x00;
        if (Fddfile.fdd_seeksector_common(fdd) != 0) {
            return Common_h.FAILURE;
        }
        trk = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        sec = ldu8(Iocore.fdc + _FDC.R) - 1;
        secR = 0xff;
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_vfdd_h.VFDD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + i * _VFDD_ID.SIZEOF + _VFDD_ID.R) == ldu8(Iocore.fdc + _FDC.R)) {
                secR = i;
                break;
            }
        }
        if (secR == 0xff) {
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) != ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.N)) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_VFDD) {
            secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.N);
            // seekp = (long)fdd->inf.vfdd.ptr[trk][sec];
            if (ld32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + trk * 104 + sec * 4) == 0xffffffff || ld32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + trk * 104 + sec * 4) == 0x00000000) {
                Libc.memset(Iocore.fdc + _FDC.buf, ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.D), secsize);
            } else {
                seekp = ld32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + trk * 104 + sec * 4);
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
            }
        } else {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    public static int fdd_write_vfdd(int fdd) {
        int hdl = 0;
        int trk = 0;
        int sec = 0;
        int secR = 0;
        int secsize = 0;
        int seekp = 0;
        int i = 0;
        Fddfile.fddlasterror = 0x00;
        if (Fddfile.fdd_seeksector_common(fdd) != 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            return Common_h.FAILURE;
        }
        trk = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        sec = ldu8(Iocore.fdc + _FDC.R) - 1;
        secR = 0xff;
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_vfdd_h.VFDD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + i * _VFDD_ID.SIZEOF + _VFDD_ID.R) == ldu8(Iocore.fdc + _FDC.R)) {
                secR = i;
                break;
            }
        }
        if (secR == 0xff) {
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) != ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.N)) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_VFDD) {
            hdl = Dosio.file_open(fdd + _FDDFILE.fname);
            if (hdl == 0) {
                Fddfile.fddlasterror = 0xc0;
                return Common_h.FAILURE;
            }
            secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.N);
            seekp = ld32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + trk * 104 + sec * 4);
            if (seekp == -1 || seekp == 0) {
                int fdsize = 0;
                fdsize = (int) Dosio.file_getsize(hdl);
                st8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.dataPoint, fdsize & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.dataPoint + 1, fdsize >>> 8 & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.dataPoint + 2, fdsize >>> 16 & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + secR * _VFDD_ID.SIZEOF + _VFDD_ID.dataPoint + 3, fdsize >>> 24);
                st32(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.ptr + trk * 104 + sec * 4, fdsize);
                Dosio.file_seek(hdl, 0L, 0);
                Dosio.file_write(hdl, fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.head, Fdd_head_vfdd_h.VFDD_HEADERSIZE);
                seekp = fdsize;
            }
            if (Dosio.file_seek(hdl, (long) seekp, 0) != (long) seekp || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, secsize) != secsize) {
                Dosio.file_close(hdl);
                Fddfile.fddlasterror = 0xc0;
                return Common_h.FAILURE;
            }
            Dosio.file_close(hdl);
        } else {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    public static int fdd_readid_vfdd(int fdd) {
        int trk = 0;
        int sec = 0;
        int i = 0;
        Fddfile.fddlasterror = 0x00;
        if (ldu8(Iocore.fdc + _FDC.mf) == 0 || ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm) || ldu8(Iocore.fdc + _FDC.crcn) >= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors)) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
        st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.hd));
        st8(Iocore.fdc + _FDC.R, st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.crcn) + 1 & 0xff));
        trk = (ldu8(Iocore.fdc + _FDC.C) << 1) + ldu8(Iocore.fdc + _FDC.H);
        sec = 0xff;
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_vfdd_h.VFDD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + i * _VFDD_ID.SIZEOF + _VFDD_ID.R) == ldu8(Iocore.fdc + _FDC.R)) {
                sec = i;
                break;
            }
        }
        if (sec == 0xff) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        st8(Iocore.fdc + _FDC.N, ldu8(fdd + _FDDFILE.inf + fdinfo.vfdd + _VFDDINFO.id + trk * (26 * _VFDD_ID.SIZEOF) + sec * _VFDD_ID.SIZEOF + _VFDD_ID.N));
        return Common_h.SUCCESS;
    }
}
