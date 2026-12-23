// ported from np2kai: lio/gput1.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct LIOPUT
 */
public final class LIOPUT {

    private LIOPUT() {}

    public static final int SIZEOF = 16;

    /** s16 */
    public static final int x = 0;
    /** s16 */
    public static final int y = 2;
    /** u16 */
    public static final int width = 4;
    /** u16 */
    public static final int height = 6;
    /** u16 */
    public static final int off = 8;
    /** u16 */
    public static final int seg = 10;
    /** u8 */
    public static final int mode = 12;
    /** u8 */
    public static final int sw = 13;
    /** u8 */
    public static final int fg = 14;
    /** u8 */
    public static final int bg = 15;
}
