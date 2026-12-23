// ported from np2kai: bios/rsbios.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct RSBIOS
 */
public final class RSBIOS {

    private RSBIOS() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int INT = 0;
    /** u8 */
    public static final int BFLG = 1;
    /** u8 */
    public static final int FLAG = 2;
    /** u8 */
    public static final int CMD = 3;
    /** u8 */
    public static final int STIME = 4;
    /** u8 */
    public static final int RTIME = 5;
    /** u8[2] */
    public static final int XOFF = 6;
    /** u8[2] */
    public static final int XON = 8;
    /** u8[2] */
    public static final int HEADP = 10;
    /** u8[2] */
    public static final int TAILP = 12;
    /** u8[2] */
    public static final int CNT = 14;
    /** u8[2] */
    public static final int PUTP = 16;
    /** u8[2] */
    public static final int GETP = 18;
}
