// ported from np2kai: diskimage/fddfile.c

package vavi.apps.np2kai2.diskimage;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.diskimage.fd.Fdd_bkdsk;
import vavi.apps.np2kai2.diskimage.fd.Fdd_d88;
import vavi.apps.np2kai2.diskimage.fd.Fdd_dcp;
import vavi.apps.np2kai2.diskimage.fd.Fdd_nfd;
import vavi.apps.np2kai2.diskimage.fd.Fdd_vfdd;
import vavi.apps.np2kai2.diskimage.fd.Fdd_xdf;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct._NFDINFO;
import vavi.apps.np2kai2.struct._XDFINFO;
import vavi.apps.np2kai2.struct.fdinfo;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fddfile.c
 */
@SuppressWarnings("unused")
public final class Fddfile {

    private Fddfile() {}

    public static final int fddfile = alloc(4 * _FDDFILE.SIZEOF, 4);
    public static final int fddfunc = alloc(4 * _FDDFUNC.SIZEOF, 4);
    public static int fddlasterror;
    public static int fddbioscmd;

    public static final int fp_fdd_diskaccess_common = fn((Fn.I_I) Fddfile::fdd_diskaccess_common);
    public static final int fp_fdd_dummy_xxx = fn((Fn.I_I) Fddfile::fdd_dummy_xxx);
    public static final int fp_fdd_eject_xxx = fn((Fn.I_I) Fddfile::fdd_eject_xxx);
    public static final int fp_fdd_formating_xxx = fn((Fn.I_II) Fddfile::fdd_formating_xxx);
    public static final int fp_fdd_isformating_xxx = fn((Fn.I_I) Fddfile::fdd_isformating_xxx);
    public static final int fp_fdd_readid_common = fn((Fn.I_I) Fddfile::fdd_readid_common);
    public static final int fp_fdd_seek_common = fn((Fn.I_I) Fddfile::fdd_seek_common);
    public static final int fp_fdd_seeksector_common = fn((Fn.I_I) Fddfile::fdd_seeksector_common);

    /**
     * 追加(kai9)
     */
    public static void fddfunc_init(int fdd_fn) {
        st32(fdd_fn + _FDDFUNC.eject, fp_fdd_eject_xxx);
        st32(fdd_fn + _FDDFUNC.diskaccess, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.seek, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.seeksector, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.readdiag, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.read, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.write, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.readid, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.writeid, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formatinit, fp_fdd_dummy_xxx);
        st32(fdd_fn + _FDDFUNC.formating, fp_fdd_formating_xxx);
        st32(fdd_fn + _FDDFUNC.isformating, fp_fdd_isformating_xxx);
        st8(fdd_fn + _FDDFUNC.fdcresult, 1 == 0 ? 1 : 0);
    }

