// ported from np2kai: generic/hostdrvs.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVFILE
 */
public final class HDRVFILE {

    private HDRVFILE() {}

    public static final int SIZEOF = 32;

    /** s8[11] */
    public static final int fcbname = 0;
    /** u32 */
    public static final int caps = 12;
    /** u32 */
    public static final int size = 16;
    /** u32 */
    public static final int attr = 20;
    /** struct DOSDATE */
    public static final int date = 24;
    /** struct DOSTIME */
    public static final int time = 28;
}
