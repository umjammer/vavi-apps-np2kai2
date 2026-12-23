// ported from np2kai: fdd/sxsi.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.sdl.Timemng;
import vavi.apps.np2kai2.struct.FLINFO;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.struct._SYSTIME;
import vavi.apps.np2kai2.struct.timeval;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsi.c
 */
@SuppressWarnings("unused")
public final class Sxsi {

    private Sxsi() {}

    public static final int sxsi_dev = alloc(12 * _SXSIDEV.SIZEOF, 8);
    /**
     * CD入れ替えのタイムアウト（投げやり）
     */
    public static int cdchange_flag = 0;
    public static int cdchange_reqtime = 0;
    public static int cdchange_drv;
    public static final int cdchange_fname = alloc(4096, 4);

    public static final int fp_cdchange_timeoutproc = fn((Fn.V_I) Sxsi::cdchange_timeoutproc);
    public static final int fp_nc_close = fn((Fn.V_I) Sxsi::nc_close);
    public static final int fp_nc_destroy = fn((Fn.V_I) Sxsi::nc_destroy);
    public static final int fp_nc_format = fn((Fn.I_IJ) Sxsi::nc_format);
    public static final int fp_nc_read = fn((Fn.I_IJII) Sxsi::nc_read);
    public static final int fp_nc_reopen = fn((Fn.I_I) Sxsi::nc_reopen);
    public static final int fp_nc_write = fn((Fn.I_IJII) Sxsi::nc_write);

    static final int s_0 = cstr("\000\000\000\000");
    static final int s_1 = cstr("\\\\.\\");
    static final int s_2 = cstr("%04d%02d%02d%02d%02d%02d%03d");
    static final int s_3 = cstr("_");

    public static int GetTickCount() {
        final int fp = enter(16);
        final int tv = fp + 0;
        if (Libc.gettimeofday(tv, 0) != 0) {
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, (int) (ld64(tv + timeval.tv_sec) * 1000L + (long) (ld32(tv + timeval.tv_usec) / 1000)));
    }

    public static int nc_reopen(int sxsi) {
        return Common_h.FAILURE;
    }

    public static int nc_read(int sxsi, long pos, int buf, int size) {
        return 0x60;
    }

    public static int nc_write(int sxsi, long pos, int buf, int size) {
        return 0x60;
    }

    public static int nc_format(int sxsi, long pos) {
        return 0x60;
    }

    public static void nc_close(int sxsi) {
    }

    public static void nc_destroy(int sxsi) {
    }