    public static void fddfile_initialize() {
        int i = 0;
        // とりあえずダミーで埋めておく(Kai1)
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            fddfunc_init(fddfunc + i * _FDDFUNC.SIZEOF);
        }
        Libc.memset(fddfile, 0, 4 * _FDDFILE.SIZEOF);
    }

    public static void fddfile_reset2dmode() {
    }

    public static int fdd_diskname(int drv) {
        if (drv >= 4) {
            return 0;
        }
        return fddfile + drv * _FDDFILE.SIZEOF + _FDDFILE.fname;
    }

    public static int fdd_getfileex(int drv, int ftype, int ro) {
        int fdd = 0;
        if (drv >= 4) {
            return Strres.str_null;
        }
        fdd = fddfile + drv * _FDDFILE.SIZEOF;
        if (ftype != 0) {
            st32(ftype, ld32(fdd + _FDDFILE.ftype));
        }
        if (ro != 0) {
            st32(ro, ld32(fdd + _FDDFILE.ro));
        }
        return fdd + _FDDFILE.fname;
    }

    public static int fdd_diskready(int drv) {
        if (drv >= 4 || lds8(fddfile + drv * _FDDFILE.SIZEOF + _FDDFILE.fname) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int fdd_diskprotect(int drv) {
        if (drv >= 4 || ldu8(fddfile + drv * _FDDFILE.SIZEOF + _FDDFILE.protect) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int fdd_set(int drv, int fname, int ftype, int ro) {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        int fddtype = 0;
        int p = 0;
        int r = 0;
        if (drv >= 4) {
            return Common_h.FAILURE;
        }
        fddtype = ftype;
        if (fddtype == Common_h.FTYPE_NONE) {
            p = Dosio.file_getext(fname);
            if (Milstr.milutf8_cmp(p, Strres.str_d88) == 0 || Milstr.milutf8_cmp(p, Strres.str_88d) == 0 || Milstr.milutf8_cmp(p, Strres.str_d98) == 0 || Milstr.milutf8_cmp(p, Strres.str_98d) == 0) {
                fddtype = Common_h.FTYPE_D88;
            } else if (Milstr.milutf8_cmp(p, Strres.str_fdi) == 0) {
                fddtype = Common_h.FTYPE_FDI;
            } else if (Milstr.milutf8_cmp(p, Img_strres.str_dcp) == 0 || Milstr.milutf8_cmp(p, Img_strres.str_dcu) == 0) {
                fddtype = Img_common_h.FTYPE_DCP;
            } else if (Milstr.milutf8_cmp(p, Img_strres.str_nfd) == 0) {
                fddtype = Img_common_h.FTYPE_NFD;
            } else if (Milstr.milutf8_cmp(p, Img_strres.str_vfdd) == 0) {
                fddtype = Img_common_h.FTYPE_VFDD;
            } else {
                fddtype = Common_h.FTYPE_BETA;
            }
        }
        fdd = fddfile + drv * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + drv * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        Fn.I_I(ld32(fdd_fn + _FDDFUNC.eject)).call(fdd);
        // 念のためイジェクト(Kai1)
        switch (fddtype) {
        case Common_h.FTYPE_FDI:
            r = Fdd_xdf.fdd_set_fdi(fdd, fdd_fn, fname, ro);
            if (r == Common_h.SUCCESS) {
                break;
            }
            // FALLTHROUGH
        case Common_h.FTYPE_BETA:
            r = Fdd_xdf.fdd_set_xdf(fdd, fdd_fn, fname, ro);
            // 追加(Kai1)
            if (r != Common_h.SUCCESS) {
                // BKDSK(HDB)	BASIC 2HDかな？かな？
                r = Fdd_bkdsk.fdd_set_bkdsk(fdd, fdd_fn, fname, ro);
                break;
            }
            break;
        case Common_h.FTYPE_D88:
            r = Fdd_d88.fdd_set_d88(fdd, fdd_fn, fname, ro);
            break;
            // 厳密な対応(Kai1)
        case Img_common_h.FTYPE_DCP:
            r = Fdd_dcp.fdd_set_dcp(fdd, fdd_fn, fname, ro);
            break;
            // 追加(Kai1)
        case Img_common_h.FTYPE_NFD:
            r = Fdd_nfd.fdd_set_nfd(fdd, fdd_fn, fname, ro);
            break;
        case Img_common_h.FTYPE_VFDD:
            r = Fdd_vfdd.fdd_set_vfdd(fdd, fdd_fn, fname, ro);
            break;
        default:
            r = Fdd_xdf.fdd_set_xdf(fdd, fdd_fn, fname, ro);
            // 追加(Kai1)
            if (r != Common_h.SUCCESS) {
                // BKDSK(HDB)	BASIC 2HDかな？かな？
                r = Fdd_bkdsk.fdd_set_bkdsk(fdd, fdd_fn, fname, ro);
                break;
            }
            break;
        }
        if (r == Common_h.SUCCESS) {
            Milstr.milutf8_ncpy(fdd + _FDDFILE.fname, fname, 4096 / 1);
            Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.fddfile + drv * 4096, fname, 4096 / 1);
            st32(fdd + _FDDFILE.ftype, ftype);
            st32(fdd + _FDDFILE.ro, ro);
        }
        return r;
    }

    public static int fdd_eject(int drv) {
        int ret = 0;
        // 追加(Kai1)
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        if (drv >= 4) {
            return Common_h.FAILURE;
        }
        fdd = fddfile + drv * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + drv * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        ret = Fn.I_I(ld32(fdd_fn + _FDDFUNC.eject)).call(fdd);
        Libc.memset(fdd, 0, _FDDFILE.SIZEOF);
        st8(fdd + _FDDFILE.fname, 0);
        st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_NOTREADY);
        fddfunc_init(fdd_fn);
        return ret;
    }

    /**
     * 未実装、未対応用ダミー関数群(Kai1)
     */
    public static int fdd_dummy_xxx(int fdd) {
        return Common_h.FAILURE;
    }

    public static int fdd_eject_xxx(int fdd) {
        return Common_h.SUCCESS;
    }

    public static int fdd_formating_xxx(int fdd, int ID) {
        return Common_h.FAILURE;
    }

    public static int fdd_isformating_xxx(int fdd) {
        // 170107 to support format command form ...
        // return(FAILURE);
        return 1 == 0 ? 1 : 0;
    }

    /**
     * ベタ系イメージ用共通処理関数群(Kai1)
     */
    public static int fdd_diskaccess_common(int fdd) {
        if (ldu8(Iocore.fdc + _FDC.ctrlfd) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype)) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int fdd_seek_common(int fdd) {
        if (ldu8(Iocore.fdc + _FDC.ctrlfd) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype) || ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm) || ldu8(Iocore.fdc + _FDC.ncn) >= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks) >> 1) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int fdd_seeksector_common(int fdd) {
        if (ldu8(Iocore.fdc + _FDC.ctrlfd) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype) || ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm) || ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) >= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.tracks) >> 1) {
            fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.R) == 0 || ldu8(Iocore.fdc + _FDC.R) > ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors)) {
            fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.mf) != 0xff && ldu8(Iocore.fdc + _FDC.mf) != 0x40) {
            fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int fdd_readid_common(int fdd) {
        fddlasterror = 0x00;
        // 170101 ST modified to work on Windows 9x/2000 form ...
        if (ldu8(Iocore.fdc + _FDC.crcn) >= ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.sectors)) {
            st8(Iocore.fdc + _FDC.crcn, 0);
            if (ldu8(Iocore.fdc + _FDC.mt) != 0) {
                st8(Iocore.fdc + _FDC.hd, ldu8(Iocore.fdc + _FDC.hd) ^ 1);
                if (ldu8(Iocore.fdc + _FDC.hd) == 0) {
                    st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) + 1 & 0xff);
                }
            } else {
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) + 1 & 0xff);
            }
        }
        // 170101 ST modified to work on Windows 9x/2000 ... to
        if (ldu8(Iocore.fdc + _FDC.mf) == 0 || ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.rpm) || ldu8(Iocore.fdc + _FDC.ctrlfd) != ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.disktype)) {
            // !(fdc.chgreg & fdd->inf.xdf.disktype) ||  // np21w ver0.86 rev20
            // (fdc.crcn >= fdd->inf.xdf.sectors)) {
            fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
        st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.hd));
        st8(Iocore.fdc + _FDC.R, st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.crcn) + 1 & 0xff));
        st8(Iocore.fdc + _FDC.N, ldu8(fdd + _FDDFILE.inf + fdinfo.xdf + _XDFINFO.n));
        return Common_h.SUCCESS;
    }

    public static int fdd_diskaccess() {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.diskaccess)).call(fdd);
    }

    public static int fdd_seek() {
        int ret = 0;
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        ret = Common_h.FAILURE;
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        ret = Fn.I_I(ld32(fdd_fn + _FDDFUNC.seek)).call(fdd);
        // ret = fddxdf_seek(fdd);
        // ret = fdd_seek_d88();
        st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.ncn));
        return ret;
    }

    public static int fdd_seeksector() {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.seeksector)).call(fdd);
    }

    public static int fdd_read() {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.read)).call(fdd);
    }

    public static int fdd_diagread() {
        int fdd = 0;
        int fdd_fn = 0;
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        // 特殊読み込みはNFD r1専用。その他の形式はここには来ない
        if (ldu8(fdd + _FDDFILE.type) != Fddfile_h.DISKTYPE_NFD || ldu8(fdd + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) == 0) {
            fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 0xc0は一致する特殊読み込み情報無し。FDC側で通常READへフォールバックする
        fddlasterror = 0xc0;
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.readdiag)).call(fdd);
    }

    public static int fdd_write() {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.write)).call(fdd);
    }

    public static int fdd_readid() {
        int fdd = 0;
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.readid)).call(fdd);
    }

    public static int fdd_formatinit() {
        int fdd = 0;
        // 追加(Kai1)
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        // 追加(Kai1)
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.formatinit)).call(fdd);
    }

    public static int fdd_formating(int ID) {
        int fdd = 0;
        // 追加(Kai1)
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        // 追加(Kai1)
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        return Fn.I_II(ld32(fdd_fn + _FDDFUNC.formating)).call(fdd, ID);
    }

    public static int fdd_isformating() {
        int fdd = 0;
        // 追加(Kai1)
        int fdd_fn = 0;
        // 追加(Kai1)
        fdd = fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        // 追加(Kai1)
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        // 追加(Kai1)
        // 変更(Kai1)
        // 170107 to support format command form ...
        // return(fdd_fn->formatinit(fdd));
        return Fn.I_I(ld32(fdd_fn + _FDDFUNC.isformating)).call(fdd);
    }

    /**
     * 追加(Kai1)
     */
    public static int fdd_fdcresult() {
        int fdd_fn = 0;
        fdd_fn = fddfunc + ldu8(Iocore.fdc + _FDC.us) * _FDDFUNC.SIZEOF;
        return ldu8(fdd_fn + _FDDFUNC.fdcresult);
    }
}
