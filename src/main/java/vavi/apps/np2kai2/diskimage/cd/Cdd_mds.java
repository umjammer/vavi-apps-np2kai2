// ported from np2kai: diskimage/cd/cdd_mds.c

package vavi.apps.np2kai2.diskimage.cd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.diskimage.Cddfile;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.MDS_Header;
import vavi.apps.np2kai2.struct.MDS_SessionBlock;
import vavi.apps.np2kai2.struct.MDS_TrackBlock;
import vavi.apps.np2kai2.struct.MDS_TrackExtraBlock;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cdd_mds.c
 */
@SuppressWarnings("unused")
public final class Cdd_mds {

    private Cdd_mds() {}

    public static final int str_mdf = alloc(5, 4);
    public static final int mds_sig = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_mdf, ".mdf");
        init8(mds_sig, 'M', 'E', 'D', 'I', 'A', ' ', 'D', 'E', 'S', 'C', 'R', 'I', 'P', 'T', 'O', 'R');
    }

    /**
     * MDS読み込み
     */
    public static int openmds(int sxsi, int fname) {
        final int fp = enter(14208);
        final int trk = fp + 0;
        final int path = fp + 9504;
        int index = 0;
        int fh = 0;
        final int MDS_H = fp + 13600;
        final int MDS_SB = fp + 13688;
        final int MDS_TB = fp + 13712;
        final int MDS_TEB = fp + 13792;
        int fpos = 0;
        int i = 0;
        final int ex_offset = fp + 13800;
        int total_pregap = 0;
        L2: {
            L1: {
                // MDS_Footer			MDS_F;
                Libc.memset(trk, 0, 99 * _CDTRK.SIZEOF);
                st8(path, 0);
                index = 0;
                // イメージファイルの実体は手抜きで単一"*.mdf"固定
                Milstr.milutf8_ncpy(path, fname, 4096 / 1);
                Dosio.file_cutext(path);
                Dosio.file_catname(path, str_mdf, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh == 0) {
                    break L2;
                }
                // Header読み込み
                if (Dosio.file_read(fh, MDS_H, MDS_Header.SIZEOF) != MDS_Header.SIZEOF) {
                    break L1;
                }
                if (Libc.memcmp(MDS_H + MDS_Header.signature, mds_sig, 16) != 0) {
                    break L1;
                }
                // SessionBlockへシーク後、SessionBlock読み込み
                fpos = ldu8(MDS_H + MDS_Header.sessions_blocks_offset) | ldu8(MDS_H + MDS_Header.sessions_blocks_offset + 1) << 8 | ldu8(MDS_H + MDS_Header.sessions_blocks_offset + 2) << 16 | ldu8(MDS_H + MDS_Header.sessions_blocks_offset + 3) << 24;
                if (Dosio.file_seek(fh, (long) fpos, 0) != (long) fpos) {
                    break L1;
                }
                if (Dosio.file_read(fh, MDS_SB, MDS_SessionBlock.SIZEOF) != MDS_SessionBlock.SIZEOF) {
                    break L1;
                }
                // そのすぐ後にTrackBlockが続いている前提で必要数分TrackBlock読み込み
                // ※MDS_SB.tracks_blocks_offsetに期待した値が入ってない…
                for (i = 0; Integer.compareUnsigned(i, ldu8(MDS_SB + MDS_SessionBlock.num_all_blocks)) < 0; i++) {
                    if (Dosio.file_read(fh, MDS_TB, MDS_TrackBlock.SIZEOF) != MDS_TrackBlock.SIZEOF) {
                        break L1;
                    }
                    // MDS_TRACKMODE_AUDIO
                    // MDS_TRACKMODE_MODE1
                    // のみ、認識対象
                    if (ldu8(MDS_TB + MDS_TrackBlock.mode) == 0xA9 || ldu8(MDS_TB + MDS_TrackBlock.mode) == 0xAA) {
                        st8(trk + index * _CDTRK.SIZEOF + _CDTRK.adr_ctl, ldu8(MDS_TB + MDS_TrackBlock.adr_ctl));
                        st8(trk + index * _CDTRK.SIZEOF + _CDTRK.point, ldu8(MDS_TB + MDS_TrackBlock.point));
                        st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos, (ldu8(MDS_TB + MDS_TrackBlock.min) * 60 + ldu8(MDS_TB + MDS_TrackBlock.sec)) * 75 + ldu8(MDS_TB + MDS_TrackBlock.frame));
                        st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos0, 0);
                        st16(trk + index * _CDTRK.SIZEOF + _CDTRK.sector_size, ldu8(MDS_TB + MDS_TrackBlock.sector_size) | ldu8(MDS_TB + MDS_TrackBlock.sector_size + 1) << 8);
                        st32(trk + index * _CDTRK.SIZEOF + _CDTRK.start_sector, ldu8(MDS_TB + MDS_TrackBlock.start_sector) | ldu8(MDS_TB + MDS_TrackBlock.start_sector + 1) << 8 | ldu8(MDS_TB + MDS_TrackBlock.start_sector + 2) << 16 | ldu8(MDS_TB + MDS_TrackBlock.start_sector + 3) << 24);
                        st64(trk + index * _CDTRK.SIZEOF + _CDTRK.start_offset, ld64(MDS_TB + MDS_TrackBlock.start_offset));
                        st32(ex_offset + index * 4, ldu8(MDS_TB + MDS_TrackBlock.extra_offset) | ldu8(MDS_TB + MDS_TrackBlock.extra_offset + 1) << 8 | ldu8(MDS_TB + MDS_TrackBlock.extra_offset + 2) << 16 | ldu8(MDS_TB + MDS_TrackBlock.extra_offset + 3) << 24);
                        index++;
                    }
                }
                // TrackExtraBlockを読み込んでPREGAP分の補正
                total_pregap = 0;
                for (i = 0; Integer.compareUnsigned(i, index) < 0; i++) {
                    if (ld32(ex_offset + i * 4) != 0) {
                        fpos = ld32(ex_offset + i * 4);
                        if (Dosio.file_seek(fh, (long) fpos, 0) != (long) fpos) {
                            break L1;
                        }
                        if (Dosio.file_read(fh, MDS_TEB, MDS_TrackExtraBlock.SIZEOF) != MDS_TrackExtraBlock.SIZEOF) {
                            break L1;
                        }
                        total_pregap += ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap) | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 1) << 8 | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 2) << 16 | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 3) << 24;
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos) - total_pregap);
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_sectors, ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap) | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 1) << 8 | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 2) << 16 | ldu8(MDS_TEB + MDS_TrackExtraBlock.pregap + 3) << 24);
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.track_sectors, ldu8(MDS_TEB + MDS_TrackExtraBlock.length) | ldu8(MDS_TEB + MDS_TrackExtraBlock.length + 1) << 8 | ldu8(MDS_TEB + MDS_TrackExtraBlock.length + 2) << 16 | ldu8(MDS_TEB + MDS_TrackExtraBlock.length + 3) << 24);
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_sector, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.start_sector) - ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_sectors));
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.end_sector, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.start_sector) + ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.track_sectors) - 1);
                        st64(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset, ld64(trk + i * _CDTRK.SIZEOF + _CDTRK.start_offset));
                        st32(trk + i * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, 0);
                        st64(trk + i * _CDTRK.SIZEOF + _CDTRK.end_offset, ld64(trk + i * _CDTRK.SIZEOF + _CDTRK.start_offset) + (ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.track_sectors) * ldu16(trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size) & 0xffffffffL));
                    }
                }
                if (index == 0) {
                    break L1;
                }
                Cddfile.set_secread(sxsi, trk, index);
                st64(sxsi + _SXSIDEV.totals, (long) (-1));
                Dosio.file_close(fh);
                return leave(fp + 14208, Cddfile.setsxsidev(sxsi, path, trk, index));
            }
            Dosio.file_close(fh);
        }
        leave(fp + 14208);
        return Common_h.FAILURE;
    }
}
