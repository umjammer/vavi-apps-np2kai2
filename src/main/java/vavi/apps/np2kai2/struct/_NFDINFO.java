// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _NFDINFO
 */
public final class _NFDINFO {

    private _NFDINFO() {}

    public static final int SIZEOF = 320688;

    /** struct _XDFINFO */
    public static final int xdf = 0;
    /** u32[255][164] */
    public static final int ptr = 12;
    /** u32[164] */
    public static final int tptr = 167292;
    /** u32[164] */
    public static final int trksize = 167948;
    /** u8[256][164] */
    public static final int retrycnt = 168604;
    /** u8[256][164] */
    public static final int diagretry = 210588;
    /** u8 */
    public static final int revision = 252572;
    /** u16 */
    public static final int trackcount = 252574;
    /** struct  */
    public static final int head = 252576;
}
