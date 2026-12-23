// ported from np2kai: io/crtc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GRCG
 */
public final class _GRCG {

    private _GRCG() {}

    public static final int SIZEOF = 24;

    /** u32 */
    public static final int counter = 0;
    /** u16 */
    public static final int mode = 4;
    /** u8 */
    public static final int modereg = 6;
    /** u8 */
    public static final int padding = 7;
    /** struct PAIR16[4] */
    public static final int tile = 8;
    /** u32 */
    public static final int gdcwithgrcg = 16;
    /** u8 */
    public static final int chip = 20;
}
