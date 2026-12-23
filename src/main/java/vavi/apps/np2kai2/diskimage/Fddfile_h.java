// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.diskimage;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fddfile.h
 */
@SuppressWarnings("unused")
public final class Fddfile_h {

    private Fddfile_h() {}

    public static final int FDDFILE_MF = 128;
    public static final int FDDFILE_FM = 32;
    public static final int FDDFILE_AM = 8;
    public static final int FDDFILE_DDAM = 2;
    public static final int FDDFILE_NONE = 0;
    public static final int FDDCHECK_FM = 160;
    public static final int FDDCHECK_MFM = 128;
    public static final int FDDCHECK_DAM = 8;
    public static final int FDDCHECK_DDAM = 10;
    public static final int FDDWRITE_FM = 64;
    public static final int FDDWRITE_DDAM = 4;
    public static final int DISKTYPE_NOTREADY = 0;
    public static final int DISKTYPE_BETA = 1;
    public static final int DISKTYPE_D88 = 2;
    public static final int DISKTYPE_DCP = 3;
    public static final int DISKTYPE_MAHALITO = 4;
    public static final int DISKTYPE_NFD = 5;
    public static final int DISKTYPE_VFDD = 6;
    public static final int DISKTYPE_2D = 0;
    public static final int DISKTYPE_2DD = 1;
    public static final int DISKTYPE_2HD = 2;
}
