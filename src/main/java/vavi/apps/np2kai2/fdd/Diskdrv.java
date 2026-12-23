// ported from np2kai: fdd/diskdrv.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.io.Fdc;
import vavi.apps.np2kai2.io.Fdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * diskdrv.c
 */
@SuppressWarnings("unused")
public final class Diskdrv {

    private Diskdrv() {}

    public static final int diskdrv_delay = alloc(16, 4);
    public static final int diskdrv_fname = alloc(16384, 4);
    public static final int diskdrv_ftype = alloc(16, 4);
    public static final int diskdrv_ro = alloc(16, 4);

    /**
     * Set SxSI image
     * @param[in] drv The ID of the drive
     * @param[in] fname The filename
     */
    public static void diskdrv_setsxsi(int drv, int fname) {
        int num = 0;
        int p = 0;
        int leng = 0;
        num = drv & 0x0f;
        p = 0;
        leng = 0;
        if ((drv & 0x20) == 0) {
            // SASI or IDE
            if (Integer.compareUnsigned(num, Sxsi_h.SASIHDD_MAX) < 0) {
                if (Sxsi.sxsi_getdevtype(num & 0xff) != Sxsi_h.SXSIDEV_CDROM) {
                    p = Pccore.np2cfg + NP2CFG.sasihdd + num * 4096;
                    leng = 4096 / 1;
                }
            }
        } else {
            // SCSI
            if (Integer.compareUnsigned(num, Sxsi_h.SCSIHDD_MAX) < 0) {
                p = Pccore.np2cfg + NP2CFG.scsihdd + num * 4096;
                leng = 4096 / 1;
            }
        }
        if (p != 0) {
            if (fname != 0) {
                Milstr.milutf8_ncpy(p, fname, leng);
            } else {
                st8(p, 0);
            }
            Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEHDD | Sysmng_h.SYS_UPDATECFG);
        } else {
            Sxsi.sxsi_devopen(drv, fname);
        }
    }

    /**
     * Get current SxSI files
     * @param[in] drv The ID of the drive
     * @return The filename
     */
    public static int diskdrv_getsxsi(int drv) {
        int num = 0;
        num = drv & 0x0f;
        if ((drv & 0x20) == 0) {
            // SASI or IDE
            if (Integer.compareUnsigned(num, Sxsi_h.SASIHDD_MAX) < 0) {
                return Pccore.np2cfg + NP2CFG.sasihdd + num * 4096;
            }
        } else {
            // SCSI
            if (Integer.compareUnsigned(num, Sxsi_h.SCSIHDD_MAX) < 0) {
                return Pccore.np2cfg + NP2CFG.scsihdd + num * 4096;
            }
        }
        return Sxsi.sxsi_getfilename(drv);
    }

    /**
     * Bind all fixed drives
     */
    public static void diskdrv_hddbind() {
        final int fp = enter(112);
        int drv = 0;
        for (drv = 0x00; drv < 0x00 + Sxsi_h.SASIHDD_MAX; drv = drv + 1 & 0xff) {
            Sxsi.sxsi_devclose(drv);
        }
        for (drv = 0x20; drv < 0x20 + Sxsi_h.SCSIHDD_MAX; drv = drv + 1 & 0xff) {
            Sxsi.sxsi_devclose(drv);
        }
        // defined(SUPPORT_SCSI)
        for (drv = 0x00; drv < 0x00 + Sxsi_h.SASIHDD_MAX; drv = drv + 1 & 0xff) {
            Sxsi.sxsi_setdevtype(drv, ldu8(Pccore.np2cfg + NP2CFG.idetype + drv));
            if (ldu8(Pccore.np2cfg + NP2CFG.idetype + drv) == Sxsi_h.SXSIDEV_HDD) {
                if (Sxsi.sxsi_devopen(drv, Pccore.np2cfg + NP2CFG.sasihdd + (drv & 0x0f) * 4096) != Common_h.SUCCESS) {
                    Sxsi.sxsi_setdevtype(drv, Sxsi_h.SXSIDEV_NC);
                    if (Pccore.np2cfg + NP2CFG.sasihdd + (drv & 0x0f) * 4096 != 0 && lds8(Pccore.np2cfg + NP2CFG.sasihdd + (drv & 0x0f) * 4096) != 0) {
                        if (Dosio.file_islocked(Pccore.np2cfg + NP2CFG.sasihdd + (drv & 0x0f) * 4096) != 0) {
                            final int strbuf = fp + 0;
                            fill(strbuf, 0, 26);
                            stz(strbuf, "IDE#  file already opened");
                            st8(strbuf + 4, '0' + (drv & 0x0f));
                        } else {
                            final int strbuf = fp + 28;
                            fill(strbuf, 0, 22);
                            stz(strbuf, "IDE#  file open error");
                            st8(strbuf + 4, '0' + (drv & 0x0f));
                        }
                    }
                }
            } else if (ldu8(Pccore.np2cfg + NP2CFG.idetype + drv) == Sxsi_h.SXSIDEV_CDROM) {
                int sxsi = Sxsi.sxsi_getptr(drv);
                if (Sxsicd.sxsicd_open(sxsi, Pccore.np2cfg + NP2CFG.idecd + (drv & 0x0f) * 4096) == Common_h.SUCCESS) {
                    Milstr.milutf8_ncpy(sxsi + _SXSIDEV.fname, Pccore.np2cfg + NP2CFG.idecd + (drv & 0x0f) * 4096, 4096 / 1);
                    st8(sxsi + _SXSIDEV.flag, Sxsi_h.SXSIFLAG_READY | Sxsi_h.SXSIFLAG_FILEOPENED);
                }
            }
        }
        for (drv = 0x20; drv < 0x20 + Sxsi_h.SCSIHDD_MAX; drv = drv + 1 & 0xff) {
            Sxsi.sxsi_setdevtype(drv, Sxsi_h.SXSIDEV_HDD);
            if (Sxsi.sxsi_devopen(drv, Pccore.np2cfg + NP2CFG.scsihdd + (drv & 0x0f) * 4096) != Common_h.SUCCESS) {
                Sxsi.sxsi_setdevtype(drv, Sxsi_h.SXSIDEV_NC);
                if (Pccore.np2cfg + NP2CFG.scsihdd + (drv & 0x0f) * 4096 != 0 && lds8(Pccore.np2cfg + NP2CFG.scsihdd + (drv & 0x0f) * 4096) != 0) {
                    if (Dosio.file_islocked(Pccore.np2cfg + NP2CFG.scsihdd + (drv & 0x0f) * 4096) != 0) {
                        final int strbuf = fp + 52;
                        fill(strbuf, 0, 27);
                        stz(strbuf, "SCSI#  file already opened");
                        st8(strbuf + 5, '0' + (drv & 0x0f));
                    } else {
                        final int strbuf = fp + 80;
                        fill(strbuf, 0, 23);
                        stz(strbuf, "SCSI#  file open error");
                        st8(strbuf + 5, '0' + (drv & 0x0f));
                    }
                }
            }
        }
        leave(fp + 112);
    }

    /**
     * Set FDD image (force)
     * @param[in] drv The number of the drive
     * @param[in] fname The filename of the disk
     * @param[in] ftype the type of the disk
     * @param[in] readonly The flags of file
     */
    public static void diskdrv_readyfddex(int drv, int fname, int ftype, int readonly) {
        if (drv < 4 && (ldu8(Iocore.fdc + _FDC.equip) & 1 << drv) != 0) {
            if (fname != 0 && lds8(fname) != 0) {
                int attr = 0;
                attr = Dosio.file_attr(fname);
                if ((attr & Dosio_h.FILEATTR_READONLY) != 0) {
                    readonly = 1;
                }
                Fddfile.fdd_set(drv, fname, ftype, readonly);
                if ((ldu8(Iocore.fdc + _FDC.chgreg) & 4) == 0 || (ldu8(Iocore.fdc + _FDC.ctrlreg) & 0x08) != 0) {
                    st32(Iocore.fdc + _FDC.stat + drv * 4, Fdc_h.FDCRLT_AI | drv);
                    st8(Iocore.fdc + _FDC.us, drv);
                    Fdc.fdc_interrupt();
                }
                Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEFDD);
            }
        }
    }

    /**
     * Set FDD image
     * @param[in] drv The number of the drive
     * @param[in] fname The filename of the disk
     * @param[in] ftype the type of the disk
     * @param[in] readonly The flags of file
     */
    public static void diskdrv_setfddex(int drv, int fname, int ftype, int readonly) {
        if (drv < 4 && (ldu8(Iocore.fdc + _FDC.equip) & 1 << drv) != 0) {
            Fddfile.fdd_eject(drv);
            st32(diskdrv_delay + drv * 4, 0);
            st8(diskdrv_fname + drv * 4096, 0);
            st8(Pccore.np2cfg + NP2CFG.fddfile + drv * 4096, 0);
            st32(Iocore.fdc + _FDC.stat + drv * 4, Fdc_h.FDCRLT_AI | Fdc_h.FDCRLT_NR | drv);
            st8(Iocore.fdc + _FDC.us, drv);
            Fdc.fdc_interrupt();
            if (fname != 0) {
                int attr = 0;
                attr = Dosio.file_attr(fname);
                if ((attr & Dosio_h.FILEATTR_READONLY) != 0) {
                    readonly = 1;
                }
                st32(diskdrv_delay + drv * 4, 20);
                st32(diskdrv_ftype + drv * 4, ftype);
                st32(diskdrv_ro + drv * 4, readonly);
                Milstr.milutf8_ncpy(diskdrv_fname + drv * 4096, fname, 4096 / 1);
                Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.fddfile + drv * 4096, fname, 4096 / 1);
            }
            Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEFDD);
        }
    }

    /**
     * Callback
     */
    public static void diskdrv_callback() {
        int drv = 0;
        for (drv = 0; drv < 4; drv = drv + 1 & 0xff) {
            if (ld32(diskdrv_delay + drv * 4) != 0) {
                st32(diskdrv_delay + drv * 4, ld32(diskdrv_delay + drv * 4) - 1);
                if (ld32(diskdrv_delay + drv * 4) == 0) {
                    diskdrv_readyfddex(drv, diskdrv_fname + drv * 4096, ld32(diskdrv_ftype + drv * 4), ld32(diskdrv_ro + drv * 4));
                    st8(diskdrv_fname + drv * 4096, 0);
                }
            }
        }
    }
}
