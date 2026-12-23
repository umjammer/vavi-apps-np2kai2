// ported from np2kai: diskimage/fd/fdd_dcp.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct __DCPINFO
 */
public final class __DCPINFO {

    private __DCPINFO() {}

    public static final int SIZEOF = 16;

    /** u8 */
    public static final int mediatype = 0;
    /** struct _XDFINFO */
    public static final int xdf = 4;
}
