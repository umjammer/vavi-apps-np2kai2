// ported from np2kai: diskimage/cd/cdd_iso.c

package vavi.apps.np2kai2.diskimage.cd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Cddfile;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cdd_iso.c
 */
@SuppressWarnings("unused")
public final class Cdd_iso {

    private Cdd_iso() {}

    /**
     * 指定ファイルをISOイメージとみなして開く
     */
    public static int openiso(int sxsi, int path) {
        final int fp = enter(9504);
        final int trk = fp + 0;
        int trks = 0;
        int fh = 0;
        int sector_size = 0;
        int totals = 0;
        L2: {
            L1: {
                Libc.memset(trk, 0, 99 * _CDTRK.SIZEOF);
                trks = 0;
                fh = Dosio.file_open_rb(path);
                if (fh == 0) {
                    break L2;
                }
                // ファイルサイズが2048byte、2352byte、2448byteのどれかで割り切れるかチェック
                st32(sxsi + _SXSIDEV.read, Cddfile.fp_sec2048_read);
                sector_size = 2048;
                totals = Cddfile.issec2048(fh);
                if (totals < 0) {
                    st32(sxsi + _SXSIDEV.read, Cddfile.fp_sec2352_read_with_ecc);
                    sector_size = 2352;
                    totals = Cddfile.issec2352(fh);
                }
                if (totals < 0) {
                    st32(sxsi + _SXSIDEV.read, Cddfile.fp_sec2448_read);
                    sector_size = 2448;
                    totals = Cddfile.issec2448(fh);
                }
                if (totals < 0) {
                    break L1;
                }
                st8(trk + _CDTRK.adr_ctl, 0x14);
                st8(trk + _CDTRK.point, 1);
                st32(trk + _CDTRK.pos, 0);
                st32(trk + _CDTRK.pos0, 0);
                st16(trk + _CDTRK.sector_size, sector_size);
                st32(trk + _CDTRK.pregap_sector, 0);
                st32(trk + _CDTRK.start_sector, 0);
                st32(trk + _CDTRK.end_sector, totals);
                st32(trk + _CDTRK.img_pregap_sec, 0);
                st32(trk + _CDTRK.img_start_sec, 0);
                st32(trk + _CDTRK.img_end_sec, totals);
                st64(trk + _CDTRK.pregap_offset, 0L);
                st32(trk + _CDTRK.pregap_offset_ex, 0);
                st64(trk + _CDTRK.start_offset, 0L);
                st64(trk + _CDTRK.end_offset, (long) (totals * sector_size));
                st32(trk + _CDTRK.pregap_sectors, 0);
                st32(trk + _CDTRK.track_sectors, totals);
                trks = 1;
                st64(sxsi + _SXSIDEV.totals, (long) totals);
                Dosio.file_close(fh);
                return leave(fp + 9504, Cddfile.setsxsidev(sxsi, path, trk, trks));
            }
            Dosio.file_close(fh);
        }
        leave(fp + 9504);
        return Common_h.FAILURE;
    }
}
