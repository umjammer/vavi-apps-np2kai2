// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct Channel4Data
 */
public final class Channel4Data {

    private Channel4Data() {}

    public static final int SIZEOF = 600;

    /** u32 */
    public static final int fb = 0;
    /** s32[4] */
    public static final int buf = 4;
    /** s32 */
    public static final int algo_ = 20;
    /** struct OperatorData[4] */
    public static final int op = 24;
}
