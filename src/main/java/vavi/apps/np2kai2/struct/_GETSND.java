// ported from np2kai: sound/getsnd/getsnd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GETSND
 */
public final class _GETSND {

    private _GETSND() {}

    public static final int SIZEOF = 76;

    /** u8* */
    public static final int work = 0;
    /** u8* */
    public static final int buffer = 4;
    /** void* */
    public static final int buf = 8;
    /** u32 */
    public static final int remain = 12;
    /** s32 */
    public static final int mrate = 16;
    /** s32 */
    public static final int rem = 20;
    /** s32 */
    public static final int pcml = 24;
    /** s32 */
    public static final int pcmr = 28;
    /** u8* */
    public static final int datptr = 32;
    /** u32 */
    public static final int datsize = 36;
    /** void* */
    public static final int snd = 40;
    /** fn* */
    public static final int dec = 44;
    /** fn* */
    public static final int decend = 48;
    /** fn* */
    public static final int cnv = 52;
    /** u32 */
    public static final int samplingrate = 56;
    /** u32 */
    public static final int channels = 60;
    /** u32 */
    public static final int bit = 64;
    /** u32 */
    public static final int blocksamples = 68;
    /** u32 */
    public static final int blocksize = 72;
}
