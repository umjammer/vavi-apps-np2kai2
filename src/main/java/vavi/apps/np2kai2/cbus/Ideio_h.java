// ported from np2kai: cbus/ideio.h

package vavi.apps.np2kai2.cbus;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ideio.h
 */
@SuppressWarnings("unused")
public final class Ideio_h {

    private Ideio_h() {}

    public static final int IDE_IRQ = 9;
    public static final int IDETYPE_NONE = 0;
    public static final int IDETYPE_HDD = 1;
    public static final int IDETYPE_CDROM = 2;
    public static final int IDEDIR_NONE = 0;
    public static final int IDEDIR_OUT = 1;
    public static final int IDEDIR_IN = 2;
    public static final int IDETC_TRANSFEREND = 0;
    public static final int IDETC_ATAPIREAD = 1;
    public static final int IDETC_NOBIOS = 0;
    public static final int IDETC_BIOS = 1;
    public static final int IDEERR_BBK = 128;
    public static final int IDEERR_UNC = 64;
    public static final int IDEERR_MCNG = 32;
    public static final int IDEERR_IDNF = 16;
    public static final int IDEERR_MCRQ = 8;
    public static final int IDEERR_ABRT = 4;
    public static final int IDEERR_TR0 = 2;
    public static final int IDEERR_AMNF = 1;
    public static final int IDEINTR_REL = 4;
    public static final int IDEINTR_IO = 2;
    public static final int IDEINTR_CD = 1;
    public static final int IDESTAT_BSY = 128;
    public static final int IDESTAT_DRDY = 64;
    public static final int IDESTAT_DWF = 32;
    public static final int IDESTAT_DSC = 16;
    public static final int IDESTAT_DRQ = 8;
    public static final int IDESTAT_CORR = 4;
    public static final int IDESTAT_INDX = 2;
    public static final int IDESTAT_ERR = 1;
    public static final int IDESTAT_DMRD = 32;
    public static final int IDESTAT_SERV = 16;
    public static final int IDESTAT_CHK = 1;
    public static final int IDEDEV_LBA = 64;
    public static final int IDEDEV_DEV = 16;
    public static final int IDECTRL_SRST = 4;
    public static final int IDECTRL_NIEN = 2;
}
