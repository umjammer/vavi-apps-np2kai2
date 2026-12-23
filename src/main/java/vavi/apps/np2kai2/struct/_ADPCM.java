// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _ADPCM
 */
public final class _ADPCM {

    private _ADPCM() {}

    public static final int SIZEOF = 262228;

    /** struct ADPCMREG */
    public static final int reg = 0;
    /** u32 */
    public static final int pos = 20;
    /** u32 */
    public static final int start = 24;
    /** u32 */
    public static final int stop = 28;
    /** u32 */
    public static final int limit = 32;
    /** s32 */
    public static final int level = 36;
    /** u32 */
    public static final int base = 40;
    /** s32 */
    public static final int samp = 44;
    /** s32 */
    public static final int delta = 48;
    /** s32 */
    public static final int remain = 52;
    /** s32 */
    public static final int step = 56;
    /** s32 */
    public static final int out0 = 60;
    /** s32 */
    public static final int out1 = 64;
    /** s32 */
    public static final int fb = 68;
    /** s32 */
    public static final int pertim = 72;
    /** u8 */
    public static final int status = 76;
    /** u8 */
    public static final int play = 77;
    /** u8 */
    public static final int mask = 78;
    /** u8 */
    public static final int fifopos = 79;
    /** u8[2] */
    public static final int fifo = 80;
    /** u8 */
    public static final int cpustream = 82;
    /** u8 */
    public static final int cpufifolow = 83;
}
