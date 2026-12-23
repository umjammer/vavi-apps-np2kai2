// ported from np2kai: lio/lio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct LIODRAW
 */
public final class LIODRAW {

    private LIODRAW() {}

    public static final int SIZEOF = 16;

    /** s16 */
    public static final int x1 = 0;
    /** s16 */
    public static final int y1 = 2;
    /** s16 */
    public static final int x2 = 4;
    /** s16 */
    public static final int y2 = 6;
    /** u32 */
    public static final int base = 8;
    /** u8 */
    public static final int flag = 12;
    /** u8 */
    public static final int palmax = 13;
    /** u8 */
    public static final int bank = 14;
    /** u8 */
    public static final int sbit = 15;
}