    public static void sxsi_disconnect(int sxsi) {
        if (sxsi != 0) {
            if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_FILEOPENED) != 0) {
                Ideio.ideio_notify(ldu8(sxsi + _SXSIDEV.drv), 0);
                Fn.V_I(ld32(sxsi + _SXSIDEV.close)).call(sxsi);
            }
            if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                Fn.V_I(ld32(sxsi + _SXSIDEV.destroy)).call(sxsi);
            }
            st8(sxsi + _SXSIDEV.flag, 0);
            st32(sxsi + _SXSIDEV.reopen, fp_nc_reopen);
            st32(sxsi + _SXSIDEV.read, fp_nc_read);
            st32(sxsi + _SXSIDEV.write, fp_nc_write);
            st32(sxsi + _SXSIDEV.format, fp_nc_format);
            st32(sxsi + _SXSIDEV.close, fp_nc_close);
            st32(sxsi + _SXSIDEV.destroy, fp_nc_destroy);
        }
    }

    public static void sxsi_initialize() {
        int i = 0;
        Libc.memset(sxsi_dev, 0, 12 * _SXSIDEV.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, Sxsi_h.SASIHDD_MAX) < 0; i++) {
            st8(sxsi_dev + i * _SXSIDEV.SIZEOF + _SXSIDEV.drv, Sxsi_h.SXSIDRV_SASI + i & 0xff);
        }
        for (i = 0; Integer.compareUnsigned(i, Sxsi_h.SCSIHDD_MAX) < 0; i++) {
            st8(sxsi_dev + (Sxsi_h.SASIHDD_MAX + i) * _SXSIDEV.SIZEOF + _SXSIDEV.drv, Sxsi_h.SXSIDRV_SCSI + i & 0xff);
        }
        for (i = 0; Integer.compareUnsigned(i, 12 * _SXSIDEV.SIZEOF / _SXSIDEV.SIZEOF) < 0; i++) {
            sxsi_disconnect(sxsi_dev + i * _SXSIDEV.SIZEOF);
        }
    }

    public static void sxsi_allflash() {
        int sxsi = 0;
        int sxsiterm = 0;
        sxsi = sxsi_dev;
        sxsiterm = sxsi + 12 * _SXSIDEV.SIZEOF;
        while (sxsi < sxsiterm) {
            if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_FILEOPENED) != 0) {
                st8(sxsi + _SXSIDEV.flag, ldu8(sxsi + _SXSIDEV.flag) & ~Sxsi_h.SXSIFLAG_FILEOPENED);
                Fn.V_I(ld32(sxsi + _SXSIDEV.close)).call(sxsi);
            }
            sxsi += _SXSIDEV.SIZEOF;
        }
    }

    public static void sxsi_alltrash() {
        int sxsi = 0;
        int sxsiterm = 0;
        sxsi = sxsi_dev;
        sxsiterm = sxsi + 12 * _SXSIDEV.SIZEOF;
        while (sxsi < sxsiterm) {
            sxsi_disconnect(sxsi);
            sxsi += _SXSIDEV.SIZEOF;
        }
    }

    public static int sxsi_isconnect(int sxsi) {
        if (sxsi != 0) {
            switch (ldu8(sxsi + _SXSIDEV.devtype)) {
            case Sxsi_h.SXSIDEV_HDD:
                if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                    return 1 == 1 ? 1 : 0;
                }
                break;
            case Sxsi_h.SXSIDEV_CDROM:
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int sxsi_prepare(int sxsi) {
        if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            return Common_h.FAILURE;
        }
        if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_FILEOPENED) == 0) {
            if (Fn.I_I(ld32(sxsi + _SXSIDEV.reopen)).call(sxsi) == Common_h.SUCCESS) {
                st8(sxsi + _SXSIDEV.flag, ldu8(sxsi + _SXSIDEV.flag) | Sxsi_h.SXSIFLAG_FILEOPENED);
            } else {
                return Common_h.FAILURE;
            }
        }
        return Common_h.SUCCESS;
    }

    public static int sxsi_getptr(int drv) {
        int num = 0;
        num = drv & 0x0f;
        if ((drv & 0x20) == 0) {
            // SASI or IDE
            if (Integer.compareUnsigned(num, Sxsi_h.SASIHDD_MAX) < 0) {
                return sxsi_dev + num * _SXSIDEV.SIZEOF;
            }
        } else {
            if (Integer.compareUnsigned(num, Sxsi_h.SCSIHDD_MAX) < 0) {
                // SCSI
                return sxsi_dev + 4 * _SXSIDEV.SIZEOF + num * _SXSIDEV.SIZEOF;
            }
        }
        return 0;
    }

    public static int sxsi_getfilename(int drv) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0 && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
            return sxsi + _SXSIDEV.fname;
        }
        return 0;
    }

    public static int sxsi_setdevtype(int drv, int dev) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0) {
            if (ldu8(sxsi + _SXSIDEV.devtype) != dev) {
                sxsi_disconnect(sxsi);
                st8(sxsi + _SXSIDEV.devtype, dev);
            }
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static int sxsi_getdevtype(int drv) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0) {
            return ldu8(sxsi + _SXSIDEV.devtype);
        } else {
            return Sxsi_h.SXSIDEV_NC;
        }
    }

    public static void cdchange_timeoutproc(int item) {
        if (cdchange_flag == 0) {
            return;
        }
        cdchange_flag = 0;
        sxsi_devopen(cdchange_drv, cdchange_fname);
        Ideio.ideio_mediachange(cdchange_drv);
    }

    public static void cdchange_timeoutset() {
        Nevent.nevent_setbyms(Nevent_h.NEVENT_CDWAIT, 6000, fp_cdchange_timeoutproc, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static int sxsi_devopen(int drv, int fname) {
        int sxsi = 0;
        int r = 0;
        L1: {
            sxsi = sxsi_getptr(drv);
            if (sxsi == 0) {
                break L1;
            }
            switch (ldu8(sxsi + _SXSIDEV.devtype)) {
            case Sxsi_h.SXSIDEV_HDD:
                if (fname == 0 || lds8(fname) == 0) {
                    break L1;
                }
                r = Sxsihdd.sxsihdd_open(sxsi, fname);
                if (r == Common_h.FAILURE) {
                    r = Sxsihdd_nvl.sxsihdd_nvl_open(sxsi, fname);
                }
                break;
            case Sxsi_h.SXSIDEV_CDROM:
                if (cdchange_flag != 0) {
                    // CD交換中
                    if (Integer.compareUnsigned(GetTickCount() - cdchange_reqtime, 5000) > 0) {
                        // 強制交換
                        cdchange_timeoutproc(0);
                    }
                    return Common_h.FAILURE;
                }
                if (fname == 0 || lds8(fname) == 0) {
                    int num = drv & 0x03;
                    if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_FILEOPENED) != 0) {
                        Ideio.ideio_notify(ldu8(sxsi + _SXSIDEV.drv), 0);
                        Fn.V_I(ld32(sxsi + _SXSIDEV.close)).call(sxsi);
                    }
                    if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                        Fn.V_I(ld32(sxsi + _SXSIDEV.destroy)).call(sxsi);
                    }
                    Milstr.milutf8_ncpy(sxsi + _SXSIDEV.fname, s_0, 1);
                    st8(sxsi + _SXSIDEV.flag, 0);
                    Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.idecd + num * 4096, s_0, 1);
                    Sysmng.sysmng_updatecaption(1);
                    // SYS_UPDATECAPTION_FDD
                    return Common_h.SUCCESS;
                } else {
                    if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0 && (Libc.strncasecmp(sxsi + _SXSIDEV.fname, s_1, 4) != 0 || Milstr.milutf8_cmp(sxsi + _SXSIDEV.fname, Pccore.np2cfg + NP2CFG.idecd + (drv & 0x0f) * 4096) == 0)) {
                        // いったん取り出す
                        if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_FILEOPENED) != 0) {
                            Ideio.ideio_notify(ldu8(sxsi + _SXSIDEV.drv), 0);
                            Fn.V_I(ld32(sxsi + _SXSIDEV.close)).call(sxsi);
                        }
                        if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                            Fn.V_I(ld32(sxsi + _SXSIDEV.destroy)).call(sxsi);
                        }
                        st8(sxsi + _SXSIDEV.flag, 0);
                        cdchange_drv = drv;
                        Milstr.milutf8_ncpy(sxsi + _SXSIDEV.fname, s_0, 1);
                        Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.idecd + (drv & 0x03) * 4096, s_0, 4096 / 1);
                        Milstr.milutf8_ncpy(cdchange_fname, fname, 4096 / 1);
                        cdchange_flag = 1;
                        cdchange_timeoutset();
                        cdchange_reqtime = GetTickCount();
                        Sysmng.sysmng_updatecaption(Sysmng_h.SYS_UPDATECAPTION_FDD);
                        return Common_h.FAILURE;
                    }
                    r = Sxsicd.sxsicd_open(sxsi, fname);
                    if (r == Common_h.SUCCESS || Libc.strncasecmp(fname, s_1, 4) == 0) {
                        int num = drv & 0x03;
                        Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.idecd + num * 4096, fname, 4096);
                        if (r != Common_h.SUCCESS && Libc.strncasecmp(fname, s_1, 4) == 0) {
                            Ideio.ideio_notify(ldu8(sxsi + _SXSIDEV.drv), 0);
                        }
                    } else {
                        int num = drv & 0x03;
                        Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.idecd + num * 4096, s_0, 1);
                    }
                    Sysmng.sysmng_updatecaption(1);
                    // SYS_UPDATECAPTION_FDD
                    Ideio.ideio_mediachange(drv);
                }
                break;
            default:
                r = Common_h.FAILURE;
                break;
            }
            if (r != Common_h.SUCCESS) {
                break L1;
            }
            Milstr.milutf8_ncpy(sxsi + _SXSIDEV.fname, fname, 4096 / 1);
            st8(sxsi + _SXSIDEV.flag, Sxsi_h.SXSIFLAG_READY | Sxsi_h.SXSIFLAG_FILEOPENED);
            Ideio.ideio_notify(ldu8(sxsi + _SXSIDEV.drv), 1);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void sxsi_devclose(int drv) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        sxsi_disconnect(sxsi);
    }

    public static int sxsi_issasi() {
        int drv = 0;
        int sxsi = 0;
        int ret = 0;
        ret = 1 == 0 ? 1 : 0;
        for (drv = 0x00; drv < 0x04; drv = drv + 1 & 0xff) {
            sxsi = sxsi_getptr(drv);
            if (sxsi != 0) {
                if (drv < 0x02 && ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD) {
                    if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                        if ((ldu8(sxsi + _SXSIDEV.mediatype) & Sxsihdd_h.SXSIMEDIA_INVSASI) != 0) {
                            return 1 == 0 ? 1 : 0;
                        }
                        ret = 1 == 1 ? 1 : 0;
                    }
                } else {
                    return 1 == 0 ? 1 : 0;
                }
            }
        }
        return ret;
    }

    public static int sxsi_isscsi() {
        int drv = 0;
        int sxsi = 0;
        for (drv = 0x20; drv < 0x28; drv = drv + 1 & 0xff) {
            sxsi = sxsi_getptr(drv);
            if (sxsi_isconnect(sxsi) != 0) {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int sxsi_iside() {
        int drv = 0;
        int sxsi = 0;
        for (drv = 0x00; drv < 0x04; drv = drv + 1 & 0xff) {
            sxsi = sxsi_getptr(drv);
            if (sxsi_isconnect(sxsi) != 0) {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int sxsi_read(int drv, long pos, int buf, int size) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0) {
            return Fn.I_IJII(ld32(sxsi + _SXSIDEV.read)).call(sxsi, pos, buf, size);
        } else {
            return 0x60;
        }
    }

    public static int sxsi_write(int drv, long pos, int buf, int size) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0) {
            return Fn.I_IJII(ld32(sxsi + _SXSIDEV.write)).call(sxsi, pos, buf, size);
        } else {
            return 0x60;
        }
    }

    public static int sxsi_format(int drv, long pos) {
        int sxsi = 0;
        sxsi = sxsi_getptr(drv);
        if (sxsi != 0) {
            return Fn.I_IJ(ld32(sxsi + _SXSIDEV.format)).call(sxsi, pos);
        } else {
            return 0x60;
        }
    }

    public static int sxsi_state_save(int ext) {
        final int fp = enter(4176);
        int sxsi = 0;
        int sxsiterm = 0;
        sxsi = sxsi_dev;
        sxsiterm = sxsi + 12 * _SXSIDEV.SIZEOF;
        while (sxsi < sxsiterm) {
            if (ld32(sxsi + _SXSIDEV.state_save) != 0) {
                final int st = fp + 0;
                final int dt = fp + 16;
                final int sfname = fp + 80;
                int r = 0;
                Timemng.timemng_gettime(st);
                Libc.snprintf(dt, 64, s_2, va(ldu16(st + _SYSTIME.year), ldu16(st + _SYSTIME.month), ldu16(st + _SYSTIME.day), ldu16(st + _SYSTIME.hour), ldu16(st + _SYSTIME.minute), ldu16(st + _SYSTIME.second), ldu16(st + _SYSTIME.milli)));
                Milstr.milutf8_ncpy(sfname, sxsi + _SXSIDEV.fname, 4096 / 1);
                Dosio.file_catname(sfname, s_3, 4096 / 1);
                Dosio.file_catname(sfname, ext, 4096 / 1);
                Dosio.file_catname(sfname, s_3, 4096 / 1);
                Dosio.file_catname(sfname, dt, 4096 / 1);
                r = Fn.I_II(ld32(sxsi + _SXSIDEV.state_save)).call(sxsi, sfname);
                if (r != Common_h.SUCCESS) {
                    leave(fp + 4176);
                    return r;
                }
            }
            sxsi += _SXSIDEV.SIZEOF;
        }
        leave(fp + 4176);
        return 0;
    }

    public static int str_get_mem_size(int str) {
        return Milstr.milutf8_chr(str, 0) - str;
    }

    public static int state_load(int sxsi, int ext) {
        final int fp = enter(16480);
        final int dir = fp + 0;
        final int fli = fp + 4096;
        int flh = 0;
        final int rname = fp + 8276;
        int rnamesize = 0;
        final int tname = fp + 12372;
        Milstr.milutf8_ncpy(dir, sxsi + _SXSIDEV.fname, 4096 / 1);
        Dosio.file_cutname(dir);
        Dosio.file_cutseparator(dir);
        flh = Dosio.file_list1st(dir, fli);
        if (flh == 0) {
            leave(fp + 16480);
            return Common_h.SUCCESS;
        }
        Milstr.milutf8_ncpy(rname, Dosio.file_getname(sxsi + _SXSIDEV.fname), 4096 / 1);
        Dosio.file_catname(rname, s_3, 4096 / 1);
        Dosio.file_catname(rname, ext, 4096 / 1);
        Dosio.file_catname(rname, s_3, 4096 / 1);
        rnamesize = str_get_mem_size(rname);
        Libc.memset(tname, 0, 1 * 4096);
        do {
            int namesize = 0;
            if ((ld32(fli + FLINFO.attr) & Dosio_h.FILEATTR_VOLUME) != 0 || (ld32(fli + FLINFO.attr) & Dosio_h.FILEATTR_DIRECTORY) != 0) {
                continue;
            }
            namesize = str_get_mem_size(fli + FLINFO.path);
            if (namesize <= rnamesize) {
                continue;
            }
            if (Milstr.milutf8_memcmp(fli + FLINFO.path, rname) != 0) {
                continue;
            }
            if (Milstr.milutf8_cmp(fli + FLINFO.path, tname) > 0) {
                Milstr.milutf8_ncpy(tname, fli + FLINFO.path, 4096 / 1);
            }
        } while (Dosio.file_listnext(flh, fli) == Common_h.SUCCESS);
        if (Libc.strlen(tname) == 0) {
            leave(fp + 16480);
            return Common_h.SUCCESS;
        }
        Dosio.file_setseparator(dir, 4096 / 1);
        Dosio.file_catname(dir, tname, 4096 / 1);
        return leave(fp + 16480, Fn.I_II(ld32(sxsi + _SXSIDEV.state_load)).call(sxsi, dir));
    }

    public static int sxsi_state_load(int ext) {
        int sxsi = 0;
        int sxsiterm = 0;
        sxsi = sxsi_dev;
        sxsiterm = sxsi + 12 * _SXSIDEV.SIZEOF;
        while (sxsi < sxsiterm) {
            if (ld32(sxsi + _SXSIDEV.state_load) != 0) {
                int r = 0;
                r = state_load(sxsi, ext);
                if (r != Common_h.SUCCESS) {
                    return r;
                }
            }
            sxsi += _SXSIDEV.SIZEOF;
        }
        return 0;
    }
}
