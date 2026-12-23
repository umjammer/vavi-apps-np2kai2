// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNData
 */
public final class OPNData {

    private OPNData() {}

    public static final int SIZEOF = 2244;

    /** struct OPNBaseData */
    public static final int opnbase = 0;
    /** u32[3] */
    public static final int fnum = 412;
    /** u32[3] */
    public static final int fnum3 = 424;
    /** u8[6] */
    public static final int fnum2 = 436;
    /** struct Channel4Data[3] */
    public static final int ch = 444;
}
