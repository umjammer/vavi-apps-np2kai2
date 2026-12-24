// ported from np2kai: generic/hostdrvwincompat.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVWIN_LOCK
 */
public final class HDRVWIN_LOCK {

    private HDRVWIN_LOCK() {}

    public static final int SIZEOF = 24;

    /** u64 */
    public static final int off = 0;
    /** u64 */
    public static final int len = 8;
    /** struct HDRVWIN_LOCK* */
    public static final int next = 16;
}
