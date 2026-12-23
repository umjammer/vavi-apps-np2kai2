// ported from np2kai: vram/maketext.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TRAM_T
 */
public final class TRAM_T {

    private TRAM_T() {}

    public static final int SIZEOF = 12;

    /** u8 */
    public static final int timing = 0;
    /** u8 */
    public static final int count = 1;
    /** u8 */
    public static final int renewal = 2;
    /** u8 */
    public static final int gaiji = 3;
    /** u8 */
    public static final int attr = 4;
    /** u8 */
    public static final int curdisp = 5;
    /** u8 */
    public static final int curdisplast = 6;
    /** u8 */
    public static final int blink = 7;
    /** u8 */
    public static final int blinkdisp = 8;
    /** u16 */
    public static final int curpos = 10;
}
