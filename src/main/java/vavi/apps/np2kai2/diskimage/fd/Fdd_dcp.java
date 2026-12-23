// ported from np2kai: diskimage/fd/fdd_dcp.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct._DCPHEAD;
import vavi.apps.np2kai2.struct._DCPINFO;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.__DCPINFO;
import vavi.apps.np2kai2.struct.fdinfo;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_dcp.c
 */
@SuppressWarnings("unused")
public final class Fdd_dcp {

    private Fdd_dcp() {}

    /**
     * 全トラック格納イメージチェック用
     */
    public static final int supportdcp = alloc(9 * __DCPINFO.SIZEOF, 4);

    public static final int fp_fdd_read_dcp = fn((Fn.I_I) Fdd_dcp::fdd_read_dcp);
    public static final int fp_fdd_write_dcp = fn((Fn.I_I) Fdd_dcp::fdd_write_dcp);

    /** initial values of the static data */
    public static void init_() {
        st8(supportdcp + __DCPINFO.mediatype, 0x01);
        st32(supportdcp + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + __DCPINFO.xdf + _XDFINFO.tracks, 154);
        st8(supportdcp + __DCPINFO.xdf + _XDFINFO.sectors, 8);
        st8(supportdcp + __DCPINFO.xdf + _XDFINFO.n, 3);
        st8(supportdcp + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x02);
        st32(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 160);
        st8(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 15);
        st8(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 2);
        st8(supportdcp + 1 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x03);
        st32(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 160);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 18);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 2);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportdcp + 2 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.rpm, 1);
        st8(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x04);
        st32(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 160);
        st8(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 8);
        st8(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 2);
        st8(supportdcp + 3 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st8(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x05);
        st32(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 160);
        st8(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 9);
        st8(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 2);
        st8(supportdcp + 4 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st8(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x08);
        st32(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 154);
        st8(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 9);
        st8(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 3);
        st8(supportdcp + 5 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x11);
        st32(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 154);
        st8(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 26);
        st8(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 1);
        st8(supportdcp + 6 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
        st8(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x19);
        st32(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 160);
        st8(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 16);
        st8(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 1);
        st8(supportdcp + 7 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
        st8(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.mediatype, 0x21);
        st32(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.headersize, 162);
        st8(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.tracks, 154);
        st8(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.sectors, 26);
        st8(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.n, 1);
        st8(supportdcp + 8 * __DCPINFO.SIZEOF + __DCPINFO.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
    }

    public static int fdd_set_dcp(int fdd, int fdd_fn, int fname, int ro) {
        int dcp = 0;
        int attr = 0;
        int fh = 0;
        int fdsize = 0;
        int size = 0;
        int rsize = 0;
        int tracksize = 0;
        int trackptr = 0;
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
        fdsize = (int) Dosio.file_getsize(fh);
        rsize = Dosio.file_read(fh, fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head, Fdd_head_dcp_h.DCP_HEADERSIZE);
        // DCPヘッダ読込
        Dosio.file_close(fh);
        if (rsize != Fdd_head_dcp_h.DCP_HEADERSIZE) {
            return Common_h.FAILURE;
        }
        // 全トラック格納イメージチェック
        dcp = supportdcp;
        while (dcp < supportdcp + 9 * __DCPINFO.SIZEOF) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == ldu8(dcp + __DCPINFO.mediatype)) {
                if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.alltrackflg) == 0x01) {
                    // 全トラック格納フラグが0x01の場合、ファイルサイズチェック
                    size = ldu8(dcp + __DCPINFO.xdf + _XDFINFO.tracks);
                    size *= ldu8(dcp + __DCPINFO.xdf + _XDFINFO.sectors);
                    size <<= 7 + ldu8(dcp + __DCPINFO.xdf + _XDFINFO.n);
                    size += ld32(dcp + __DCPINFO.xdf + _XDFINFO.headersize);
                    if (size != fdsize) {
                        return Common_h.FAILURE;
                    }
                }
                st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_DCP);
                st8(fdd + _FDDFILE.protect, (attr & 0x01) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
                copy(fdd + _FDDFILE.inf + fdinfo.xdf, dcp + __DCPINFO.xdf, _XDFINFO.SIZEOF);
                // ディスクアクセス時用に各トラックのオフセットを算出
                tracksize = ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors) * (128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n));
                // trackptr = 0;
                trackptr = Fdd_head_dcp_h.DCP_HEADERSIZE;
                for (i = 0; Integer.compareUnsigned(i, ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks)) < 0; i++) {
                    if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + i) == 0x01 || ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.alltrackflg) == 0x01) {
                        // トラックデータが存在する(trackmap[i] = 0x01)
                        // or 全トラック格納フラグが0x01
                        st32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4, trackptr);
                        if (i == 0 && ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == Fdd_head_dcp_h.DCP_DISK_2HD_BAS) {
                            trackptr += Integer.divideUnsigned(tracksize, 2);
                        } else {
                            trackptr += tracksize;
                        }
                    } else {
                        // イメージファイル上に存在しないトラック
                        st32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4, 0);
                    }
                }
                // 処理関数群を登録
                // ※read、write以外は構造体の小細工でxdf系と共用
                st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
                st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
                st32(fdd_fn + _FDDFUNC.seek, Fddfile.fp_fdd_seek_common);
                st32(fdd_fn + _FDDFUNC.seeksector, Fddfile.fp_fdd_seeksector_common);
                st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_dcp);
                st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_dcp);
                st32(fdd_fn + _FDDFUNC.readid, Fddfile.fp_fdd_readid_common);
                st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
                st32(fdd_fn + _FDDFUNC.formatinit, Fddfile.fp_fdd_dummy_xxx);
                st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
                st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
                return Common_h.SUCCESS;
            }
            dcp += __DCPINFO.SIZEOF;
        }
        return Common_h.FAILURE;
    }

    public static int fdd_read_dcp(int fdd) {
        int hdl = 0;
        int track = 0;
        int secsize = 0;
        int seekp = 0;
        Fddfile.fddlasterror = 0x00;
        if (Fddfile.fdd_seeksector_common(fdd) != 0) {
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
        track = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
        if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == Fdd_head_dcp_h.DCP_DISK_2HD_BAS && track == 0) {
            // BASIC-2HD、track 0用小細工
            secsize = Integer.divideUnsigned(secsize, 2);
        }
        if (ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_BETA || ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_DCP && ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + track) == 0x01 || ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_DCP && ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.alltrackflg) == 0x01) {
            seekp = ldu8(Iocore.fdc + _FDC.R) - 1;
            seekp <<= 7 + ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == Fdd_head_dcp_h.DCP_DISK_2HD_BAS && track == 0) {
                // BASIC-2HD、track 0用小細工
                seekp /= 2;
            }
            seekp = seekp + ld32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + track * 4);
            // seekp += fdd->inf.xdf.headersize;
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
        } else {
            // ファイル上にデータの存在しないセクタは0xE5で埋めて返す
            // ※DCUだと違う？
            Libc.memset(Iocore.fdc + _FDC.buf, 0xe5, secsize);
        }
        // if (fdd->inf.dcp.ptr[track] == 0) {
        // ファイル上にデータの存在しないセクタは0xE5で埋めて返す
        // ※DCUだと違う？
        // BASIC-2HD、track 0用小細工
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    public static int makenewtrack_dcp(int fdd) {
        final int fp = enter(1024);
        int hdl = 0;
        // UINT	curtrack;
        int newtrack = 0;
        int tracksize = 0;
        int length = 0;
        int size = 0;
        int rsize = 0;
        // int		t;
        final int tmp = fp + 0;
        // UINT32	cur;
        int i = 0;
        int ptr = 0;
        int fdsize = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        fdsize = (int) Dosio.file_getsize(hdl);
        newtrack = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        tracksize = ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors) * (128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n));
        if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == Fdd_head_dcp_h.DCP_DISK_2HD_BAS && newtrack == 0) {
            tracksize = Integer.divideUnsigned(tracksize, 2);
        }
        // ずらし始めるオフセット取得
        ptr = 0;
        for (i = newtrack; i < Fdd_head_dcp_h.DCP_TRACKMAX; i++) {
            if (ld32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4) != 0) {
                ptr = ld32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4);
                break;
            }
        }
        if (ptr != 0) {
            // ptr += fdd->inf.xdf.headersize;
            length = fdsize - ptr;
            while (length != 0) {
                if (Integer.compareUnsigned(length, 1024) >= 0) {
                    size = 1024;
                } else {
                    size = length;
                }
                length -= size;
                Dosio.file_seek(hdl, (ptr & 0xffffffffL) + (length & 0xffffffffL), 0);
                rsize = Dosio.file_read(hdl, tmp, size);
                Dosio.file_seek(hdl, (ptr & 0xffffffffL) + (length & 0xffffffffL) + (tracksize & 0xffffffffL), 0);
                Dosio.file_write(hdl, tmp, rsize);
            }
            // 各トラックのオフセット再計算
            st32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + newtrack * 4, ptr);
            ptr += tracksize;
            for (i = newtrack + 1; i < Fdd_head_dcp_h.DCP_TRACKMAX; i++) {
                if (ld32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4) != 0) {
                    st32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + i * 4, ptr);
                    ptr += tracksize;
                }
            }
        } else {
            if (Integer.compareUnsigned(newtrack, Fdd_head_dcp_h.DCP_TRACKMAX) >= 0) {
                Dosio.file_close(hdl);
                leave(fp + 1024);
                return Common_h.FAILURE;
            }
            st32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + newtrack * 4, fdsize);
        }
        Dosio.file_close(hdl);
        leave(fp + 1024);
        return Common_h.SUCCESS;
    }

    public static int refreshheader_dcp(int fdd) {
        int hdl = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        } else {
            hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        }
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        Dosio.file_seek(hdl, 0L, 0);
        Dosio.file_write(hdl, fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head, Fdd_head_dcp_h.DCP_HEADERSIZE);
        Dosio.file_close(hdl);
        return Common_h.SUCCESS;
    }

    public static int fdd_write_dcp(int fdd) {
        int hdl = 0;
        int track = 0;
        int secsize = 0;
        int seekp = 0;
        Fddfile.fddlasterror = 0x00;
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
        track = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        if (ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_BETA || ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_DCP && ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + track) == 0x01 || ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_DCP && ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.alltrackflg) == 0x01) {
            secsize = 128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
            seekp = ldu8(Iocore.fdc + _FDC.R) - 1;
            seekp <<= 7 + ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n);
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.mediatype) == Fdd_head_dcp_h.DCP_DISK_2HD_BAS && track == 0) {
                // BASIC-2HD、track 0用小細工
                secsize = Integer.divideUnsigned(secsize, 2);
                seekp /= 2;
            }
            seekp = seekp + ld32(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.ptr + track * 4);
            // seekp += fdd->inf.xdf.headersize;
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
        } else {
            // 新規トラック挿入後、再帰呼び出し
            int r = 0;
            r = makenewtrack_dcp(fdd);
            if (r != Common_h.SUCCESS) {
                return r;
            }
            st8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + track, 0x01);
            r = refreshheader_dcp(fdd);
            if (r != Common_h.SUCCESS) {
                return r;
            }
            return fdd_write_dcp(fdd);
        }
        // if (fdd->inf.dcp.ptr[track] == 0) {
        // データの存在しないトラックはエラーにしとく
        // fddlasterror = 0xc0;
        // return(FAILURE);
        // 新規トラック挿入＆ヘッダ部更新後、
        // 再帰呼び出し
        // r = refreshheader_dcp(fdd);
        // if (r != SUCCESS) {
        // return r;
        // }
        // BASIC-2HD、track 0用小細工
        st32(Iocore.fdc + _FDC.bufcnt, secsize);
        Fddfile.fddlasterror = 0x00;
        if (ldu8(fdd + _FDDFILE.type) == Fddfile_h.DISKTYPE_DCP) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + track) != 0x01) {
                st8(fdd + _FDDFILE.inf + fdinfo.dcp + _DCPINFO.head + _DCPHEAD.trackmap + track, 0x01);
                refreshheader_dcp(fdd);
            }
        }
        return Common_h.SUCCESS;
    }
}
