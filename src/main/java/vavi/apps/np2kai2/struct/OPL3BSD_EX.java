// ported from np2kai: sound/mamebsd/np2ymfm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPL3BSD_EX
 */
public final class OPL3BSD_EX {

    private OPL3BSD_EX() {}

    public static final int SIZEOF = 172;

    /** s32 */
    public static final int clock = 0;
    /** s32 */
    public static final int fmrate = 4;
    /** s32 */
    public static final int playrate = 8;
    /** f64 */
    public static final int fmcounter_rem = 12;
    /** s16[4] */
    public static final int lastsample = 20;
    /** u8 */
    public static final int reg_addr = 28;
    /** u8 */
    public static final int reg_timer1 = 29;
    /** u8 */
    public static final int reg_timer2 = 30;
    /** u8 */
    public static final int reg_timerctrl = 31;
    /** bool[2] */
    public static final int timer_valid = 32;
    /** bool[2] */
    public static final int timer_intr = 34;
    /** u32[2] */
    public static final int timer_startclock = 36;
    /** u8[128] */
    public static final int reserved = 44;
}
