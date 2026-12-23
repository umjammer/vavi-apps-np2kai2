// ported from np2kai: diskimage/cd/cdd_nrg.c

package vavi.apps.np2kai2.diskimage.cd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Cddfile;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.NRG_BlockIDs;
import vavi.apps.np2kai2.struct.NRG_CUE_Block;
import vavi.apps.np2kai2.struct.NRG_DAO_Block32;
import vavi.apps.np2kai2.struct.NRG_DAO_Block64;
import vavi.apps.np2kai2.struct.NRG_DAO_Header;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cdd_nrg.c
 */
@SuppressWarnings("unused")
public final class Cdd_nrg {

    private Cdd_nrg() {}

    public static final int nrg_sig_new = alloc(4, 4);
    public static final int nrg_sig_old = alloc(4, 4);
    public static final int NRGBlockID = alloc(11 * NRG_BlockIDs.SIZEOF, 4);

    static final int s_0 = cstr("CUEX");
    static final int s_1 = cstr("CUES");
    static final int s_2 = cstr("ETN2");
    static final int s_3 = cstr("ETNF");
    static final int s_4 = cstr("DAOX");
    static final int s_5 = cstr("DAOI");
    static final int s_6 = cstr("CDTX");
    static final int s_7 = cstr("SINF");
    static final int s_8 = cstr("MTYP");
    static final int s_9 = cstr("END!");

    /** initial values of the static data */
    public static void init_() {
        init8(nrg_sig_new, 'N', 'E', 'R', '5');
        init8(nrg_sig_old, 'N', 'E', 'R', 'O');
        st32(NRGBlockID + NRG_BlockIDs.block_id, s_0);
        st32(NRGBlockID + NRG_BlockIDs.subblock_length, 8);
        st32(NRGBlockID + 1 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_1);
        st32(NRGBlockID + 1 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_length, 8);
        st32(NRGBlockID + 2 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_2);
        st32(NRGBlockID + 2 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_length, 32);
        st32(NRGBlockID + 3 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_3);
        st32(NRGBlockID + 3 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_length, 20);
        st32(NRGBlockID + 4 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_4);
        st32(NRGBlockID + 4 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_offset, 22);
        st32(NRGBlockID + 4 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_length, 42);
        st32(NRGBlockID + 5 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_5);
        st32(NRGBlockID + 5 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_offset, 22);
        st32(NRGBlockID + 5 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.subblock_length, 30);
        st32(NRGBlockID + 6 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_6);
        st32(NRGBlockID + 7 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_7);
        st32(NRGBlockID + 8 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_8);
        st32(NRGBlockID + 9 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id, s_9);
    }

