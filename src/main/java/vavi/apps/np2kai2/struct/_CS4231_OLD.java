// ported from np2kai: sound/cs4231.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CS4231_OLD
 */
public final class _CS4231_OLD {

    private _CS4231_OLD() {}

    public static final int SIZEOF = 2412;

    /** u32 */
    public static final int bufsize = 0;
    /** u32 */
    public static final int bufdatas = 4;
    /** u32 */
    public static final int bufpos = 8;
    /** u32 */
    public static final int bufwpos = 12;
    /** u32 */
    public static final int pos12 = 16;
    /** u32 */
    public static final int step12 = 20;
    /** u8 */
    public static final int enable = 24;
    /** u8 */
    public static final int portctrl = 25;
    /** u8 */
    public static final int dmairq = 26;
    /** u8 */
    public static final int dmach = 27;
    /** u16[16] */
    public static final int port = 28;
    /** u8 */
    public static final int adrs = 60;
    /** u8 */
    public static final int index = 61;
    /** u8 */
    public static final int intflag = 62;
    /** u8 */
    public static final int outenable = 63;
    /** u8 */
    public static final int extfunc = 64;
    /** u8 */
    public static final int extindex = 65;
    /** u16 */
    public static final int timer = 66;
    /** s32 */
    public static final int timercounter = 68;
    /** struct CS4231REG */
    public static final int reg = 72;
    /** u8[2048] */
    public static final int buffer = 104;
    /** u8[256] */
    public static final int devvolume = 2152;
    /** s32 */
    public static final int totalsample = 2408;
}
