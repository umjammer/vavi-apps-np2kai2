// ported from np2kai: diskimage/fd/fdd_head_dcp.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DCPHEAD
 */
public final class _DCPHEAD {

    private _DCPHEAD() {}

    public static final int SIZEOF = 162;

    /** u8 */
    public static final int mediatype = 0;
    /** u8[160] */
    public static final int trackmap = 1;
    /** u8 */
    public static final int alltrackflg = 161;
}
