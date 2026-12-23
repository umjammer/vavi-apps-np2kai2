// ported from np2kai: sound/pcmmix.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PMIXDAT
 */
public final class PMIXDAT {

    private PMIXDAT() {}

    public static final int SIZEOF = 8;

    /** s16* */
    public static final int sample = 0;
    /** u32 */
    public static final int samples = 4;
}
