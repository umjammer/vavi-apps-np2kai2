// ported from np2kai: fdd/sxsi.h

package vavi.apps.np2kai2.fdd;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsi.h
 */
@SuppressWarnings("unused")
public final class Sxsi_h {

    private Sxsi_h() {}

    public static final int SASIHDD_MAX = 4;
    public static final int SCSIHDD_MAX = 8;
    public static final int SXSIDRV_UNITMASK = 15;
    public static final int SXSIDRV_SASI = 0;
    public static final int SXSIDRV_SCSI = 32;
    public static final int SXSIDRV_IFMASK = 32;
    public static final int SXSIDEV_NC = 0;
    public static final int SXSIDEV_HDD = 1;
    public static final int SXSIDEV_CDROM = 2;
    public static final int SXSIDEV_MO = 3;
    public static final int SXSIDEV_SCANNER = 4;
    public static final int SXSIFLAG_READY = 1;
    public static final int SXSIFLAG_FILEOPENED = 2;
    public static final int CD_ECC_NOERROR = 0;
    public static final int CD_ECC_RECOVERED = 1;
    public static final int CD_ECC_ERROR = 2;
    public static final int CD_ECC_BITMASK = 3;
}
