// ported from np2kai: cbus/mpu98ii.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MPUTR
 */
public final class MPUTR {

    private MPUTR() {}

    public static final int SIZEOF = 11;

    /** u8 */
    public static final int step = 0;
    /** u8 */
    public static final int datas = 1;
    /** u8 */
    public static final int remain = 2;
    /** u8 */
    public static final int rstat = 3;
    /** u8 */
    public static final int recv = 4;
    /** u8[2] */
    public static final int padding = 5;
    /** u8[4] */
    public static final int data = 7;
}
