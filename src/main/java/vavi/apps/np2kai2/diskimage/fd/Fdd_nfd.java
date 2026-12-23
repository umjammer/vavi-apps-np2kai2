// ported from np2kai: diskimage/fd/fdd_nfd.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.NFD_DIAG_ID1;
import vavi.apps.np2kai2.struct.NFD_FILE_HEAD;
import vavi.apps.np2kai2.struct.NFD_FILE_HEAD1;
import vavi.apps.np2kai2.struct.NFD_SECT_ID;
import vavi.apps.np2kai2.struct.NFD_SECT_ID1;
import vavi.apps.np2kai2.struct.NFD_TRACK_ID1;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._NFDINFO;
import vavi.apps.np2kai2.struct._NFDINFO_anon;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.fdinfo;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_nfd.c
 */
@SuppressWarnings("unused")
public final class Fdd_nfd {

    private Fdd_nfd() {}

    public static final int nfd_FileID_r0 = alloc(15, 4);
    public static final int nfd_FileID_r1 = alloc(15, 4);

    public static final int fp_fdd_formatinit_nfd = fn((Fn.I_I) Fdd_nfd::fdd_formatinit_nfd);
    public static final int fp_fdd_read_nfd = fn((Fn.I_I) Fdd_nfd::fdd_read_nfd);
    public static final int fp_fdd_read_nfd1 = fn((Fn.I_I) Fdd_nfd::fdd_read_nfd1);
    public static final int fp_fdd_readdiag_nfd1 = fn((Fn.I_I) Fdd_nfd::fdd_readdiag_nfd1);
    public static final int fp_fdd_readid_nfd = fn((Fn.I_I) Fdd_nfd::fdd_readid_nfd);
    public static final int fp_fdd_readid_nfd1 = fn((Fn.I_I) Fdd_nfd::fdd_readid_nfd1);
    public static final int fp_fdd_seek_nfd_common = fn((Fn.I_I) Fdd_nfd::fdd_seek_nfd_common);
    public static final int fp_fdd_seeksector_nfd = fn((Fn.I_I) Fdd_nfd::fdd_seeksector_nfd);
    public static final int fp_fdd_seeksector_nfd1 = fn((Fn.I_I) Fdd_nfd::fdd_seeksector_nfd1);
    public static final int fp_fdd_write_nfd = fn((Fn.I_I) Fdd_nfd::fdd_write_nfd);
    public static final int fp_fdd_write_nfd1 = fn((Fn.I_I) Fdd_nfd::fdd_write_nfd1);

    /** initial values of the static data */
    public static void init_() {
        init8(nfd_FileID_r0, 'T', '9', '8', 'F', 'D', 'D', 'I', 'M', 'A', 'G', 'E', '.', 'R', '0', 0x00);
        init8(nfd_FileID_r1, 'T', '9', '8', 'F', 'D', 'D', 'I', 'M', 'A', 'G', 'E', '.', 'R', '1', 0x00);
    }

    public static int nfd_load_le16(int ptr) {
        int p = 0;
        p = ptr;
        return ldu8(p) | ldu8(p + 1) << 8;
    }

    public static int nfd_load_le32(int ptr) {
        int p = 0;
        p = ptr;
        return ldu8(p) | ldu8(p + 1) << 8 | ldu8(p + 2) << 16 | ldu8(p + 3) << 24;
    }

    /**
     * 保存されているデータ数の範囲で順番に選択する
     */
    public static int nfd_retry_select(int counter, int copies) {
        int select = 0;
        select = ldu8(counter);
        if (Integer.compareUnsigned(select, copies) >= 0) {
            select = 0;
        }
        st8(counter, Integer.remainderUnsigned(select + 1, copies) & 0xff);
        return select;
    }

    public static int nfd_get_secsize(int n, int size) {
        if (n > 8) {
            return Common_h.FAILURE;
        }
        st32(size, 128 << n);
        return Common_h.SUCCESS;
    }

