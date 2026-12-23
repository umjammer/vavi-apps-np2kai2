// ported from np2kai: sound/fmgen/fmgen_fmtimer.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TimerData
 */
public final class TimerData {

    private TimerData() {}

    public static final int SIZEOF = 24;

    /** u8 */
    public static final int status = 0;
    /** u8 */
    public static final int regtc = 1;
    /** u8[2] */
    public static final int regta = 2;
    /** s32 */
    public static final int timera = 4;
    /** s32 */
    public static final int timera_count = 8;
    /** s32 */
    public static final int timerb = 12;
    /** s32 */
    public static final int timerb_count = 16;
    /** s32 */
    public static final int timer_step = 20;
}
