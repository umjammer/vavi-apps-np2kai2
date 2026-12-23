// ported from np2kai: lio/gscreen.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GVIEW
 */
public final class GVIEW {

    private GVIEW() {}

    public static final int SIZEOF = 10;

    /** u8[2] */
    public static final int x1 = 0;
    /** u8[2] */
    public static final int y1 = 2;
    /** u8[2] */
    public static final int x2 = 4;
    /** u8[2] */
    public static final int y2 = 6;
    /** u8 */
    public static final int vdraw_bg = 8;
    /** u8 */
    public static final int vdraw_ln = 9;
}
