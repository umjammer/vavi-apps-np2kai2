// ported from np2kai: diskimage/fd/fdd_bkdsk.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct._DCPINFO;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.fdinfo;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_bkdsk.c
 */
@SuppressWarnings("unused")
public final class Fdd_bkdsk {

    private Fdd_bkdsk() {}

    public static final int supportbkdsk = alloc(1 * _XDFINFO.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        st8(supportbkdsk + _XDFINFO.tracks, 154);
        st8(supportbkdsk + _XDFINFO.sectors, 26);
        st8(supportbkdsk + _XDFINFO.n, 1);
        st8(supportbkdsk + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
    }

    public static int fdd_set_bkdsk(int fdd, int fdd_fn, int fname, int ro) {
        int xdf = 0;
        int attr = 0;
        int fh = 0;
        int fdsize = 0;
        int size = 0;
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
        Dosio.file_close(fh);
        // イメージファイルサイズチェック
        // {0, 154, 26, 1, DISKTYPE_2HD, 0},	//	BKDSK(HDB)	BASIC 2HD
        xdf = supportbkdsk;
        size = ldu8(xdf + _XDFINFO.tracks);
        size *= ldu8(xdf + _XDFINFO.sectors);
        size -= ldu8(xdf + _XDFINFO.sectors) / 2;
        size <<= 7 + ldu8(xdf + _XDFINFO.n);
        size += ld32(xdf + _XDFINFO.headersize);
        if (size != fdsize) {
            return Common_h.FAILURE;
        }
        st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_BETA);
        st8(fdd + _FDDFILE.protect, (attr & 0x01) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
        copy(fdd + _FDDFILE.inf + fdinfo.xdf, xdf, _XDFINFO.SIZEOF);
        // ディスクアクセス時用に各トラックのオフセットを算出
        tracksize = ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors) * (128 << ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n));
        // track 0用
        st32(fdd + _FDDFILE.inf + fdinfo.bkdsk + _DCPINFO.ptr, 0);
        trackptr = Integer.divideUnsigned(tracksize, 2);
        for (i = 1; Integer.compareUnsigned(i, ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks)) < 0; i++) {
            st32(fdd + _FDDFILE.inf + fdinfo.bkdsk + _DCPINFO.ptr + i * 4, trackptr);
            trackptr += tracksize;
        }
        // 処理関数群を登録
        // ※read、writeはdcp系、それ以外は構造体の小細工でxdf系と共用
        st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
        st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
        st32(fdd_fn + _FDDFUNC.seek, Fddfile.fp_fdd_seek_common);
        st32(fdd_fn + _FDDFUNC.seeksector, Fddfile.fp_fdd_seeksector_common);
        st32(fdd_fn + _FDDFUNC.read, Fdd_dcp.fp_fdd_read_dcp);
        st32(fdd_fn + _FDDFUNC.write, Fdd_dcp.fp_fdd_write_dcp);
        st32(fdd_fn + _FDDFUNC.readid, Fddfile.fp_fdd_readid_common);
        st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formatinit, Fddfile.fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
        st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
        return Common_h.SUCCESS;
    }
}