    /**
     * NRG読み込み
     * ※手抜き実装なのでCUExブロックとDAOxブロックの間(？)にETNxブロックが
     * 存在しているイメージは読み込み失敗する
     */
    public static int opennrg(int sxsi, int fname) {
        final int fp = enter(9648);
        final int trk = fp + 0;
        int index = 0;
        int fh = 0;
        long filesize = 0;
        long trailer_offset = 0;
        long data_length = 0;
        final int sig = fp + 9504;
        int nrg_ver = 0;
        int i = 0;
        int total_sec = 0;
        L2: {
            L1: {
                Libc.memset(trk, 0, 99 * _CDTRK.SIZEOF);
                index = 0;
                nrg_ver = 0;
                fh = Dosio.file_open_rb(fname);
                if (fh == 0) {
                    break L2;
                }
                filesize = Dosio.file_getsize(fh);
                Dosio.file_seek(fh, (long) (-12), 2);
                // 末尾から12byte位置へ
                if (Dosio.file_read(fh, sig, 4) != 4) {
                    break L1;
                }
                if (Libc.memcmp(sig, nrg_sig_new, 4) == 0) {
                    // New format, 64-bit offset
                    final int tmp_offset_p = fp + 9512;
                    st64(tmp_offset_p, 0L);
                    if (Dosio.file_read(fh, tmp_offset_p, 8) != 8) {
                        break L1;
                    }
                    trailer_offset = ld64(tmp_offset_p) << 56 | ld64(tmp_offset_p) << 40 & 0x00ff000000000000L | ld64(tmp_offset_p) << 24 & 0x0000ff0000000000L | ld64(tmp_offset_p) << 8 & 0x000000ff00000000L | ld64(tmp_offset_p) >>> 8 & (0x00000000ff000000 & 0xffffffffL) | ld64(tmp_offset_p) >>> 24 & (long) 0x0000000000ff0000 | ld64(tmp_offset_p) >>> 40 & (long) 0x000000000000ff00 | ld64(tmp_offset_p) >>> 56 & (long) 0x00000000000000ff;
                    data_length = filesize - 12L - trailer_offset;
                } else {
                    // Try old format, with 32-bit offset
                    Dosio.file_seek(fh, (long) (-8), 2);
                    // 末尾から8byte位置へ
                    if (Dosio.file_read(fh, sig, 4) != 4) {
                        break L1;
                    }
                    if (Libc.memcmp(sig, nrg_sig_old, 4) == 0) {
                        final int tmp_offset_p = fp + 9520;
                        st32(tmp_offset_p, 0);
                        if (Dosio.file_read(fh, tmp_offset_p, 4) != 4) {
                            break L1;
                        }
                        trailer_offset = (ld32(tmp_offset_p) << 24 | ld32(tmp_offset_p) << 8 & 0x00ff0000 | ld32(tmp_offset_p) >>> 8 & 0x0000ff00 | ld32(tmp_offset_p) >>> 24 & 0x000000ff) & 0xffffffffL;
                        data_length = filesize - 8L - trailer_offset;
                        nrg_ver = 1;
                    } else {
                        // Unknown signature, can't handle the file
                        break L1;
                    }
                }
                Dosio.file_seek(fh, trailer_offset, 0);
                if (Dosio.file_read(fh, sig, 4) != 4) {
                    break L1;
                }
                // CUEX、CUESブロック読み込み
                if (Libc.memcmp(sig, ld32(NRGBlockID + NRG_BlockIDs.block_id), 4) == 0 || Libc.memcmp(sig, ld32(NRGBlockID + 1 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id), 4) == 0) {
                    final int tmp_size_p = fp + 9524;
                    int blk_size = 0;
                    if (Dosio.file_read(fh, tmp_size_p, 4) != 4) {
                        break L1;
                    }
                    blk_size = ld32(tmp_size_p) << 24 | ld32(tmp_size_p) << 8 & 0x00ff0000 | ld32(tmp_size_p) >>> 8 & 0x0000ff00 | ld32(tmp_size_p) >>> 24 & 0x000000ff;
                    for (i = 0; Integer.compareUnsigned(i, Integer.divideUnsigned(blk_size, NRG_CUE_Block.SIZEOF)) < 0; i++) {
                        final int NRG_CB = fp + 9528;
                        if (Dosio.file_read(fh, NRG_CB, NRG_CUE_Block.SIZEOF) != NRG_CUE_Block.SIZEOF) {
                            break L1;
                        }
                        if (ldu8(NRG_CB + NRG_CUE_Block.index) == 0x00 && ldu8(NRG_CB + NRG_CUE_Block.track) >= 0x02) {
                            // モノによってトラック番号偽っているCD-ROMがあるっぽい？
                            // trk[NRG_CB.track].pos0		= UINT32_FROM_BE(NRG_CB.start_sector);
                            st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos0, ld32(NRG_CB + NRG_CUE_Block.start_sector) << 24 | ld32(NRG_CB + NRG_CUE_Block.start_sector) << 8 & 0x00ff0000 | ld32(NRG_CB + NRG_CUE_Block.start_sector) >>> 8 & 0x0000ff00 | ld32(NRG_CB + NRG_CUE_Block.start_sector) >>> 24 & 0x000000ff);
                        }
                        if (ldu8(NRG_CB + NRG_CUE_Block.index) == 0x01 && ldu8(NRG_CB + NRG_CUE_Block.track) != 0xAA) {
                            st8(trk + index * _CDTRK.SIZEOF + _CDTRK.adr_ctl, (ldu8(NRG_CB + NRG_CUE_Block.adr_ctl) << 4 | ldu8(NRG_CB + NRG_CUE_Block.adr_ctl) >> 4) & 0xff);
                            // モノによってトラック番号偽っているCD-ROMがあるっぽい？
                            // trk[index].point	= NRG_CB.track;
                            st8(trk + index * _CDTRK.SIZEOF + _CDTRK.point, index + 1 & 0xff);
                            st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos, ld32(NRG_CB + NRG_CUE_Block.start_sector) << 24 | ld32(NRG_CB + NRG_CUE_Block.start_sector) << 8 & 0x00ff0000 | ld32(NRG_CB + NRG_CUE_Block.start_sector) >>> 8 & 0x0000ff00 | ld32(NRG_CB + NRG_CUE_Block.start_sector) >>> 24 & 0x000000ff);
                            index++;
                        }
                    }
                } else {
                    // 最初がCUExブロック以外なら未対応
                    break L1;
                }
                if (Dosio.file_read(fh, sig, 4) != 4) {
                    break L1;
                }
                // DAOX、DAOIブロック読み込み
                if (Libc.memcmp(sig, ld32(NRGBlockID + 4 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id), 4) == 0 || Libc.memcmp(sig, ld32(NRGBlockID + 5 * NRG_BlockIDs.SIZEOF + NRG_BlockIDs.block_id), 4) == 0) {
                    final int tmp_size_p = fp + 9536;
                    int blk_size = 0;
                    final int NRG_DH = fp + 9540;
                    if (Dosio.file_read(fh, tmp_size_p, 4) != 4) {
                        break L1;
                    }
                    blk_size = ld32(tmp_size_p) << 24 | ld32(tmp_size_p) << 8 & 0x00ff0000 | ld32(tmp_size_p) >>> 8 & 0x0000ff00 | ld32(tmp_size_p) >>> 24 & 0x000000ff;
                    if (Dosio.file_read(fh, NRG_DH, NRG_DAO_Header.SIZEOF) != NRG_DAO_Header.SIZEOF) {
                        break L1;
                    }
                    blk_size -= NRG_DAO_Header.SIZEOF;
                    if (nrg_ver == 0) {
                        for (i = 0; Integer.compareUnsigned(i, Integer.divideUnsigned(blk_size, NRG_DAO_Block64.SIZEOF)) < 0; i++) {
                            final int NRG_DB = fp + 9564;
                            if (Dosio.file_read(fh, NRG_DB, NRG_DAO_Block64.SIZEOF) != NRG_DAO_Block64.SIZEOF) {
                                break L1;
                            }
                            st16(trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size, (ldu16(NRG_DB + NRG_DAO_Block64.sector_size) << 8 | ldu16(NRG_DB + NRG_DAO_Block64.sector_size) >> 8 & 0x00ff) & 0xffff);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset, ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) << 56 | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) << 40 & 0x00ff000000000000L | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) << 24 & 0x0000ff0000000000L | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) << 8 & 0x000000ff00000000L | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) >>> 8 & (0x00000000ff000000 & 0xffffffffL) | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) >>> 24 & (long) 0x0000000000ff0000 | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) >>> 40 & (long) 0x000000000000ff00 | ld64(NRG_DB + NRG_DAO_Block64.pregap_offset) >>> 56 & (long) 0x00000000000000ff);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.start_offset, ld64(NRG_DB + NRG_DAO_Block64.start_offset) << 56 | ld64(NRG_DB + NRG_DAO_Block64.start_offset) << 40 & 0x00ff000000000000L | ld64(NRG_DB + NRG_DAO_Block64.start_offset) << 24 & 0x0000ff0000000000L | ld64(NRG_DB + NRG_DAO_Block64.start_offset) << 8 & 0x000000ff00000000L | ld64(NRG_DB + NRG_DAO_Block64.start_offset) >>> 8 & (0x00000000ff000000 & 0xffffffffL) | ld64(NRG_DB + NRG_DAO_Block64.start_offset) >>> 24 & (long) 0x0000000000ff0000 | ld64(NRG_DB + NRG_DAO_Block64.start_offset) >>> 40 & (long) 0x000000000000ff00 | ld64(NRG_DB + NRG_DAO_Block64.start_offset) >>> 56 & (long) 0x00000000000000ff);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.end_offset, ld64(NRG_DB + NRG_DAO_Block64.end_offset) << 56 | ld64(NRG_DB + NRG_DAO_Block64.end_offset) << 40 & 0x00ff000000000000L | ld64(NRG_DB + NRG_DAO_Block64.end_offset) << 24 & 0x0000ff0000000000L | ld64(NRG_DB + NRG_DAO_Block64.end_offset) << 8 & 0x000000ff00000000L | ld64(NRG_DB + NRG_DAO_Block64.end_offset) >>> 8 & (0x00000000ff000000 & 0xffffffffL) | ld64(NRG_DB + NRG_DAO_Block64.end_offset) >>> 24 & (long) 0x0000000000ff0000 | ld64(NRG_DB + NRG_DAO_Block64.end_offset) >>> 40 & (long) 0x000000000000ff00 | ld64(NRG_DB + NRG_DAO_Block64.end_offset) >>> 56 & (long) 0x00000000000000ff);
                            st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, 0);
                        }
                    } else {
                        for (i = 0; Integer.compareUnsigned(i, Integer.divideUnsigned(blk_size, NRG_DAO_Block32.SIZEOF)) < 0; i++) {
                            final int NRG_DB = fp + 9608;
                            if (Dosio.file_read(fh, NRG_DB, NRG_DAO_Block32.SIZEOF) != NRG_DAO_Block32.SIZEOF) {
                                break L1;
                            }
                            st16(trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size, (ldu16(NRG_DB + NRG_DAO_Block32.sector_size) << 8 | ldu16(NRG_DB + NRG_DAO_Block32.sector_size) >> 8 & 0x00ff) & 0xffff);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset, (ld32(NRG_DB + NRG_DAO_Block32.pregap_offset) << 24 | ld32(NRG_DB + NRG_DAO_Block32.pregap_offset) << 8 & 0x00ff0000 | ld32(NRG_DB + NRG_DAO_Block32.pregap_offset) >>> 8 & 0x0000ff00 | ld32(NRG_DB + NRG_DAO_Block32.pregap_offset) >>> 24 & 0x000000ff) & 0xffffffffL);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.start_offset, (ld32(NRG_DB + NRG_DAO_Block32.start_offset) << 24 | ld32(NRG_DB + NRG_DAO_Block32.start_offset) << 8 & 0x00ff0000 | ld32(NRG_DB + NRG_DAO_Block32.start_offset) >>> 8 & 0x0000ff00 | ld32(NRG_DB + NRG_DAO_Block32.start_offset) >>> 24 & 0x000000ff) & 0xffffffffL);
                            st64(trk + i * _CDTRK.SIZEOF + _CDTRK.end_offset, (ld32(NRG_DB + NRG_DAO_Block32.end_offset) << 24 | ld32(NRG_DB + NRG_DAO_Block32.end_offset) << 8 & 0x00ff0000 | ld32(NRG_DB + NRG_DAO_Block32.end_offset) >>> 8 & 0x0000ff00 | ld32(NRG_DB + NRG_DAO_Block32.end_offset) >>> 24 & 0x000000ff) & 0xffffffffL);
                            st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, 0);
                        }
                    }
                } else {
                    // ２番目ががDAOxブロック以外なら未対応
                    break L1;
                }
                if (index == 0) {
                    break L1;
                }
                Cddfile.set_secread(sxsi, trk, index);
                total_sec = Cddfile.set_trkinfo(fh, trk, index, trailer_offset);
                if (total_sec < 0) {
                    break L1;
                }
                // リードアウト？ポストギャップ？分150セクタ引く
                st64(sxsi + _SXSIDEV.totals, (long) (total_sec - 150));
                Dosio.file_close(fh);
                return leave(fp + 9648, Cddfile.setsxsidev(sxsi, fname, trk, index));
            }
            Dosio.file_close(fh);
        }
        leave(fp + 9648);
        return Common_h.FAILURE;
    }
}
