// ported from np2kai: lio/lio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct LIOWORK
 */
public final class LIOWORK {

    private LIOWORK() {}

    public static final int SIZEOF = 24;

    /** u8 */
    public static final int scrnmode = 0;
    /** u8 */
    public static final int pos = 1;
    /** u8 */
    public static final int plane = 2;
    /** u8 */
    public static final int fgcolor = 3;
    /** u8 */
    public static final int bgcolor = 4;
    /** u8 */
    public static final int padding = 5;
    /** u8[8] */
    public static final int color = 6;
    /** u8[2] */
    public static final int viewx1 = 14;
    /** u8[2] */
    public static final int viewy1 = 16;
    /** u8[2] */
    public static final int viewx2 = 18;
    /** u8[2] */
    public static final int viewy2 = 20;
    /** u8 */
    public static final int disp = 22;
    /** u8 */
    public static final int access = 23;
}
