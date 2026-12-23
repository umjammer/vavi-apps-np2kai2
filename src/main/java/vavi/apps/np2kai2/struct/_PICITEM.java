// ported from np2kai: io/pic.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PICITEM
 */
public final class _PICITEM {

    private _PICITEM() {}

    public static final int SIZEOF = 12;

    /** u8[4] */
    public static final int icw = 0;
    /** u8 */
    public static final int imr = 4;
    /** u8 */
    public static final int isr = 5;
    /** u8 */
    public static final int irr = 6;
    /** u8 */
    public static final int ocw3 = 7;
    /** u8 */
    public static final int pry = 8;
    /** u8 */
    public static final int writeicw = 9;
    /** u8[2] */
    public static final int padding = 10;
}
