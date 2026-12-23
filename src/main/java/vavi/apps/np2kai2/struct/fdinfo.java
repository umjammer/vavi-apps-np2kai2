// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fdinfo
 */
public final class fdinfo {

    private fdinfo() {}

    public static final int SIZEOF = 320688;

    /** struct _XDFINFO */
    public static final int xdf = 0;
    /** struct _D88INFO */
    public static final int d88 = 0;
    /** struct _DCPINFO */
    public static final int dcp = 0;
    /** struct _DCPINFO */
    public static final int bkdsk = 0;
    /** struct _NFDINFO */
    public static final int nfd = 0;
    /** struct _VFDDINFO */
    public static final int vfdd = 0;
}