    public static int nfd_media_pda(int fdd) {
        if (ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype) == Fddfile_h.DISKTYPE_2DD) {
            return 0x10;
        }
        return ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm) != 0 ? 0x30 : 0x90;
    }

    public static int nfd_set_media(int fdd, int pda, int n, int sectors) {
        if (pda == 0) {
            if (n == 2) {
                if (Integer.compareUnsigned(sectors, 9) <= 0) {
                    pda = 0x10;
                } else if (Integer.compareUnsigned(sectors, 17) >= 0) {
                    pda = 0x30;
                } else {
                    pda = 0x90;
                }
            } else {
                pda = 0x90;
            }
        }
        switch (pda) {
        case 0x10:
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2DD);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 0);
            break;
        case 0x30:
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 1);
            break;
        case 0x90:
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype, Fddfile_h.DISKTYPE_2HD);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm, 0);
            break;
        default:
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int nfd_range_ok(int pos, int len, int limit) {
        if (Integer.compareUnsigned(pos, limit) > 0 || Integer.compareUnsigned(len, limit - pos) > 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int nfd_track_index(int fdd, int cylinder, int head, int trk) {
        int heads = 0;
        heads = ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0 ? ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.byHead) : ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.byHead);
        if (Integer.compareUnsigned(head, heads) >= 0) {
            return Common_h.FAILURE;
        }
        // NFDのトラック番号はC/Hの物理スロット。片面でもC*2+Hの番号を維持する
        st32(trk, cylinder * 2 + head);
        if (Integer.compareUnsigned(ld32(trk), ldu16(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trackcount)) >= 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int fdd_seek_nfd_common(int fdd) {
        final int fp = enter(16);
        final int trk_p = fp + 0;
        int i = 0;
        if (nfd_current_pda() == 0 || nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.ncn), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0) {
            return leave(fp + 16, nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(trk_p) * 4) != 0 ? Common_h.SUCCESS : Common_h.FAILURE);
        }
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.C) != 0xff) {
                leave(fp + 16);
                return Common_h.SUCCESS;
            }
        }
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static int nfd1_read_track(int hdl, int fdd, int trk, int trk_id) {
        int pos = 0;
        int headsize = 0;
        int infosize = 0;
        int sectors = 0;
        int diags = 0;
        pos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + trk * 4);
        if (pos == 0) {
            return Common_h.FAILURE;
        }
        headsize = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwHeadSize);
        // トラック情報はr1固定ヘッダ以降、dwHeadSizeより前に存在する
        if (Integer.compareUnsigned(pos, NFD_FILE_HEAD1.SIZEOF) < 0 || nfd_range_ok(pos, NFD_TRACK_ID1.SIZEOF, headsize) != 0) {
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_read(hdl, trk_id, NFD_TRACK_ID1.SIZEOF) != NFD_TRACK_ID1.SIZEOF) {
            return Common_h.FAILURE;
        }
        sectors = nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector);
        diags = nfd_load_le16(trk_id + NFD_TRACK_ID1.wDiag);
        infosize = NFD_TRACK_ID1.SIZEOF + (sectors + diags) * 16;
        if (nfd_range_ok(pos, infosize, headsize) != 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int nfd_current_cmd() {
        // BIOS INT 1Bh経由ではfdc.cmdが更新されないため、BIOS用コマンド値を参照する
        if (ldu8(Iocore.fdc + _FDC.mf) == 0xff) {
            return Fddfile.fddbioscmd & 0x0f;
        }
        return ldu8(Iocore.fdc + _FDC.cmd) & 0x1f;
    }

    public static int nfd_mfm_match(int image_mfm) {
        if (ldu8(Iocore.fdc + _FDC.mf) == 0xff) {
            return 1 == 1 ? 1 : 0;
        }
        return image_mfm != 0 ? (ldu8(Iocore.fdc + _FDC.mf) == 0x40 ? 1 : 0) : ldu8(Iocore.fdc + _FDC.mf) == 0 ? 1 : 0;
    }

    public static int nfd_mark_match(int image_ddam) {
        int cmd = 0;
        cmd = nfd_current_cmd();
        if (cmd == 0x0c) {
            return image_ddam != 0 ? 1 : 0;
        }
        if (cmd == 0x06) {
            return image_ddam == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int nfd_current_pda() {
        if (ldu8(Iocore.fdc + _FDC.ctrlfd) == Fddfile_h.DISKTYPE_2DD) {
            return 0x10;
        }
        if (ldu8(Iocore.fdc + _FDC.ctrlfd) == Fddfile_h.DISKTYPE_2HD) {
            return ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)) != 0 ? 0x30 : 0x90;
        }
        return 0;
    }

    public static int nfd_pda_match(int fdd, int pda) {
        int current = 0;
        current = nfd_current_pda();
        if (current == 0) {
            return 1 == 0 ? 1 : 0;
        }
        // PDAはイメージ全体ではなく各エントリの属性。0の場合はマウント時の判定値を使用する
        if (pda == 0) {
            pda = nfd_media_pda(fdd);
        }
        return pda == current ? 1 : 0;
    }

    public static int nfd0_find_sector(int fdd, int trk, int exact_mark) {
        int id = 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
            id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + trk * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF;
            if (ldu8(id + NFD_SECT_ID.C) == ldu8(Iocore.fdc + _FDC.C) && ldu8(id + NFD_SECT_ID.H) == ldu8(Iocore.fdc + _FDC.H) && ldu8(id + NFD_SECT_ID.R) == ldu8(Iocore.fdc + _FDC.R) && ldu8(id + NFD_SECT_ID.N) == ldu8(Iocore.fdc + _FDC.N) && nfd_mfm_match(ldu8(id + NFD_SECT_ID.flMFM)) != 0 && nfd_pda_match(fdd, ldu8(id + NFD_SECT_ID.byPDA)) != 0 && (exact_mark == 0 || nfd_mark_match(ldu8(id + NFD_SECT_ID.flDDAM)) != 0)) {
                return i;
            }
        }
        return Fdd_head_nfd_h.NFD_SECMAX;
    }

    public static int nfd1_find_sector(int hdl, int fdd, int trk, int found, int datapos, int secindex, int exact_mark) {
        final int fp = enter(48);
        final int trk_id = fp + 0;
        final int sec = fp + 16;
        int pos = 0;
        int data = 0;
        final int size_p = fp + 32;
        int copies = 0;
        int sectors = 0;
        int i = 0;
        if (nfd1_read_track(hdl, fdd, trk, trk_id) != 0) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        pos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + trk * 4) + NFD_TRACK_ID1.SIZEOF;
        data = ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + trk * 4);
        sectors = nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector);
        for (i = 0; Integer.compareUnsigned(i, sectors) < 0; i++) {
            if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_read(hdl, sec, NFD_SECT_ID1.SIZEOF) != NFD_SECT_ID1.SIZEOF || nfd_get_secsize(ldu8(sec + NFD_SECT_ID1.N), size_p) != 0) {
                leave(fp + 48);
                return Common_h.FAILURE;
            }
            copies = ldu8(sec + NFD_SECT_ID1.byRetry) + 1;
            if (ldu8(sec + NFD_SECT_ID1.C) == ldu8(Iocore.fdc + _FDC.C) && ldu8(sec + NFD_SECT_ID1.H) == ldu8(Iocore.fdc + _FDC.H) && ldu8(sec + NFD_SECT_ID1.R) == ldu8(Iocore.fdc + _FDC.R) && ldu8(sec + NFD_SECT_ID1.N) == ldu8(Iocore.fdc + _FDC.N) && nfd_mfm_match(ldu8(sec + NFD_SECT_ID1.flMFM)) != 0 && nfd_pda_match(fdd, ldu8(sec + NFD_SECT_ID1.byPDA)) != 0 && (exact_mark == 0 || nfd_mark_match(ldu8(sec + NFD_SECT_ID1.flDDAM)) != 0)) {
                copy(found, sec, NFD_SECT_ID1.SIZEOF);
                st32(datapos, data);
                st32(secindex, i);
                leave(fp + 48);
                return Common_h.SUCCESS;
            }
            data += ld32(size_p) * copies;
            pos += NFD_SECT_ID1.SIZEOF;
        }
        leave(fp + 48);
        return Common_h.FAILURE;
    }

    public static int nfd1_find_diag(int hdl, int fdd, int trk, int found, int datapos, int diagindex) {
        final int fp = enter(64);
        final int trk_id = fp + 0;
        final int sec = fp + 16;
        final int dia = fp + 32;
        int pos = 0;
        int data = 0;
        final int size_p = fp + 48;
        int copies = 0;
        int sectors = 0;
        int diags = 0;
        int i = 0;
        int cmd = 0;
        if (nfd1_read_track(hdl, fdd, trk, trk_id) != 0) {
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        pos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + trk * 4) + NFD_TRACK_ID1.SIZEOF;
        data = ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + trk * 4);
        sectors = nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector);
        diags = nfd_load_le16(trk_id + NFD_TRACK_ID1.wDiag);
        for (i = 0; Integer.compareUnsigned(i, sectors) < 0; i++) {
            if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_read(hdl, sec, NFD_SECT_ID1.SIZEOF) != NFD_SECT_ID1.SIZEOF || nfd_get_secsize(ldu8(sec + NFD_SECT_ID1.N), size_p) != 0) {
                leave(fp + 64);
                return Common_h.FAILURE;
            }
            copies = ldu8(sec + NFD_SECT_ID1.byRetry) + 1;
            data += ld32(size_p) * copies;
            pos += NFD_SECT_ID1.SIZEOF;
        }
        cmd = nfd_current_cmd() & 0x0f;
        for (i = 0; Integer.compareUnsigned(i, diags) < 0; i++) {
            if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_read(hdl, dia, NFD_DIAG_ID1.SIZEOF) != NFD_DIAG_ID1.SIZEOF) {
                leave(fp + 64);
                return Common_h.FAILURE;
            }
            st32(size_p, nfd_load_le32(dia + NFD_DIAG_ID1.dwDataLen));
            copies = ldu8(dia + NFD_DIAG_ID1.byRetry) + 1;
            if (ld32(size_p) == 0 || Integer.compareUnsigned(ld32(size_p), 0x8000) > 0) {
                leave(fp + 64);
                return Common_h.FAILURE;
            }
            if ((ldu8(dia + NFD_DIAG_ID1.Cmd) & 0x0f) == cmd && ldu8(dia + NFD_DIAG_ID1.C) == ldu8(Iocore.fdc + _FDC.C) && ldu8(dia + NFD_DIAG_ID1.H) == ldu8(Iocore.fdc + _FDC.H) && ldu8(dia + NFD_DIAG_ID1.R) == ldu8(Iocore.fdc + _FDC.R) && ldu8(dia + NFD_DIAG_ID1.N) == ldu8(Iocore.fdc + _FDC.N) && nfd_pda_match(fdd, ldu8(dia + NFD_DIAG_ID1.byPDA)) != 0) {
                copy(found, dia, NFD_DIAG_ID1.SIZEOF);
                st32(datapos, data);
                st32(diagindex, i);
                leave(fp + 64);
                return Common_h.SUCCESS;
            }
            data += ld32(size_p) * copies;
            pos += NFD_DIAG_ID1.SIZEOF;
        }
        leave(fp + 64);
        return Common_h.FAILURE;
    }

    public static int fdd_set_nfd(int fdd, int fdd_fn, int fname, int ro) {
        final int fp = enter(736);
        int attr = 0;
        int fh = 0;
        long flen = 0;
        int filesize = 0;
        int headsize = 0;
        int data = 0;
        int tpos = 0;
        int infosize = 0;
        final int secsize_p = fp + 0;
        int copies = 0;
        int i = 0;
        int j = 0;
        int k = 0;
        final int order = fp + 4;
        int ordercnt = 0;
        int best = 0;
        int bestpos = 0;
        int prevend = 0;
        int maxtrk = 0;
        int maxsec = 0;
        int sectors = 0;
        int diags = 0;
        int media_set = 0;
        final int id = fp + 660;
        final int trk_id = fp + 676;
        final int sec_id = fp + 692;
        final int dia_id = fp + 708;
        attr = Dosio.file_attr(fname);
        if ((attr & 0x18) != 0) {
            leave(fp + 736);
            return Common_h.FAILURE;
        }
        fh = Dosio.file_open_rb(fname);
        if (fh == 0) {
            leave(fp + 736);
            return Common_h.FAILURE;
        }
        flen = Dosio.file_getsize(fh);
        if (flen < 15L || flen > (0xffffffff & 0xffffffffL)) {
            Dosio.file_close(fh);
            leave(fp + 736);
            return Common_h.FAILURE;
        }
        filesize = (int) flen;
        if (Dosio.file_seek(fh, 0L, 0) != 0L || Dosio.file_read(fh, id, 15) != 15) {
            Dosio.file_close(fh);
            leave(fp + 736);
            return Common_h.FAILURE;
        }
        Libc.memset(fdd + _FDDFILE.inf + fdinfo.nfd, 0, _NFDINFO.SIZEOF);
        st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_NFD);
        st8(fdd + _FDDFILE.protect, (attr & 0x01) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
        if (Libc.memcmp(id, nfd_FileID_r0, 15) == 0) {
            int sec = 0;
            if (Integer.compareUnsigned(filesize, NFD_FILE_HEAD.SIZEOF) < 0 || Dosio.file_seek(fh, 0L, 0) != 0L || Dosio.file_read(fh, fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0, NFD_FILE_HEAD.SIZEOF) != NFD_FILE_HEAD.SIZEOF) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            headsize = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.dwHeadSize);
            if (Integer.compareUnsigned(headsize, NFD_FILE_HEAD.SIZEOF) < 0 || Integer.compareUnsigned(headsize, filesize) > 0) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.byHead) < 1 || ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.byHead) > 2) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.flProtect) != 0) {
                st8(fdd + _FDDFILE.protect, 1 == 1 ? 1 : 0);
            }
            st8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision, 0);
            st32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize, headsize);
            data = headsize;
            maxtrk = 0;
            maxsec = 0;
            media_set = 1 == 0 ? 1 : 0;
            for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_TRKMAX) < 0; i++) {
                st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + i * 4, data);
                for (j = 0; Integer.compareUnsigned(j, Fdd_head_nfd_h.NFD_SECMAX) < 0; j++) {
                    sec = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + i * (26 * NFD_SECT_ID.SIZEOF) + j * NFD_SECT_ID.SIZEOF;
                    if (ldu8(sec + NFD_SECT_ID.C) == 0xff) {
                        continue;
                    }
                    if (nfd_get_secsize(ldu8(sec + NFD_SECT_ID.N), secsize_p) != 0 || nfd_range_ok(data, ld32(secsize_p), filesize) != 0) {
                        Dosio.file_close(fh);
                        leave(fp + 736);
                        return Common_h.FAILURE;
                    }
                    st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + i * 1020 + j * 4, data);
                    data += ld32(secsize_p);
                    if (Integer.compareUnsigned(i + 1, maxtrk) > 0) {
                        maxtrk = i + 1;
                    }
                    if (Integer.compareUnsigned(j + 1, maxsec) > 0) {
                        maxsec = j + 1;
                    }
                    if (media_set == 0) {
                        if (nfd_set_media(fdd, ldu8(sec + NFD_SECT_ID.byPDA), ldu8(sec + NFD_SECT_ID.N), Fdd_head_nfd_h.NFD_SECMAX) != 0) {
                            Dosio.file_close(fh);
                            leave(fp + 736);
                            return Common_h.FAILURE;
                        }
                        media_set = 1 == 1 ? 1 : 0;
                    }
                }
                st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trksize + i * 4, data - ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + i * 4));
            }
            if (media_set == 0 || maxtrk == 0) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            st16(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trackcount, maxtrk & 0xffff);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks, maxtrk & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors, maxsec & 0xff);
            st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
            st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
            st32(fdd_fn + _FDDFUNC.seek, fp_fdd_seek_nfd_common);
            st32(fdd_fn + _FDDFUNC.seeksector, fp_fdd_seeksector_nfd);
            st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_nfd);
            st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_nfd);
            st32(fdd_fn + _FDDFUNC.readid, fp_fdd_readid_nfd);
            st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
            st32(fdd_fn + _FDDFUNC.formatinit, fp_fdd_formatinit_nfd);
            st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
            st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
            st8(fdd_fn + _FDDFUNC.fdcresult, 1 == 1 ? 1 : 0);
        } else if (Libc.memcmp(id, nfd_FileID_r1, 15) == 0) {
            if (Integer.compareUnsigned(filesize, NFD_FILE_HEAD1.SIZEOF) < 0 || Dosio.file_seek(fh, 0L, 0) != 0L || Dosio.file_read(fh, fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1, NFD_FILE_HEAD1.SIZEOF) != NFD_FILE_HEAD1.SIZEOF) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            headsize = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwHeadSize);
            // dwAddInfoはr1仕様では予約(0固定)。未知の拡張形式は誤認防止のため拒否する
            if (Integer.compareUnsigned(headsize, NFD_FILE_HEAD1.SIZEOF) < 0 || Integer.compareUnsigned(headsize, filesize) > 0 || nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwAddInfo) != 0 || ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.byHead) < 1 || ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.byHead) > 2) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.flProtect) != 0) {
                st8(fdd + _FDDFILE.protect, 1 == 1 ? 1 : 0);
            }
            st8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision, 1);
            st32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize, headsize);
            ordercnt = 0;
            for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_TRKMAX1) < 0; i++) {
                tpos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + i * 4);
                if (tpos != 0) {
                    st32(order + ordercnt++ * 4, i);
                }
            }
            // データ部はトラック情報がヘッダに格納された物理順に並ぶ
            for (i = 0; Integer.compareUnsigned(i, ordercnt) < 0; i++) {
                best = i;
                bestpos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(order + i * 4) * 4);
                for (j = i + 1; Integer.compareUnsigned(j, ordercnt) < 0; j++) {
                    tpos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(order + j * 4) * 4);
                    if (Integer.compareUnsigned(tpos, bestpos) < 0) {
                        best = j;
                        bestpos = tpos;
                    }
                }
                if (best != i) {
                    k = ld32(order + i * 4);
                    st32(order + i * 4, ld32(order + best * 4));
                    st32(order + best * 4, k);
                }
            }
            data = headsize;
            maxtrk = 0;
            maxsec = 0;
            media_set = 1 == 0 ? 1 : 0;
            prevend = NFD_FILE_HEAD1.SIZEOF;
            for (k = 0; Integer.compareUnsigned(k, ordercnt) < 0; k++) {
                i = ld32(order + k * 4);
                tpos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + i * 4);
                if (nfd1_read_track(fh, fdd, i, trk_id) != 0) {
                    Dosio.file_close(fh);
                    leave(fp + 736);
                    return Common_h.FAILURE;
                }
                sectors = nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector);
                diags = nfd_load_le16(trk_id + NFD_TRACK_ID1.wDiag);
                // トラック情報の重複・オーバーラップを拒否する
                infosize = NFD_TRACK_ID1.SIZEOF + (sectors + diags) * 16;
                if (Integer.compareUnsigned(tpos, prevend) < 0 || nfd_range_ok(tpos, infosize, headsize) != 0) {
                    Dosio.file_close(fh);
                    leave(fp + 736);
                    return Common_h.FAILURE;
                }
                prevend = tpos + infosize;
                st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + i * 4, data);
                infosize = NFD_TRACK_ID1.SIZEOF;
                for (j = 0; Integer.compareUnsigned(j, sectors) < 0; j++) {
                    if (Dosio.file_seek(fh, tpos + infosize & 0xffffffffL, 0) != (tpos + infosize & 0xffffffffL) || Dosio.file_read(fh, sec_id, NFD_SECT_ID1.SIZEOF) != NFD_SECT_ID1.SIZEOF || nfd_get_secsize(ldu8(sec_id + NFD_SECT_ID1.N), secsize_p) != 0) {
                        Dosio.file_close(fh);
                        leave(fp + 736);
                        return Common_h.FAILURE;
                    }
                    copies = ldu8(sec_id + NFD_SECT_ID1.byRetry) + 1;
                    if (nfd_range_ok(data, ld32(secsize_p) * copies, filesize) != 0) {
                        Dosio.file_close(fh);
                        leave(fp + 736);
                        return Common_h.FAILURE;
                    }
                    if (ldu8(sec_id + NFD_SECT_ID1.R) != 0 && ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + i * 1020 + (ldu8(sec_id + NFD_SECT_ID1.R) - 1) * 4) == 0) {
                        st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + i * 1020 + (ldu8(sec_id + NFD_SECT_ID1.R) - 1) * 4, data);
                    }
                    data += ld32(secsize_p) * copies;
                    infosize += NFD_SECT_ID1.SIZEOF;
                    if (media_set == 0) {
                        if (nfd_set_media(fdd, ldu8(sec_id + NFD_SECT_ID1.byPDA), ldu8(sec_id + NFD_SECT_ID1.N), sectors) != 0) {
                            Dosio.file_close(fh);
                            leave(fp + 736);
                            return Common_h.FAILURE;
                        }
                        media_set = 1 == 1 ? 1 : 0;
                    }
                }
                for (j = 0; Integer.compareUnsigned(j, diags) < 0; j++) {
                    if (Dosio.file_seek(fh, tpos + infosize & 0xffffffffL, 0) != (tpos + infosize & 0xffffffffL) || Dosio.file_read(fh, dia_id, NFD_DIAG_ID1.SIZEOF) != NFD_DIAG_ID1.SIZEOF) {
                        Dosio.file_close(fh);
                        leave(fp + 736);
                        return Common_h.FAILURE;
                    }
                    st32(secsize_p, nfd_load_le32(dia_id + NFD_DIAG_ID1.dwDataLen));
                    copies = ldu8(dia_id + NFD_DIAG_ID1.byRetry) + 1;
                    if (ld32(secsize_p) == 0 || Integer.compareUnsigned(ld32(secsize_p), 0x8000) > 0 || nfd_range_ok(data, ld32(secsize_p) * copies, filesize) != 0) {
                        Dosio.file_close(fh);
                        leave(fp + 736);
                        return Common_h.FAILURE;
                    }
                    data += ld32(secsize_p) * copies;
                    infosize += NFD_DIAG_ID1.SIZEOF;
                    // 通常セクタが無くても特殊読み込み情報のPDAからメディアを判定できる
                    if (media_set == 0 && ldu8(dia_id + NFD_DIAG_ID1.byPDA) != 0) {
                        if (nfd_set_media(fdd, ldu8(dia_id + NFD_DIAG_ID1.byPDA), ldu8(dia_id + NFD_DIAG_ID1.N), 0) != 0) {
                            Dosio.file_close(fh);
                            leave(fp + 736);
                            return Common_h.FAILURE;
                        }
                        media_set = 1 == 1 ? 1 : 0;
                    }
                }
                st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trksize + i * 4, data - ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + i * 4));
                if (Integer.compareUnsigned(i + 1, maxtrk) > 0) {
                    maxtrk = i + 1;
                }
                if (Integer.compareUnsigned(sectors, maxsec) > 0) {
                    maxsec = sectors;
                }
            }
            if (media_set == 0 || maxtrk == 0) {
                Dosio.file_close(fh);
                leave(fp + 736);
                return Common_h.FAILURE;
            }
            st16(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trackcount, maxtrk & 0xffff);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks, maxtrk & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors, (Integer.compareUnsigned(maxsec, 255) > 0 ? 255 : maxsec) & 0xff);
            st32(fdd_fn + _FDDFUNC.eject, Fddfile.fp_fdd_eject_xxx);
            st32(fdd_fn + _FDDFUNC.diskaccess, Fddfile.fp_fdd_diskaccess_common);
            st32(fdd_fn + _FDDFUNC.seek, fp_fdd_seek_nfd_common);
            st32(fdd_fn + _FDDFUNC.seeksector, fp_fdd_seeksector_nfd1);
            st32(fdd_fn + _FDDFUNC.readdiag, fp_fdd_readdiag_nfd1);
            st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_nfd1);
            st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_nfd1);
            st32(fdd_fn + _FDDFUNC.readid, fp_fdd_readid_nfd1);
            st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
            st32(fdd_fn + _FDDFUNC.formatinit, Fddfile.fp_fdd_dummy_xxx);
            st32(fdd_fn + _FDDFUNC.formating, Fddfile.fp_fdd_formating_xxx);
            st32(fdd_fn + _FDDFUNC.isformating, Fddfile.fp_fdd_isformating_xxx);
            st8(fdd_fn + _FDDFUNC.fdcresult, 1 == 1 ? 1 : 0);
        } else {
            Dosio.file_close(fh);
            leave(fp + 736);
            return Common_h.FAILURE;
        }
        Dosio.file_close(fh);
        leave(fp + 736);
        return Common_h.SUCCESS;
    }

    /**
     * 追加(kaiE)
     */
    public static int fdd_seeksector_nfd(int fdd) {
        final int fp = enter(16);
        final int trk_p = fp + 0;
        int i = 0;
        if (nfd_current_pda() == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.C) != 0xff) {
                leave(fp + 16);
                return Common_h.SUCCESS;
            }
        }
        Fddfile.fddlasterror = 0xc0;
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static int fdd_read_nfd(int fdd) {
        final int fp = enter(16);
        int hdl = 0;
        final int trk_p = fp + 0;
        int sec = 0;
        final int secsize_p = fp + 4;
        int seekp = 0;
        int id = 0;
        Fddfile.fddlasterror = 0;
        if (fdd_seeksector_nfd(fdd) != 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        sec = nfd0_find_sector(fdd, ld32(trk_p), 1 == 1 ? 1 : 0);
        if (sec == Fdd_head_nfd_h.NFD_SECMAX) {
            // DAM/DDAM不一致でもデータは読み出し、保存されているリザルトを返す
            sec = nfd0_find_sector(fdd, ld32(trk_p), 1 == 0 ? 1 : 0);
        }
        if (sec == Fdd_head_nfd_h.NFD_SECMAX || nfd_get_secsize(ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + sec * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.N), secsize_p) != 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        seekp = ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + ld32(trk_p) * 1020 + sec * 4);
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(hdl, seekp & 0xffffffffL, 0) != (seekp & 0xffffffffL) || Dosio.file_read(hdl, Iocore.fdc + _FDC.buf, ld32(secsize_p)) != ld32(secsize_p)) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + sec * NFD_SECT_ID.SIZEOF;
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(id + NFD_SECT_ID.byST0) | ldu8(id + NFD_SECT_ID.byST1) << 8 | ldu8(id + NFD_SECT_ID.byST2) << 16);
        Fddfile.fddlasterror = ldu8(id + NFD_SECT_ID.byStatus);
        st32(Iocore.fdc + _FDC.bufcnt, ld32(secsize_p));
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int fdd_write_nfd(int fdd) {
        final int fp = enter(32);
        int hdl = 0;
        final int trk_p = fp + 0;
        int sec = 0;
        final int secsize_p = fp + 4;
        int seekp = 0;
        int idpos = 0;
        int id = 0;
        final int newid = fp + 8;
        Fddfile.fddlasterror = 0;
        if (fdd_seeksector_nfd(fdd) != 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        sec = nfd0_find_sector(fdd, ld32(trk_p), 1 == 0 ? 1 : 0);
        if (sec == Fdd_head_nfd_h.NFD_SECMAX || nfd_get_secsize(ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + sec * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.N), secsize_p) != 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        seekp = ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + ld32(trk_p) * 1020 + sec * 4);
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(hdl, seekp & 0xffffffffL, 0) != (seekp & 0xffffffffL) || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, ld32(secsize_p)) != ld32(secsize_p)) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + sec * NFD_SECT_ID.SIZEOF;
        copy(newid, id, NFD_SECT_ID.SIZEOF);
        st8(newid + NFD_SECT_ID.flDDAM, nfd_current_cmd() == 0x09 ? 1 : 0);
        st8(newid + NFD_SECT_ID.byStatus, 0);
        st8(newid + NFD_SECT_ID.byST0, (ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(newid + NFD_SECT_ID.byST1, 0);
        st8(newid + NFD_SECT_ID.byST2, 0);
        idpos = id - (fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0);
        if (Dosio.file_seek(hdl, idpos & 0xffffffffL, 0) != (idpos & 0xffffffffL) || Dosio.file_write(hdl, newid, NFD_SECT_ID.SIZEOF) != NFD_SECT_ID.SIZEOF) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        copy(id, newid, NFD_SECT_ID.SIZEOF);
        st32(Iocore.fdc + _FDC.bufcnt, ld32(secsize_p));
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    public static int fdd_readid_nfd(int fdd) {
        final int fp = enter(16);
        final int trk_p = fp + 0;
        int total = 0;
        int start = 0;
        int ordinal = 0;
        int step = 0;
        int i = 0;
        int seen = 0;
        int id = 0;
        Fddfile.fddlasterror = 0;
        if (nfd_current_pda() == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        total = 0;
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
            if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.C) != 0xff) {
                total++;
            }
        }
        if (total == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        // FM/MFM混在時は指定密度と一致する次のIDまで読み飛ばす
        start = Integer.remainderUnsigned(ldu8(Iocore.fdc + _FDC.crcn), total);
        for (step = 0; Integer.compareUnsigned(step, total) < 0; step++) {
            ordinal = Integer.remainderUnsigned(start + step, total);
            seen = 0;
            id = 0;
            for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
                if (ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF + NFD_SECT_ID.C) == 0xff) {
                    continue;
                }
                if (seen++ == ordinal) {
                    id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF;
                    break;
                }
            }
            if (id != 0 && nfd_mfm_match(ldu8(id + NFD_SECT_ID.flMFM)) != 0 && nfd_pda_match(fdd, ldu8(id + NFD_SECT_ID.byPDA)) != 0) {
                st8(Iocore.fdc + _FDC.crcn, Integer.remainderUnsigned(ordinal + 1, total) & 0xff);
                st8(Iocore.fdc + _FDC.C, ldu8(id + NFD_SECT_ID.C));
                st8(Iocore.fdc + _FDC.H, ldu8(id + NFD_SECT_ID.H));
                st8(Iocore.fdc + _FDC.R, ldu8(id + NFD_SECT_ID.R));
                st8(Iocore.fdc + _FDC.N, ldu8(id + NFD_SECT_ID.N));
                st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(id + NFD_SECT_ID.byST0) | ldu8(id + NFD_SECT_ID.byST1) << 8 | ldu8(id + NFD_SECT_ID.byST2) << 16);
                Fddfile.fddlasterror = ldu8(id + NFD_SECT_ID.byStatus);
                leave(fp + 16);
                return Common_h.SUCCESS;
            }
        }
        Fddfile.fddlasterror = 0xe0;
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static int fdd_formatinit_nfd(int fdd) {
        final int fp = enter(16);
        int hdl = 0;
        final int offset_p = fp + 0;
        final int trk_p = fp + 4;
        int secsize = 0;
        int size = 0;
        int i = 0;
        int tailresize = 0;
        int fddtype = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.sc) == 0 || ldu8(Iocore.fdc + _FDC.sc) > Fdd_head_nfd_h.NFD_SECMAX || nfd_get_secsize(ldu8(Iocore.fdc + _FDC.N), offset_p) != 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        secsize = ld32(offset_p);
        if (Integer.compareUnsigned(secsize, 0x8000 / ldu8(Iocore.fdc + _FDC.sc)) > 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        size = secsize * ldu8(Iocore.fdc + _FDC.sc);
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        // r0はデータ部が連続配置されるため、後続データがあるトラックのサイズ変更は行わない
        tailresize = ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trksize + ld32(trk_p) * 4) != size ? 1 : 0;
        if (tailresize != 0) {
            for (i = ld32(trk_p) + 1; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_TRKMAX) < 0; i++) {
                if (ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trksize + i * 4) != 0) {
                    Fddfile.fddlasterror = 0xc0;
                    leave(fp + 16);
                    return Common_h.FAILURE;
                }
            }
            tailresize = 1 == 1 ? 1 : 0;
        }
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        st32(offset_p, ld32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + ld32(trk_p) * 4));
        if (Integer.compareUnsigned(ld32(offset_p), ld32(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.headersize)) < 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        Libc.memset(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.d), size);
        fddtype = nfd_current_pda();
        if (fddtype == 0) {
            fddtype = nfd_media_pda(fdd);
        }
        // 古いセクタIDを残すと次回マウント時のオフセット計算が狂うため、対象トラックを先に消去する
        for (i = 0; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_SECMAX) < 0; i++) {
            int id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF;
            Libc.memset(id, 0, NFD_SECT_ID.SIZEOF);
            st8(id + NFD_SECT_ID.C, 0xff);
            st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + ld32(trk_p) * 1020 + i * 4, 0);
        }
        st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + ld32(trk_p) * 4, ld32(offset_p));
        st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.trksize + ld32(trk_p) * 4, size);
        for (i = 0; Integer.compareUnsigned(i, ldu8(Iocore.fdc + _FDC.sc)) < 0; i++) {
            int id = fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0 + NFD_FILE_HEAD.si + ld32(trk_p) * (26 * NFD_SECT_ID.SIZEOF) + i * NFD_SECT_ID.SIZEOF;
            st8(id + NFD_SECT_ID.C, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
            st8(id + NFD_SECT_ID.H, ldu8(Iocore.fdc + _FDC.hd));
            st8(id + NFD_SECT_ID.R, i + 1 & 0xff);
            st8(id + NFD_SECT_ID.N, ldu8(Iocore.fdc + _FDC.N));
            st8(id + NFD_SECT_ID.flMFM, ldu8(Iocore.fdc + _FDC.mf) != 0 ? 1 : 0);
            st8(id + NFD_SECT_ID.flDDAM, 0);
            st8(id + NFD_SECT_ID.byStatus, 0);
            st8(id + NFD_SECT_ID.byST0, ldu8(Iocore.fdc + _FDC.hd) << 2 & 0xff);
            st8(id + NFD_SECT_ID.byST1, 0);
            st8(id + NFD_SECT_ID.byST2, 0);
            st8(id + NFD_SECT_ID.byPDA, fddtype);
            st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.ptr + ld32(trk_p) * 1020 + i * 4, ld32(offset_p) + secsize * i);
        }
        // 書き込み失敗時にヘッダだけ更新されないよう、データを書いてからヘッダを更新する
        if (Dosio.file_seek(hdl, ld32(offset_p) & 0xffffffffL, 0) != (ld32(offset_p) & 0xffffffffL) || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, size) != size || Dosio.file_seek(hdl, 0L, 0) != 0L || Dosio.file_write(hdl, fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r0, Fdd_head_nfd_h.NFD_HEADERSIZE) != Fdd_head_nfd_h.NFD_HEADERSIZE) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (tailresize != 0) {
            int newend = ld32(offset_p) + size;
            if (Dosio.file_setsize(hdl, newend & 0xffffffffL) != 0) {
                Dosio.file_close(hdl);
                Fddfile.fddlasterror = 0xc0;
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            // 末尾の空きトラックはすべてEOFを指す
            for (i = ld32(trk_p) + 1; Integer.compareUnsigned(i, Fdd_head_nfd_h.NFD_TRKMAX1) < 0; i++) {
                st32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.tptr + i * 4, newend);
            }
        }
        Dosio.file_close(hdl);
        Fddfile.fddlasterror = 0x00;
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    /**
     * 170107 to supprt format command ... to
     * 追加(kaiD)
     */
    public static int fdd_seeksector_nfd1(int fdd) {
        final int fp = enter(32);
        int hdl = 0;
        final int trk_p = fp + 0;
        final int trk_id = fp + 4;
        if (nfd_current_pda() == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0 || nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(trk_p) * 4) == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd1_read_track(hdl, fdd, ld32(trk_p), trk_id) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        if (nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector) == 0 && nfd_load_le16(trk_id + NFD_TRACK_ID1.wDiag) == 0) {
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    public static int fdd_read_nfd1(int fdd) {
        final int fp = enter(64);
        int hdl = 0;
        final int trk_p = fp + 0;
        final int seekp_p = fp + 4;
        final int secsize_p = fp + 8;
        int copies = 0;
        int select = 0;
        final int secindex_p = fp + 12;
        final int diagindex_p = fp + 16;
        final int sec_id = fp + 20;
        final int dia_id = fp + 36;
        Fddfile.fddlasterror = 0x00;
        if (fdd_seeksector_nfd1(fdd) != 0) {
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        // r1では特殊読み込み情報を通常セクタ情報より優先する
        if (nfd1_find_diag(hdl, fdd, ld32(trk_p), dia_id, seekp_p, diagindex_p) == Common_h.SUCCESS) {
            st32(secsize_p, nfd_load_le32(dia_id + NFD_DIAG_ID1.dwDataLen));
            copies = ldu8(dia_id + NFD_DIAG_ID1.byRetry) + 1;
            select = nfd_retry_select(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.diagretry + ld32(trk_p) * 256 + (ld32(diagindex_p) & 0xff), copies);
            st32(seekp_p, ld32(seekp_p) + ld32(secsize_p) * select);
            if (Dosio.file_seek(hdl, ld32(seekp_p) & 0xffffffffL, 0) != (ld32(seekp_p) & 0xffffffffL) || Dosio.file_read(hdl, Iocore.fdc + _FDC.buf, ld32(secsize_p)) != ld32(secsize_p)) {
                Dosio.file_close(hdl);
                Fddfile.fddlasterror = 0xe0;
                leave(fp + 64);
                return Common_h.FAILURE;
            }
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(dia_id + NFD_DIAG_ID1.bySTS0) | ldu8(dia_id + NFD_DIAG_ID1.bySTS1) << 8 | ldu8(dia_id + NFD_DIAG_ID1.bySTS2) << 16);
            Fddfile.fddlasterror = ldu8(dia_id + NFD_DIAG_ID1.byStatus);
            st32(Iocore.fdc + _FDC.bufcnt, ld32(secsize_p));
            Dosio.file_close(hdl);
            leave(fp + 64);
            return Common_h.SUCCESS;
        }
        // READ DATA / READ DELETED DATAで要求されたデータマークを優先する
        if (nfd1_find_sector(hdl, fdd, ld32(trk_p), sec_id, seekp_p, secindex_p, 1 == 1 ? 1 : 0) != 0 && nfd1_find_sector(hdl, fdd, ld32(trk_p), sec_id, seekp_p, secindex_p, 1 == 0 ? 1 : 0) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        if (nfd_get_secsize(ldu8(sec_id + NFD_SECT_ID1.N), secsize_p) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        copies = ldu8(sec_id + NFD_SECT_ID1.byRetry) + 1;
        select = nfd_retry_select(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.retrycnt + ld32(trk_p) * 256 + (ld32(secindex_p) & 0xff), copies);
        st32(seekp_p, ld32(seekp_p) + ld32(secsize_p) * select);
        if (Dosio.file_seek(hdl, ld32(seekp_p) & 0xffffffffL, 0) != (ld32(seekp_p) & 0xffffffffL) || Dosio.file_read(hdl, Iocore.fdc + _FDC.buf, ld32(secsize_p)) != ld32(secsize_p)) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 64);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(sec_id + NFD_SECT_ID1.bySTS0) | ldu8(sec_id + NFD_SECT_ID1.bySTS1) << 8 | ldu8(sec_id + NFD_SECT_ID1.bySTS2) << 16);
        Fddfile.fddlasterror = ldu8(sec_id + NFD_SECT_ID1.byStatus);
        st32(Iocore.fdc + _FDC.bufcnt, ld32(secsize_p));
        leave(fp + 64);
        return Common_h.SUCCESS;
    }

    public static int fdd_readdiag_nfd1(int fdd) {
        final int fp = enter(32);
        int hdl = 0;
        final int trk_p = fp + 0;
        final int seekp_p = fp + 4;
        int size = 0;
        int copies = 0;
        int select = 0;
        final int diagindex_p = fp + 8;
        final int dia_id = fp + 12;
        Fddfile.fddlasterror = 0xc0;
        if (fdd_seeksector_nfd1(fdd) != 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd1_find_diag(hdl, fdd, ld32(trk_p), dia_id, seekp_p, diagindex_p) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        size = nfd_load_le32(dia_id + NFD_DIAG_ID1.dwDataLen);
        copies = ldu8(dia_id + NFD_DIAG_ID1.byRetry) + 1;
        select = nfd_retry_select(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.diagretry + ld32(trk_p) * 256 + (ld32(diagindex_p) & 0xff), copies);
        st32(seekp_p, ld32(seekp_p) + size * select);
        if (Dosio.file_seek(hdl, ld32(seekp_p) & 0xffffffffL, 0) != (ld32(seekp_p) & 0xffffffffL) || Dosio.file_read(hdl, Iocore.fdc + _FDC.buf, size) != size) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(dia_id + NFD_DIAG_ID1.bySTS0) | ldu8(dia_id + NFD_DIAG_ID1.bySTS1) << 8 | ldu8(dia_id + NFD_DIAG_ID1.bySTS2) << 16);
        Fddfile.fddlasterror = ldu8(dia_id + NFD_DIAG_ID1.byStatus);
        st32(Iocore.fdc + _FDC.bufcnt, size);
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    public static int fdd_write_nfd1(int fdd) {
        final int fp = enter(32);
        int hdl = 0;
        final int trk_p = fp + 0;
        final int seekp_p = fp + 4;
        int idpos = 0;
        final int secindex_p = fp + 8;
        final int secsize_p = fp + 12;
        int copies = 0;
        int i = 0;
        int pos = 0;
        final int sec_id = fp + 16;
        Fddfile.fddlasterror = 0x00;
        if (fdd_seeksector_nfd1(fdd) != 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            Fddfile.fddlasterror = 0x70;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (nfd1_find_sector(hdl, fdd, ld32(trk_p), sec_id, seekp_p, secindex_p, 1 == 0 ? 1 : 0) != 0 || nfd_get_secsize(ldu8(sec_id + NFD_SECT_ID1.N), secsize_p) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        // 書き込み後に古いRetryDataが再出現しないよう全コピーを更新する
        copies = ldu8(sec_id + NFD_SECT_ID1.byRetry) + 1;
        for (i = 0; Integer.compareUnsigned(i, copies) < 0; i++) {
            pos = ld32(seekp_p) + ld32(secsize_p) * i;
            if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_write(hdl, Iocore.fdc + _FDC.buf, ld32(secsize_p)) != ld32(secsize_p)) {
                Dosio.file_close(hdl);
                Fddfile.fddlasterror = 0xc0;
                leave(fp + 32);
                return Common_h.FAILURE;
            }
        }
        // CHRNは維持し、データマークと正常終了ステータスを更新する
        idpos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(trk_p) * 4) + NFD_TRACK_ID1.SIZEOF + ld32(secindex_p) * NFD_SECT_ID1.SIZEOF;
        st8(sec_id + NFD_SECT_ID1.flDDAM, nfd_current_cmd() == 0x09 ? 1 : 0);
        st8(sec_id + NFD_SECT_ID1.byStatus, 0);
        st8(sec_id + NFD_SECT_ID1.bySTS0, (ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(sec_id + NFD_SECT_ID1.bySTS1, 0);
        st8(sec_id + NFD_SECT_ID1.bySTS2, 0);
        if (Dosio.file_seek(hdl, idpos & 0xffffffffL, 0) != (idpos & 0xffffffffL) || Dosio.file_write(hdl, sec_id, NFD_SECT_ID1.SIZEOF) != NFD_SECT_ID1.SIZEOF) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xc0;
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        Dosio.file_close(hdl);
        st8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.retrycnt + ld32(trk_p) * 256 + (ld32(secindex_p) & 0xff), 0);
        st32(Iocore.fdc + _FDC.bufcnt, ld32(secsize_p));
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    public static int fdd_readid_nfd1(int fdd) {
        final int fp = enter(48);
        int hdl = 0;
        final int trk_p = fp + 0;
        int count = 0;
        int start = 0;
        int index = 0;
        int step = 0;
        int pos = 0;
        final int trk_id = fp + 4;
        final int sec_id = fp + 20;
        Fddfile.fddlasterror = 0x00;
        if (nfd_current_pda() == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        if (nfd_track_index(fdd, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)), ldu8(Iocore.fdc + _FDC.hd), trk_p) != 0 || nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(trk_p) * 4) == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        hdl = Dosio.file_open_rb(fdd + _FDDFILE.fname);
        if (hdl == 0) {
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        if (nfd1_read_track(hdl, fdd, ld32(trk_p), trk_id) != 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        count = nfd_load_le16(trk_id + NFD_TRACK_ID1.wSector);
        if (count == 0) {
            Dosio.file_close(hdl);
            Fddfile.fddlasterror = 0xe0;
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        start = Integer.remainderUnsigned(ldu8(Iocore.fdc + _FDC.crcn), count);
        for (step = 0; Integer.compareUnsigned(step, count) < 0; step++) {
            index = Integer.remainderUnsigned(start + step, count);
            pos = nfd_load_le32(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.head + _NFDINFO_anon.r1 + NFD_FILE_HEAD1.dwTrackHead + ld32(trk_p) * 4) + NFD_TRACK_ID1.SIZEOF + index * NFD_SECT_ID1.SIZEOF;
            if (Dosio.file_seek(hdl, pos & 0xffffffffL, 0) != (pos & 0xffffffffL) || Dosio.file_read(hdl, sec_id, NFD_SECT_ID1.SIZEOF) != NFD_SECT_ID1.SIZEOF) {
                Dosio.file_close(hdl);
                Fddfile.fddlasterror = 0xe0;
                leave(fp + 48);
                return Common_h.FAILURE;
            }
            if (nfd_mfm_match(ldu8(sec_id + NFD_SECT_ID1.flMFM)) != 0 && nfd_pda_match(fdd, ldu8(sec_id + NFD_SECT_ID1.byPDA)) != 0) {
                Dosio.file_close(hdl);
                st8(Iocore.fdc + _FDC.crcn, Integer.remainderUnsigned(index + 1, count) & 0xff);
                st8(Iocore.fdc + _FDC.C, ldu8(sec_id + NFD_SECT_ID1.C));
                st8(Iocore.fdc + _FDC.H, ldu8(sec_id + NFD_SECT_ID1.H));
                st8(Iocore.fdc + _FDC.R, ldu8(sec_id + NFD_SECT_ID1.R));
                st8(Iocore.fdc + _FDC.N, ldu8(sec_id + NFD_SECT_ID1.N));
                st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(sec_id + NFD_SECT_ID1.bySTS0) | ldu8(sec_id + NFD_SECT_ID1.bySTS1) << 8 | ldu8(sec_id + NFD_SECT_ID1.bySTS2) << 16);
                Fddfile.fddlasterror = ldu8(sec_id + NFD_SECT_ID1.byStatus);
                leave(fp + 48);
                return Common_h.SUCCESS;
            }
        }
        Dosio.file_close(hdl);
        Fddfile.fddlasterror = 0xe0;
        leave(fp + 48);
        return Common_h.FAILURE;
    }
}
