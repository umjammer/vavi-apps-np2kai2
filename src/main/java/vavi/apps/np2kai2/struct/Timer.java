// ported from np2kai: sound/fmgen/fmgen_fmtimer.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct Timer
 */
public final class Timer {

    private Timer() {}

    public static final int SIZEOF = 28;

    /** u8 */
    public static final int status = 4;
    /** u8 */
    public static final int regtc = 5;
    /** u8[2] */
    public static final int regta = 6;
    /** s32 */
    public static final int timera = 8;
    /** s32 */
    public static final int timera_count = 12;
    /** s32 */
    public static final int timerb = 16;
    /** s32 */
    public static final int timerb_count = 20;
    /** s32 */
    public static final int timer_step = 24;
}
