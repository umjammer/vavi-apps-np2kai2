// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DCPINFO
 */
public final class _DCPINFO {

    private _DCPINFO() {}

    public static final int SIZEOF = 816;

    /** struct _XDFINFO */
    public static final int xdf = 0;
    /** u32[160] */
    public static final int ptr = 12;
    /** struct _DCPHEAD */
    public static final int head = 652;
}
