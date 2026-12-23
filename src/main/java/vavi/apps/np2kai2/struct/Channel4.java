// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct Channel4
 */
public final class Channel4 {

    private Channel4() {}

    public static final int SIZEOF = 696;

    /** u32 */
    public static final int fb = 0;
    /** s32[4] */
    public static final int buf = 4;
    /** s32*[3] */
    public static final int in = 20;
    /** s32*[3] */
    public static final int out = 32;
    /** s32* */
    public static final int pms = 44;
    /** s32 */
    public static final int algo_ = 48;
    /** struct Chip* */
    public static final int chip_ = 52;
    /** struct Operator[4] */
    public static final int op = 56;
}
