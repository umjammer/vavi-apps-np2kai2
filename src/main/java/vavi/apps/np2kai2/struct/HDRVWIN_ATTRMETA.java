// ported from np2kai: generic/hostdrvwincompat.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVWIN_ATTRMETA
 */
public final class HDRVWIN_ATTRMETA {

    private HDRVWIN_ATTRMETA() {}

    public static final int SIZEOF = 12;

    /** s8* */
    public static final int path = 0;
    /** u32 */
    public static final int attrs = 4;
    /** struct HDRVWIN_ATTRMETA* */
    public static final int next = 8;
}
