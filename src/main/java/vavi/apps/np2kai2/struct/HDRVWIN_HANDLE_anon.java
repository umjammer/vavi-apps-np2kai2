// ported from np2kai: generic/hostdrvwincompat.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVWIN_HANDLE_anon
 */
public final class HDRVWIN_HANDLE_anon {

    private HDRVWIN_HANDLE_anon() {}

    public static final int SIZEOF = 16396;

    /** struct DIR* */
    public static final int dir = 0;
    /** s8[8192] */
    public static final int directory = 4;
    /** u16[4096] */
    public static final int pattern = 8196;
    /** s32 */
    public static final int single = 16388;
    /** s32 */
    public static final int done = 16392;
}
