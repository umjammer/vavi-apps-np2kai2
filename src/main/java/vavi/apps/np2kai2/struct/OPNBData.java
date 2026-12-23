// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNBData
 */
public final class OPNBData {

    private OPNBData() {}

    public static final int SIZEOF = 270196;

    /** struct OPNABaseData */
    public static final int opnabase = 0;
    /** s32 */
    public static final int adpcmasize = 266328;
    /** struct ADPCMA[6] */
    public static final int adpcma = 266332;
    /** s8 */
    public static final int adpcmatl = 266548;
    /** s32 */
    public static final int adpcmatvol = 266552;
    /** u8 */
    public static final int adpcmakey = 266556;
    /** s32 */
    public static final int adpcmastep = 266560;
    /** u8[32] */
    public static final int adpcmareg = 266564;
    /** struct Channel4Data[6] */
    public static final int ch = 266596;
}
