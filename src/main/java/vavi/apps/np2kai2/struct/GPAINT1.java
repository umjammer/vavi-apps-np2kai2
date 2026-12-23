// ported from np2kai: lio/gpaint.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GPAINT1
 */
public final class GPAINT1 {

    private GPAINT1() {}

    public static final int SIZEOF = 10;

    /** u8[2] */
    public static final int x = 0;
    /** u8[2] */
    public static final int y = 2;
    /** u8 */
    public static final int pal = 4;
    /** u8 */
    public static final int bdpal = 5;
    /** u8[2] */
    public static final int workend = 6;
    /** u8[2] */
    public static final int workstart = 8;
}
