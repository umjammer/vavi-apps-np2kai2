// ported from np2kai: cbus/mpu98ii.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MPUCMDS
 */
public final class MPUCMDS {

    private MPUCMDS() {}

    public static final int SIZEOF = 524;

    /** u8 */
    public static final int phase = 0;
    /** u8 */
    public static final int step = 1;
    /** u8 */
    public static final int cmd = 2;
    /** u8 */
    public static final int rstat = 3;
    /** u32 */
    public static final int datapos = 4;
    /** u32 */
    public static final int datacnt = 8;
    /** u8[512] */
    public static final int data = 12;
}
