// ported from np2kai: sound/beep.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _BEEP
 */
public final class _BEEP {

    private _BEEP() {}

    public static final int SIZEOF = 2108;

    /** u16 */
    public static final int cnt = 0;
    /** u16 */
    public static final int hz = 2;
    /** s32 */
    public static final int buz = 4;
    /** s32 */
    public static final int __puchi = 8;
    /** u8 */
    public static final int mode = 12;
    /** u8[3] */
    public static final int padding = 13;
    /** s32 */
    public static final int low = 16;
    /** s32 */
    public static final int enable = 20;
    /** s32 */
    public static final int lastenable = 24;
    /** s32 */
    public static final int lastremain = 28;
    /** s32 */
    public static final int lastonevt = 32;
    /** s32 */
    public static final int lastclk = 36;
    /** u32 */
    public static final int clock = 40;
    /** u32 */
    public static final int beep_data_curr_loc = 44;
    /** u32 */
    public static final int beep_data_load_loc = 48;
    /** u32 */
    public static final int beep_laskclk = 52;
    /** u32 */
    public static final int events = 56;
    /** struct BPEVENT[256] */
    public static final int event = 60;
}
