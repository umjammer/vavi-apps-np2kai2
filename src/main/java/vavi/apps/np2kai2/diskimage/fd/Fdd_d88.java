// ported from np2kai: diskimage/fd/fdd_d88.c

package vavi.apps.np2kai2.diskimage.fd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct._D88HEAD;
import vavi.apps.np2kai2.struct._D88INFO;
import vavi.apps.np2kai2.struct._D88SEC;
import vavi.apps.np2kai2.struct._D88TRK;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._FDDFUNC;
import vavi.apps.np2kai2.struct.fdinfo;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_d88.c
 */
@SuppressWarnings("unused")
public final class Fdd_d88 {

    private Fdd_d88() {}

    public static final int d88trk = alloc(_D88TRK.SIZEOF, 4);
    /**
     * えーと…こんなところにあって大丈夫？
     */
    public static int formating;
    public static int formatsec = 0;
    public static int formatwrt = 0;
    public static int formatpos = 0;

    public static final int fp_fdd_diskaccess_d88 = fn((Fn.I_I) Fdd_d88::fdd_diskaccess_d88);
    public static final int fp_fdd_eject_d88 = fn((Fn.I_I) Fdd_d88::fdd_eject_d88);
    public static final int fp_fdd_formating_d88 = fn((Fn.I_II) Fdd_d88::fdd_formating_d88);
    public static final int fp_fdd_formatinit_d88 = fn((Fn.I_I) Fdd_d88::fdd_formatinit_d88);
    public static final int fp_fdd_isformating_d88 = fn((Fn.I_I) Fdd_d88::fdd_isformating_d88);
    public static final int fp_fdd_read_d88 = fn((Fn.I_I) Fdd_d88::fdd_read_d88);
    public static final int fp_fdd_readid_d88 = fn((Fn.I_I) Fdd_d88::fdd_readid_d88);
    public static final int fp_fdd_seek_d88 = fn((Fn.I_I) Fdd_d88::fdd_seek_d88);
    public static final int fp_fdd_seeksector_d88 = fn((Fn.I_I) Fdd_d88::fdd_seeksector_d88);
    public static final int fp_fdd_write_d88 = fn((Fn.I_I) Fdd_d88::fdd_write_d88);

    /** initial values of the static data */
    public static void init_() {
        formating = 1 == 0 ? 1 : 0;
    }

