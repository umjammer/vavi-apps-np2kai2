// ported from np2kai: sound/pcmmix.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PMIXTRK
 */
public final class PMIXTRK {

    private PMIXTRK() {}

    public static final int SIZEOF = 24;

    /** s16* */
    public static final int pcm = 0;
    /** u32 */
    public static final int remain = 4;
    /** struct PMIXDAT */
    public static final int data = 8;
    /** u32 */
    public static final int flag = 16;
    /** s32 */
    public static final int volume = 20;
}
