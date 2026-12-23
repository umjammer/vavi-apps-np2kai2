// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPN
 */
public final class OPN {

    private OPN() {}

    public static final int SIZEOF = 2544;

    /** u32[3] */
    public static final int fnum = 424;
    /** u32[3] */
    public static final int fnum3 = 436;
    /** u8[6] */
    public static final int fnum2 = 448;
    /** struct Channel4[3] */
    public static final int ch = 456;
}