    public static int nexttrackptr(int fdd, int fptr, int last) {
        int t = 0;
        int cur = 0;
        for (t = 0; t < 164; t++) {
            cur = ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + t * 4);
            if (Integer.compareUnsigned(cur, fptr) > 0 && Integer.compareUnsigned(cur, last) < 0) {
                last = cur;
            }
        }
        return last;
    }

    public static int d88trk_flushdata(int trk) {
        int fdd = 0;
        int fh = 0;
        L3: {
            L2: {
                L1: {
                    fdd = ld32(trk + _D88TRK.fdd);
                    st32(trk + _D88TRK.fdd, 0);
                    if (fdd == 0 || ld32(trk + _D88TRK.size) == 0 || ldu8(trk + _D88TRK.write) == 0) {
                        break L1;
                    }
                    if (ldu8(fdd + _FDDFILE.protect) != 0) {
                        break L1;
                    }
                    fh = Dosio.file_open(fdd + _FDDFILE.fname);
                    if (fh == 0) {
                        break L3;
                    }
                    if (Dosio.file_seek(fh, (long) ld32(trk + _D88TRK.fptr), 0) != (long) ld32(trk + _D88TRK.fptr) || Dosio.file_write(fh, trk + _D88TRK.buf, ld32(trk + _D88TRK.size)) != ld32(trk + _D88TRK.size)) {
                        break L2;
                    }
                    Dosio.file_close(fh);
                    st8(trk + _D88TRK.write, 1 == 0 ? 1 : 0);
                }
                return Common_h.SUCCESS;
            }
            Dosio.file_close(fh);
        }
        return Common_h.FAILURE;
    }

    public static int d88trk_read(int trk, int fdd, int track, int type) {
        int rpm = 0;
        int fh = 0;
        int fptr = 0;
        int size = 0;
        L2: {
            L1: {
                d88trk_flushdata(trk);
                if (Integer.compareUnsigned(track, 164) >= 0) {
                    break L2;
                }
                rpm = ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us));
                switch (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_major)) {
                case Fddfile_h.DISKTYPE_2D:
                    if (rpm != 0 || type != Fddfile_h.DISKTYPE_2DD || (track & 2) != 0) {
                        break L2;
                    }
                    track = track >>> 1 & 0xfe | track & 1;
                    break;
                case Fddfile_h.DISKTYPE_2DD:
                    if (rpm != 0 || type != Fddfile_h.DISKTYPE_2DD) {
                        break L2;
                    }
                    break;
                case Fddfile_h.DISKTYPE_2HD:
                    if (ldu8(Iocore.fdc + _FDC.ctrlfd) != Fddfile_h.DISKTYPE_2HD) {
                        break L2;
                    }
                    if (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_minor) == 0 && rpm != 0) {
                        break L2;
                    }
                    break;
                default:
                    break L2;
                }
                fptr = ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + track * 4);
                if (fptr == 0) {
                    break L2;
                }
                size = nexttrackptr(fdd, fptr, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size)) - fptr;
                if (Integer.compareUnsigned(size, 0x6000) > 0) {
                    size = 0x6000;
                }
                fh = Dosio.file_open_rb(fdd + _FDDFILE.fname);
                if (fh == 0) {
                    break L2;
                }
                if (Dosio.file_seek(fh, (long) fptr, 0) != (long) fptr || Dosio.file_read(fh, trk + _D88TRK.buf, size) != size) {
                    break L1;
                }
                Dosio.file_close(fh);
                st32(trk + _D88TRK.fdd, fdd);
                st32(trk + _D88TRK.track, track);
                st32(trk + _D88TRK.type, type);
                st32(trk + _D88TRK.fptr, fptr);
                st32(trk + _D88TRK.size, size);
                st8(trk + _D88TRK.write, 1 == 0 ? 1 : 0);
                return Common_h.SUCCESS;
            }
            Dosio.file_close(fh);
        }
        return Common_h.FAILURE;
    }

    public static int rpmcheck(int sec) {
        int fdd = Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        int rpm = 0;
        rpm = ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us));
        switch (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_major)) {
        case Fddfile_h.DISKTYPE_2D:
        case Fddfile_h.DISKTYPE_2DD:
            if (rpm != 0) {
                return Common_h.FAILURE;
            }
            break;
        case Fddfile_h.DISKTYPE_2HD:
            if (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_minor) == 0) {
                if (rpm != 0) {
                    return Common_h.FAILURE;
                }
            } else {
                if (ldu8(sec + _D88SEC.rpm_flg) != rpm) {
                    return Common_h.FAILURE;
                }
            }
            break;
        default:
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static void drvflush(int fdd) {
        int trk = 0;
        trk = d88trk;
        if (ld32(trk + _D88TRK.fdd) == fdd && ldu8(fdd + _FDDFILE.protect) == 0) {
            d88trk_flushdata(trk);
            st32(trk + _D88TRK.fdd, 0);
        }
    }

    public static int trkseek(int fdd, int track) {
        int trk = 0;
        int r = 0;
        trk = d88trk;
        if (ld32(trk + _D88TRK.fdd) == fdd && ld32(trk + _D88TRK.track) == track && ld32(trk + _D88TRK.type) == ldu8(Iocore.fdc + _FDC.ctrlfd)) {
            r = Common_h.SUCCESS;
        } else {
            r = d88trk_read(trk, fdd, track, ldu8(Iocore.fdc + _FDC.ctrlfd));
        }
        return r;
    }

    public static int searchsector_d88(int check) {
        // ver0.29
        int p = 0;
        int sec = 0;
        int pos = 0;
        int nsize = 0;
        int sectors = 0;
        int secsize = 0;
        if (ldu8(Iocore.fdc + _FDC.N) < 8) {
            nsize = 128 << ldu8(Iocore.fdc + _FDC.N);
        } else {
            nsize = 128 << 8;
        }
        p = d88trk + _D88TRK.buf;
        for (sec = 0; Integer.compareUnsigned(sec, 40) < 0; ) {
            if (Integer.compareUnsigned(pos + nsize + _D88SEC.SIZEOF, 0x6000) > 0) {
                break;
            }
            if (ldu8(p + _D88SEC.c) == ldu8(Iocore.fdc + _FDC.C) && ldu8(p + _D88SEC.h) == ldu8(Iocore.fdc + _FDC.H) && ldu8(p + _D88SEC.r) == ldu8(Iocore.fdc + _FDC.R) && ldu8(p + _D88SEC.n) == ldu8(Iocore.fdc + _FDC.N) && rpmcheck(p) == 0) {
                // ver0.29
                if (check != 0) {
                    if (ldu8(Iocore.fdc + _FDC.mf) != 0xff && ((ldu8(Iocore.fdc + _FDC.mf) ^ ldu8(p + _D88SEC.mfm_flg)) & 0x40) == 0) {
                        break;
                    }
                }
                return p;
            }
            sectors = ldu8(p + _D88SEC.sectors) | ldu8(p + _D88SEC.sectors + 1) << 8;
            if (Integer.compareUnsigned(++sec, sectors) >= 0) {
                break;
            }
            secsize = ldu8(p + _D88SEC.size) | ldu8(p + _D88SEC.size + 1) << 8;
            secsize += _D88SEC.SIZEOF;
            pos += secsize;
            p += secsize;
        }
        return 0;
    }

    /**
     * BRESULT fddd88_set(FDDFILE fdd, const OEMCHAR *fname, int ro) {
     */
    public static int fdd_set_d88(int fdd, int fdd_fn, int fname, int ro) {
        int attr = 0;
        int fh = 0;
        int rsize = 0;
        int i = 0;
        L1: {
            // fddd88_eject(fdd);	//	削除(kai9)
            attr = Dosio.file_attr(fname);
            if ((attr & 0x18) != 0) {
                break L1;
            }
            if ((attr & Dosio_h.FILEATTR_READONLY) != 0) {
                ro = 1;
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
                break L1;
            }
            rsize = Dosio.file_read(fh, fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head, _D88HEAD.SIZEOF);
            Dosio.file_close(fh);
            if (rsize != _D88HEAD.SIZEOF) {
                break L1;
            }
            st8(fdd + _FDDFILE.type, Fddfile_h.DISKTYPE_D88);
            st8(fdd + _FDDFILE.protect, (attr & 1) != 0 || (ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.protect) & 0x10) != 0 || ro != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
            st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_major, ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_type) >> 4);
            st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_minor, ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_type) & 0x0f);
            st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size, ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size) | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 1) << 8 | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 2) << 16 | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 3) << 24);
            for (i = 0; i < 164; i++) {
                st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + i * 4, ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + i * 4) | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + i * 4 + 1) << 8 | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + i * 4 + 2) << 16 | ldu8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + i * 4 + 3) << 24);
            }
            // 処理関数群を登録(kai9)
            st32(fdd_fn + _FDDFUNC.eject, fp_fdd_eject_d88);
            st32(fdd_fn + _FDDFUNC.diskaccess, fp_fdd_diskaccess_d88);
            st32(fdd_fn + _FDDFUNC.seek, fp_fdd_seek_d88);
            st32(fdd_fn + _FDDFUNC.seeksector, fp_fdd_seeksector_d88);
            st32(fdd_fn + _FDDFUNC.read, fp_fdd_read_d88);
            st32(fdd_fn + _FDDFUNC.write, fp_fdd_write_d88);
            st32(fdd_fn + _FDDFUNC.readid, fp_fdd_readid_d88);
            st32(fdd_fn + _FDDFUNC.writeid, Fddfile.fp_fdd_dummy_xxx);
            st32(fdd_fn + _FDDFUNC.formatinit, fp_fdd_formatinit_d88);
            st32(fdd_fn + _FDDFUNC.formating, fp_fdd_formating_d88);
            st32(fdd_fn + _FDDFUNC.isformating, fp_fdd_isformating_d88);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    /**
     * BRESULT fddd88_eject(FDDFILE fdd) {
     */
    public static int fdd_eject_d88(int fdd) {
        drvflush(fdd);
        // 共通関数部へ移動(kai9)
        // fdd->fname[0] = '\0';
        // fdd->type = DISKTYPE_NOTREADY;
        // ZeroMemory(&fdd->inf.d88.head, sizeof(fdd->inf.d88.head));
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fdd_diskaccess_d88(void) {									// ver0.31
     */
    public static int fdd_diskaccess_d88(int fdd) {
        // FDDFILE	fdd = fddfile + fdc.us;
        int rpm = 0;
        rpm = ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us));
        switch (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_major)) {
        case Fddfile_h.DISKTYPE_2D:
        case Fddfile_h.DISKTYPE_2DD:
            if (rpm != 0 || ldu8(Iocore.fdc + _FDC.ctrlfd) != Fddfile_h.DISKTYPE_2DD) {
                return Common_h.FAILURE;
            }
            break;
        case Fddfile_h.DISKTYPE_2HD:
            if (ldu8(Iocore.fdc + _FDC.ctrlfd) != Fddfile_h.DISKTYPE_2HD) {
                return Common_h.FAILURE;
            }
            if (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_minor) == 0 && rpm != 0) {
                return Common_h.FAILURE;
            }
            break;
        default:
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fdd_seek_d88(void) {
     */
    public static int fdd_seek_d88(int fdd) {
        // FDDFILE	fdd = fddfile + fdc.us;
        return trkseek(fdd, (ldu8(Iocore.fdc + _FDC.ncn) << 1) + ldu8(Iocore.fdc + _FDC.hd));
    }

    /**
     * BRESULT fdd_seeksector_d88(void) {
     */
    public static int fdd_seeksector_d88(int fdd) {
        // FDDFILE	fdd = fddfile + fdc.us;
        if (trkseek(fdd, (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd)) != 0) {
            return Common_h.FAILURE;
        }
        if (!(searchsector_d88(1 == 0 ? 1 : 0) != 0)) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fdd_read_d88(void) {
     */
    public static int fdd_read_d88(int fdd) {
        // FDDFILE		fdd = fddfile + fdc.us;
        int p = 0;
        int size = 0;
        int secsize = 0;
        Fddfile.fddlasterror = 0x00;
        if (trkseek(fdd, (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd)) != 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        p = searchsector_d88(1 == 1 ? 1 : 0);
        if (p == 0) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) < 8) {
            size = 128 << ldu8(Iocore.fdc + _FDC.N);
        } else {
            size = 128 << 8;
        }
        st32(Iocore.fdc + _FDC.bufcnt, size);
        Libc.memset(Iocore.fdc + _FDC.buf, 0, size);
        secsize = ldu8(p + _D88SEC.size) | ldu8(p + _D88SEC.size + 1) << 8;
        if (Integer.compareUnsigned(size, secsize) > 0) {
            size = secsize;
        }
        if (size != 0) {
            Libc.memcpy(Iocore.fdc + _FDC.buf, p + 1 * _D88SEC.SIZEOF, size);
        }
        Fddfile.fddlasterror = ldu8(p + _D88SEC.stat);
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fdd_write_d88(void) {
     */
    public static int fdd_write_d88(int fdd) {
        // FDDFILE		fdd = fddfile + fdc.us;
        int p = 0;
        int size = 0;
        int secsize = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            return Common_h.FAILURE;
        }
        Fddfile.fddlasterror = 0x00;
        if (trkseek(fdd, (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd)) != 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        p = searchsector_d88(1 == 0 ? 1 : 0);
        if (p == 0) {
            Fddfile.fddlasterror = 0xc0;
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) < 8) {
            size = 128 << ldu8(Iocore.fdc + _FDC.N);
        } else {
            size = 128 << 8;
        }
        secsize = ldu8(p + _D88SEC.size) | ldu8(p + _D88SEC.size + 1) << 8;
        if (Integer.compareUnsigned(size, secsize) > 0) {
            size = secsize;
        }
        if (size != 0) {
            Libc.memcpy(p + 1 * _D88SEC.SIZEOF, Iocore.fdc + _FDC.buf, size);
            st8(d88trk + _D88TRK.write, 1 == 1 ? 1 : 0);
        }
        Fddfile.fddlasterror = 0x00;
        return Common_h.SUCCESS;
    }

    /**
     * BRESULT fdd_readid_d88(void) {
     */
    public static int fdd_readid_d88(int fdd) {
        // FDDFILE	fdd = fddfile + fdc.us;
        int p = 0;
        int sec = 0;
        int pos = 0;
        int sectors = 0;
        int secsize = 0;
        Fddfile.fddlasterror = 0x00;
        if (trkseek(fdd, (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd)) != 0) {
            Fddfile.fddlasterror = 0xe0;
            return Common_h.FAILURE;
        }
        p = d88trk + _D88TRK.buf;
        for (sec = 0; Integer.compareUnsigned(sec, 40) < 0; ) {
            if (Integer.compareUnsigned(pos, 0x6000 - _D88SEC.SIZEOF) > 0) {
                break;
            }
            sectors = ldu8(p + _D88SEC.sectors) | ldu8(p + _D88SEC.sectors + 1) << 8;
            if (sec == ldu8(Iocore.fdc + _FDC.crcn) && rpmcheck(p) == 0) {
                // ver0.31
                // 170101 ST modified to work on Windows 9x/2000 form ...
                if (Integer.compareUnsigned(st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.crcn) + 1 & 0xff), sectors) >= 0) {
                    st8(Iocore.fdc + _FDC.crcn, 0);
                }
                st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
                st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.hd));
                st8(Iocore.fdc + _FDC.R, ldu8(p + _D88SEC.r));
                st8(Iocore.fdc + _FDC.N, ldu8(p + _D88SEC.n));
                // fdc.crcn++;
                // if (fdc.crcn >= sectors) {
                // fdc.crcn = 0;
                // }
                // 170101 ST modified to work on Windows 9x/2000 ... to
                if (ldu8(Iocore.fdc + _FDC.mf) == 0xff || ((ldu8(Iocore.fdc + _FDC.mf) ^ ldu8(p + _D88SEC.mfm_flg)) & 0x40) != 0) {
                    Fddfile.fddlasterror = 0x00;
                    return Common_h.SUCCESS;
                }
            }
            if (Integer.compareUnsigned(++sec, sectors) >= 0) {
                break;
            }
            secsize = ldu8(p + _D88SEC.size) | ldu8(p + _D88SEC.size + 1) << 8;
            secsize += _D88SEC.SIZEOF;
            pos += secsize;
            p += secsize;
        }
        st8(Iocore.fdc + _FDC.crcn, 0x00);
        Fddfile.fddlasterror = 0xe0;
        // ver0.31
        return Common_h.FAILURE;
    }

    public static int fileappend(int hdl, int fdd, int ptr, int last, int apsize) {
        final int fp = enter(1024);
        int length = 0;
        int size = 0;
        int rsize = 0;
        int t = 0;
        final int tmp = fp + 0;
        // Stack 0x1000->0x400
        int cur = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            leave(fp + 1024);
            return 0;
        }
        if ((length = last - ptr) <= 0) {
            // 書き換える必要なし
            leave(fp + 1024);
            return 0;
        }
        while (length != 0) {
            if (length >= 1024) {
                size = 1024;
            } else {
                size = length;
            }
            length = length - size;
            Dosio.file_seek(hdl, (ptr & 0xffffffffL) + (long) length, 0);
            rsize = Dosio.file_read(hdl, tmp, size);
            Dosio.file_seek(hdl, (ptr & 0xffffffffL) + (long) length + (long) apsize, 0);
            Dosio.file_write(hdl, tmp, rsize);
        }
        for (t = 0; t < 164; t++) {
            cur = ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + t * 4);
            if (cur != 0 && Integer.compareUnsigned(cur, ptr) >= 0) {
                cur += apsize;
                st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + t * 4, cur);
                st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + t * 4, cur & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + t * 4 + 1, cur >>> 8 & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + t * 4 + 2, cur >>> 16 & 0xff);
                st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + t * 4 + 3, cur >>> 24);
            }
        }
        leave(fp + 1024);
        return 0;
    }

    public static void endoftrack(int fmtsize, int sectors) {
        int fdd = Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF;
        int d88sec = 0;
        int hdl = 0;
        int i = 0;
        int trk = 0;
        int fpointer = 0;
        int endpointer = 0;
        int lastpointer = 0;
        int trksize = 0;
        int ptr = 0;
        int apsize = 0;
        if (ldu8(fdd + _FDDFILE.protect) != 0) {
            return;
        }
        trk = (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) << 1) + ldu8(Iocore.fdc + _FDC.hd);
        ptr = 0;
        for (i = 0; i < sectors; i++) {
            d88sec = d88trk + _D88TRK.buf + ptr;
            st8(d88sec + _D88SEC.sectors, sectors);
            st8(d88sec + _D88SEC.sectors + 1, sectors >> 8);
            ptr += ldu8(d88sec + _D88SEC.size) | ldu8(d88sec + _D88SEC.size + 1) << 8;
            ptr = ptr + _D88SEC.SIZEOF;
        }
        hdl = Dosio.file_open(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.fname);
        if (hdl == 0) {
            return;
        }
        lastpointer = (int) Dosio.file_getsize(hdl);
        // lastpointer = file_seek(hdl, 0, FSEEK_END);
        fpointer = ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + trk * 4);
        if (fpointer == 0) {
            for (i = trk; i >= 0; i--) {
                // 新規トラック
                fpointer = ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + i * 4);
                if (fpointer != 0) {
                    break;
                }
            }
            if (fpointer != 0) {
                // ヒットした
                fpointer = nexttrackptr(fdd, fpointer, lastpointer);
            } else {
                fpointer = _D88HEAD.SIZEOF;
            }
            endpointer = fpointer;
        } else {
            // トラックデータは既にある
            endpointer = nexttrackptr(fdd, fpointer, lastpointer);
        }
        trksize = endpointer - fpointer;
        if ((apsize = fmtsize - trksize) > 0) {
            // 書き込むデータのほーが大きい
            fileappend(hdl, fdd, endpointer, lastpointer, apsize);
            st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size) + apsize);
            st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size) & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 1, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size) >>> 8 & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 2, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size) >>> 16 & 0xff);
            st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.fd_size + 3, ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fd_size) >>> 24);
        }
        if (Integer.compareUnsigned(trk, Fdd_head_d88_h.D88_TRACKMAX) >= 0) {
            Dosio.file_close(hdl);
            return;
        }
        st32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.ptr + trk * 4, fpointer);
        st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + trk * 4, fpointer & 0xff);
        st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + trk * 4 + 1, fpointer >> 8 & 0xff);
        st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + trk * 4 + 2, fpointer >> 16 & 0xff);
        st8(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head + _D88HEAD.trackp + trk * 4 + 3, fpointer >> 24 & 0xff);
        Dosio.file_seek(hdl, (long) fpointer, 0);
        Dosio.file_write(hdl, d88trk + _D88TRK.buf, fmtsize);
        Dosio.file_seek(hdl, 0L, 0);
        Dosio.file_write(hdl, fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.head, _D88HEAD.SIZEOF);
        Dosio.file_close(hdl);
    }

    /**
     * BRESULT fdd_formatinit_d88(void) {
     */
    public static int fdd_formatinit_d88(int fdd) {
        if (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) < 82) {
            formating = 1 == 1 ? 1 : 0;
            formatsec = 0;
            formatpos = 0;
            formatwrt = 0;
            drvflush(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    /**
     * todo アンフォーマットとか ディスク１周した時の切り捨てとか…
     * BRESULT fdd_formating_d88(const UINT8 *ID) {
     */
    public static int fdd_formating_d88(int fdd, int ID) {
        // FDDFILE	fdd = fddfile + fdc.us;
        int size = 0;
        int d88sec = 0;
        if (formating == 0) {
            return Common_h.FAILURE;
        }
        if (ldu8(Iocore.fdc + _FDC.N) < 8) {
            size = 128 << ldu8(Iocore.fdc + _FDC.N);
        } else {
            size = 128 << 8;
        }
        if (Integer.compareUnsigned(formatpos + _D88SEC.SIZEOF + size, 10600) < 0) {
            d88sec = d88trk + _D88TRK.buf + formatpos;
            Libc.memset(d88sec, 0, _D88SEC.SIZEOF);
            st8(d88sec + _D88SEC.c, ldu8(ID));
            st8(d88sec + _D88SEC.h, ldu8(ID + 1));
            st8(d88sec + _D88SEC.r, ldu8(ID + 2));
            st8(d88sec + _D88SEC.n, ldu8(ID + 3));
            st8(d88sec + _D88SEC.size, size & 0xff);
            st8(d88sec + _D88SEC.size + 1, size >>> 8 & 0xff);
            if (ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_major) == Fddfile_h.DISKTYPE_2HD && ld32(fdd + _FDDFILE.inf + fdinfo.d88 + _D88INFO.fdtype_minor) != 0) {
                st8(d88sec + _D88SEC.rpm_flg, ldu8(Iocore.fdc + _FDC.rpm + ldu8(Iocore.fdc + _FDC.us)));
            }
            Libc.memset(d88sec + 1 * _D88SEC.SIZEOF, ldu8(Iocore.fdc + _FDC.d), size);
            formatpos += _D88SEC.SIZEOF;
            formatpos += size;
            formatwrt = formatwrt + 1 & 0xff;
        }
        formatsec = formatsec + 1 & 0xff;
        // TRACE_("format sec", formatsec);
        // TRACE_("format wrt", formatwrt);
        // TRACE_("format max", fdc.sc);
        // TRACE_("format pos", formatpos);
        if (formatsec >= ldu8(Iocore.fdc + _FDC.sc)) {
            endoftrack(formatpos, formatwrt);
            formating = 1 == 0 ? 1 : 0;
        }
        return Common_h.SUCCESS;
    }

    /**
     * BOOL fdd_isformating_d88(void) {
     */
    public static int fdd_isformating_d88(int fdd) {
        return formating;
    }
}
