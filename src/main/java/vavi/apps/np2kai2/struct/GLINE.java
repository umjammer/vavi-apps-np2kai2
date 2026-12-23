// ported from np2kai: lio/gline.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GLINE
 */
public final class GLINE {

    private GLINE() {}

    public static final int SIZEOF = 18;

    /** u8[2] */
    public static final int x1 = 0;
    /** u8[2] */
    public static final int y1 = 2;
    /** u8[2] */
    public static final int x2 = 4;
    /** u8[2] */
    public static final int y2 = 6;
    /** u8 */
    public static final int pal = 8;
    /** u8 */
    public static final int type = 9;
    /** u8 */
    public static final int sw = 10;
    /** u8[2] */
    public static final int style = 11;
    /** u8 */
    public static final int patleng = 13;
    /** u8[2] */
    public static final int off = 14;
    /** u8[2] */
    public static final int seg = 16;
}
