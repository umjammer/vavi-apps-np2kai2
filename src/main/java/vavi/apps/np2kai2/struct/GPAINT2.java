// ported from np2kai: lio/gpaint.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GPAINT2
 */
public final class GPAINT2 {

    private GPAINT2() {}

    public static final int SIZEOF = 20;

    /** u8[2] */
    public static final int x = 0;
    /** u8[2] */
    public static final int y = 2;
    /** u8 */
    public static final int dummy04 = 4;
    /** u8 */
    public static final int patleng = 5;
    /** u8[2] */
    public static final int off = 6;
    /** u8[2] */
    public static final int seg = 8;
    /** u8 */
    public static final int bdpal = 10;
    /** u8[5] */
    public static final int dummy0b = 11;
    /** u8[2] */
    public static final int workend = 16;
    /** u8[2] */
    public static final int workstart = 18;
}
