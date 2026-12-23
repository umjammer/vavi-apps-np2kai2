// ported from np2kai: diskimage/cd/cdd_ccd.c

package vavi.apps.np2kai2.diskimage.cd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Textfile;
import vavi.apps.np2kai2.diskimage.Cddfile;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cdd_ccd.c
 */
@SuppressWarnings("unused")
public final class Cdd_ccd {

    private Cdd_ccd() {}

    public static final int str_img = alloc(5, 4);
    public static final int str__mode1 = alloc(7, 4);
    public static final int str__mode0 = alloc(7, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_img, ".img");
        stz(str__mode1, "MODE=1");
        stz(str__mode0, "MODE=0");
    }

    /**
     * CCD(&CDM)読み込み
     */
    public static int openccd(int sxsi, int fname) {
        final int fp = enter(14144);
        final int trk = fp + 0;
        final int path = fp + 9504;
        int index = 0;
        int curssize = 0;
        int curtrk = 0;
        int curtype = 0;
        int curpos0 = 0;
        int tfh = 0;
        final int buf = fp + 13600;
        final int argv = fp + 14112;
        int argc = 0;
        L2: {
            L1: {
                Libc.memset(trk, 0, 99 * _CDTRK.SIZEOF);
                st8(path, 0);
                index = 0;
                curssize = 2352;
                // セクタサイズは2352byte固定…でいいのかな？
                curtrk = 1;
                curtype = 0x14;
                curpos0 = 0;
                // イメージファイルの実体は"*.img"固定…でいいのかな？
                Milstr.milutf8_ncpy(path, fname, 4096 / 1);
                Dosio.file_cutext(path);
                Dosio.file_catname(path, str_img, 4096 / 1);
                tfh = Textfile.textfile_open(fname, 0x800);
                if (tfh == 0) {
                    break L2;
                }
                while (Textfile.textfile_read(tfh, buf, 512 / 1) == Common_h.SUCCESS) {
                    if (Milstr.milutf8_cmp(buf, str__mode1) == 0) {
                        curtype = 0x14;
                    } else if (Milstr.milutf8_cmp(buf, str__mode0) == 0) {
                        curtype = 0x10;
                    }
                    argc = Milstr.milstr_getarg(buf, argv, 32 / 4);
                    if (argc >= 2 && Milstr.milutf8_cmp(ld32(argv) + 1, Cdd_cue.str_track) == 0) {
                        curtrk = Milstr.milstr_solveINT(ld32(argv + 4)) & 0xff;
                    } else if (argc >= 2 && Milstr.milutf8_cmp(ld32(argv), Cdd_cue.str_index) == 0) {
                        if (Integer.compareUnsigned(index, 99 * _CDTRK.SIZEOF / _CDTRK.SIZEOF) < 0) {
                            // "INDEX 0"、セクタを記録
                            if ((Milstr.milstr_solveINT(ld32(argv + 4)) & 0xff) == 0) {
                                curpos0 = Milstr.milstr_solveINT(ld32(argv + 4) + 2);
                                continue;
                            }
                            st8(trk + index * _CDTRK.SIZEOF + _CDTRK.adr_ctl, curtype & 0xff);
                            st8(trk + index * _CDTRK.SIZEOF + _CDTRK.point, curtrk);
                            st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos, Milstr.milstr_solveINT(ld32(argv + 4) + 2));
                            st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos0, curpos0);
                            st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, 0);
                            st16(trk + index * _CDTRK.SIZEOF + _CDTRK.sector_size, curssize);
                            index++;
                            curpos0 = 0;
                        }
                    }
                }
                if (index == 0) {
                    break L1;
                }
                st32(sxsi + _SXSIDEV.read, Cddfile.fp_sec2352_read_with_ecc);
                // sec2352_read;
                st64(sxsi + _SXSIDEV.totals, (long) (-1));
                Textfile.textfile_close(tfh);
                return leave(fp + 14144, Cddfile.setsxsidev(sxsi, path, trk, index));
            }
            Textfile.textfile_close(tfh);
        }
        leave(fp + 14144);
        return Common_h.FAILURE;
    }
}
