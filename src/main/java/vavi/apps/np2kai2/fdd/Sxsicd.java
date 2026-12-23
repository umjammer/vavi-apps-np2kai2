// ported from np2kai: fdd/sxsicd.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.diskimage.Img_strres;
import vavi.apps.np2kai2.diskimage.cd.Cdd_ccd;
import vavi.apps.np2kai2.diskimage.cd.Cdd_cue;
import vavi.apps.np2kai2.diskimage.cd.Cdd_iso;
import vavi.apps.np2kai2.diskimage.cd.Cdd_mds;
import vavi.apps.np2kai2.diskimage.cd.Cdd_nrg;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct._CDINFO;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsicd.c
 */
@SuppressWarnings("unused")
public final class Sxsicd {

    private Sxsicd() {}

    public static int sxsicd_open(int sxsi, int fname) {
        int ext = 0;
        // XXX: 手抜き判定注意（実CDドライブ）
        // とりあえず拡張子で判断
        ext = Dosio.file_getext(fname);
        if (Milstr.milutf8_cmp(ext, Img_strres.str_cue) == 0) {
            // CUEシート(*.cue)
            return Cdd_cue.opencue(sxsi, fname);
        } else if (Milstr.milutf8_cmp(ext, Img_strres.str_ccd) == 0) {
            // CloneCD(*.ccd)に対応
            return Cdd_ccd.openccd(sxsi, fname);
        } else if (Milstr.milutf8_cmp(ext, Img_strres.str_cdm) == 0) {
            // CD Manipulator(*.cdm)に対応(読み方はCloneCDと一緒)
            return Cdd_ccd.openccd(sxsi, fname);
        } else if (Milstr.milutf8_cmp(ext, Img_strres.str_mds) == 0) {
            // Media Descriptor(*.mds)に対応
            return Cdd_mds.openmds(sxsi, fname);
        } else if (Milstr.milutf8_cmp(ext, Img_strres.str_nrg) == 0) {
            // Nero(*.nrg)に対応
            return Cdd_nrg.opennrg(sxsi, fname);
        }
        // libcdio で全フォーマット対応
        return Cdd_iso.openiso(sxsi, fname);
    }

    public static int sxsicd_gettrk(int sxsi, int tracks) {
        int cdinfo = 0;
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        if (tracks != 0) {
            st32(tracks, ld32(cdinfo + _CDINFO.trks));
        }
        return cdinfo + _CDINFO.trk;
    }

    public static int sxsicd_readraw(int sxsi, long pos, int buf) {
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int secsize = 0;
        int i = 0;
        int secs = 0;
        // UINT64	trk_offset;
        int isPhysicalCD = 0;
        // 範囲外は失敗
        if (pos < 0L || ld64(sxsi + _SXSIDEV.totals) < pos) {
            return Common_h.FAILURE;
        }
        cdinfo = ld32(sxsi + _SXSIDEV.hdl);
        // XXX: 事前に判定して記録しておくべき･･･
        if (ld32(cdinfo + _CDINFO.trks) == 0) {
            return Common_h.FAILURE;
        }
        // pos位置のセクタサイズを取得
        for (i = ld32(cdinfo + _CDINFO.trks) - 1; i >= 0; i--) {
            if (Integer.compareUnsigned(ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.pos), (int) pos) <= 0) {
                secsize = ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size);
                break;
            }
        }
        if (secsize == 0) {
            return Common_h.FAILURE;
        }
        if (secsize == 2048 && isPhysicalCD == 0) {
            return Common_h.FAILURE;
        }
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        fh = ld32(ld32(sxsi + _SXSIDEV.hdl) + _CDINFO.fh);
        fpos = 0L;
        secs = 0;
        for (i = 0; Integer.compareUnsigned(i, ld32(cdinfo + _CDINFO.trks)) < 0; i++) {
            if (Integer.compareUnsigned(ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec), (int) pos) <= 0 && Integer.compareUnsigned((int) pos, ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.end_sec)) <= 0) {
                fpos += (pos - (secs & 0xffffffffL)) * (long) ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size);
                break;
            }
            fpos += (ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors) & 0xffffffffL) * (long) ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size);
            secs += ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors);
        }
        fpos += ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
        if (Dosio.file_seek(fh, fpos, 0) != fpos || Dosio.file_read(fh, buf, 2352) != 2352) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int sxsicd_readraw_forhash(int sxsi, int uSecNo, int pu8Buf, int puSize) {
        int uRes = 0;
        int cdinfo = 0;
        int fh = 0;
        long fpos = 0;
        int secsize = 0;
        int i = 0;
        int secs = 0;
        if (pu8Buf == 0 || puSize == 0) {
            uRes = 1;
        }
        if (uRes == 0) {
            cdinfo = ld32(sxsi + _SXSIDEV.hdl);
            if (cdinfo == 0) {
                uRes = 2;
            }
        }
        if (uRes == 0) {
            fh = ld32(ld32(sxsi + _SXSIDEV.hdl) + _CDINFO.fh);
            if (fh == 0) {
                uRes = 5;
            }
        }
        if (uRes == 0) {
            fpos = 0L;
            secs = 0;
            for (i = 0; Integer.compareUnsigned(i, ld32(cdinfo + _CDINFO.trks)) < 0; i++) {
                if (Integer.compareUnsigned(ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec), uSecNo) <= 0 && Integer.compareUnsigned(uSecNo, ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec) + ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors)) <= 0) {
                    fpos += (uSecNo - secs) * ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size) & 0xffffffffL;
                    secsize = ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size);
                    break;
                }
                fpos += ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors) * ldu16(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sector_size) & 0xffffffffL;
                secs += ld32(cdinfo + _CDINFO.trk + i * _CDTRK.SIZEOF + _CDTRK.sectors);
            }
            fpos += ld64(cdinfo + _CDINFO.trk + _CDTRK.start_offset);
            if (Dosio.file_seek(fh, fpos, 0) != fpos) {
                uRes = 6;
            }
        }
        if (uRes == 0) {
            st32(puSize, Dosio.file_read(fh, pu8Buf, secsize));
        }
        if (uRes != 0) {
            st32(puSize, 0);
        }
        return uRes;
    }
}
