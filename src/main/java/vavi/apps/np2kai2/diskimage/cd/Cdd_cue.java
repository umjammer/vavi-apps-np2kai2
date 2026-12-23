// ported from np2kai: diskimage/cd/cdd_cue.c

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
 * cdd_cue.c
 */
@SuppressWarnings("unused")
public final class Cdd_cue {

    private Cdd_cue() {}

    /**
     * const OEMCHAR str_cue[] = OEMTEXT("cue");	//	CUEシート
     * CDD_CCD.Cで共有するための暫定処置
     */
    public static final int str_track = alloc(6, 4);
    public static final int str_index = alloc(6, 4);
    public static final int str_file = alloc(5, 4);
    public static final int str_binary = alloc(7, 4);
    public static final int str_wave = alloc(5, 4);
    /**
     * static const OEMCHAR str_track[] = OEMTEXT("TRACK");
     */
    public static final int str_pregap = alloc(7, 4);
    /**
     * static const OEMCHAR str_index[] = OEMTEXT("INDEX");
     */
    public static final int str_mode1 = alloc(6, 4);
    public static final int str_mode2 = alloc(6, 4);
    public static final int str_audio = alloc(6, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_track, "TRACK");
        stz(str_index, "INDEX");
        stz(str_file, "FILE");
        stz(str_binary, "BINARY");
        stz(str_wave, "WAVE");
        stz(str_pregap, "PREGAP");
        stz(str_mode1, "MODE1");
        stz(str_mode2, "MODE2");
        stz(str_audio, "AUDIO");
    }

    /**
     * static BRESULT getint2(const OEMCHAR *str, UINT *val) {
     * if ((str[0] < '0') || (str[0] > '9') ||
     * (str[1] < '0') || (str[1] > '9')) {
     * return(FAILURE);
     * }
     * if (val) {
     * *val = ((str[0] - '0') * 10) + (str[1] - '0');
     * }
     * return(SUCCESS);
     * }
     */
    public static int getpos(int str) {
        final int fp = enter(16);
        int m = 0;
        int s = 0;
        int f = 0;
        int idx = 0;
        // 文字位置
        final int sdata = fp + 0;
        fill(sdata, 0, 12);
        st32(sdata, 0);
        // 数値バッファ
        int sdatapos = 0;
        // 数値バッファの格納位置
        int numdig = 0;
        // 通知の桁数
        while (lds8(str + idx) != 0) {
            // NULL文字まで続ける
            if ('0' <= lds8(str + idx) && lds8(str + idx) <= '9') {
                // 0から9の数字ならバッファに入れる
                st32(sdata + sdatapos * 4, ld32(sdata + sdatapos * 4) * 10);
                // 桁上げ
                st32(sdata + sdatapos * 4, ld32(sdata + sdatapos * 4) + (lds8(str + idx) - '0'));
                numdig++;
            } else if (lds8(str + idx) == ':' && numdig >= 1) {
                // 「:」なら区切り文字（ただし、数字が一桁も無い場合は不正扱い）
                if (sdatapos == 2) {
                    break;
                }
                sdatapos++;
                // 格納位置変更
                numdig = 0;
            } else {
                leave(fp + 16);
                return 0;
            }
            idx++;
        }
        sdatapos++;
        // データ数にするために1を足す
        if (sdatapos != 3) {
            leave(fp + 16);
            return 0;
        }
        m = ld32(sdata);
        s = ld32(sdata + 4);
        f = ld32(sdata + 8);
        return leave(fp + 16, (m * 60 + s) * 75 + f);
    }

    /**
     * CUEシート読み込み
     */
    public static int opencue(int sxsi, int fname) {
        final int fp = enter(14160);
        final int trk = fp + 0;
        final int path = fp + 9504;
        int index = 0;
        int curtrk = 0;
        int curtype = 0;
        int tfh = 0;
        final int buf_mode = fp + 13600;
        final int buf = fp + 13612;
        final int argv = fp + 14124;
        int argc = 0;
        int curssize = 0;
        int curpos0 = 0;
        int curpregap = 0;
        int pregapoffset = 0;
        L2: {
            L1: {
                curssize = 0;
                pregapoffset = 0;
                Libc.memset(trk, 0, 99 * _CDTRK.SIZEOF);
                st8(path, 0);
                index = 0;
                curtrk = 1;
                curtype = 0x14;
                curpos0 = 0;
                curpregap = 0;
                tfh = Textfile.textfile_open(fname, 0x800);
                if (tfh == 0) {
                    break L2;
                }
                while (Textfile.textfile_read(tfh, buf, 512 / 1) == Common_h.SUCCESS) {
                    argc = Milstr.milstr_getarg(buf, argv, 32 / 4);
                    if (argc >= 3 && Milstr.milutf8_cmp(ld32(argv), str_file) == 0) {
                        // FILE
                        if (Milstr.milutf8_cmp(ld32(argv + (argc - 1) * 4), str_binary) == 0 && lds8(path) == 0) {
                            // BINARY
                            Milstr.milutf8_ncpy(path, fname, 4096 / 1);
                            Dosio.file_cutname(path);
                            Dosio.file_catname(path, ld32(argv + 4), 4096 / 1);
                        }
                    } else if (argc >= 3 && Milstr.milutf8_cmp(ld32(argv), str_track) == 0) {
                        // TRACK
                        curtrk = Milstr.milstr_solveINT(ld32(argv + 4)) & 0xff;
                        Milstr.milutf8_ncpy(buf_mode, ld32(argv + 8), 6 / 1);
                        if (Milstr.milutf8_cmp(buf_mode, str_mode1) == 0) {
                            // MODE1/????
                            curtype = 0x14;
                            curssize = Milstr.milstr_solveINT(ld32(argv + 8) + 6) & 0xffff;
                        } else if (Milstr.milutf8_cmp(buf_mode, str_mode2) == 0) {
                            // MODE2/????
                            curtype = 0x14;
                            curssize = Milstr.milstr_solveINT(ld32(argv + 8) + 6) & 0xffff;
                        } else if (Milstr.milutf8_cmp(ld32(argv + 8), str_audio) == 0) {
                            // AUDIO
                            curtype = 0x10;
                            curssize = 2352;
                        }
                    } else if (argc >= 2 && Milstr.milutf8_cmp(ld32(argv), str_pregap) == 0) {
                        // PREGAP
                        curpregap = getpos(ld32(argv + 4));
                    } else if (argc >= 3 && Milstr.milutf8_cmp(ld32(argv), str_index) == 0) {
                        // INDEX ??
                        if (Integer.compareUnsigned(index, 99 * _CDTRK.SIZEOF / _CDTRK.SIZEOF) < 0) {
                            if ((Milstr.milstr_solveINT(ld32(argv + 4)) & 0xff) == 0) {
                                // INDEX 00
                                curpos0 = getpos(ld32(argv + 8));
                                continue;
                            }
                            if ((Milstr.milstr_solveINT(ld32(argv + 4)) & 0xff) != 1) {
                                // INDEX 01以外
                                continue;
                            }
                            {
                                int index1pos = 0;
                                int index0pos = 0;
                                if (index != 0) {
                                    pregapoffset += curpregap;
                                }
                                index1pos = getpos(ld32(argv + 8));
                                index0pos = curpos0 == 0 ? index1pos : curpos0;
                                st8(trk + index * _CDTRK.SIZEOF + _CDTRK.adr_ctl, curtype & 0xff);
                                st8(trk + index * _CDTRK.SIZEOF + _CDTRK.point, curtrk);
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos, pregapoffset + index1pos);
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pos0, pregapoffset + index0pos);
                                st16(trk + index * _CDTRK.SIZEOF + _CDTRK.sector_size, curssize);
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pregap_sectors, curpregap + (index1pos - index0pos));
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.img_pregap_sec, index0pos);
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.img_start_sec, index1pos);
                                st32(trk + index * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex, pregapoffset);
                            }
                            // trk[index].pregap_sector	= trk[index].start_sector - trk[index].pregap_sectors;
                            index++;
                            curpregap = 0;
                            curpos0 = 0;
                        }
                    }
                }
                if (index == 0) {
                    break L1;
                }
                Cddfile.set_secread(sxsi, trk, index);
                st64(sxsi + _SXSIDEV.totals, (long) (-1));
                Textfile.textfile_close(tfh);
                return leave(fp + 14160, Cddfile.setsxsidev(sxsi, path, trk, index));
            }
            Textfile.textfile_close(tfh);
        }
        leave(fp + 14160);
        return Common_h.FAILURE;
    }
}
