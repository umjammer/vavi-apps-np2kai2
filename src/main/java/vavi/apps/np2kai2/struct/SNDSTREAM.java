// ported from np2kai: sound/sound.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SNDSTREAM
 */
public final class SNDSTREAM {

    private SNDSTREAM() {}

    public static final int SIZEOF = 152;

    /** s32* */
    public static final int buffer = 0;
    /** s32* */
    public static final int ptr = 4;
    /** u32 */
    public static final int samples = 8;
    /** u32 */
    public static final int reserve = 12;
    /** u32 */
    public static final int remain = 16;
    /** struct CBTBL* */
    public static final int cbreg = 20;
    /** struct CBTBL[16] */
    public static final int cb = 24;
}
