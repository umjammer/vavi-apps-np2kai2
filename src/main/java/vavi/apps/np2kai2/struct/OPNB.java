// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNB
 */
public final class OPNB {

    private OPNB() {}

    public static final int SIZEOF = 74768;

    /** u8* */
    public static final int adpcmabuf = 70320;
    /** s32 */
    public static final int adpcmasize = 70324;
    /** struct ADPCMA[6] */
    public static final int adpcma = 70328;
    /** s8 */
    public static final int adpcmatl = 70544;
    /** s32 */
    public static final int adpcmatvol = 70548;
    /** u8 */
    public static final int adpcmakey = 70552;
    /** s32 */
    public static final int adpcmastep = 70556;
    /** u8[32] */
    public static final int adpcmareg = 70560;
    /** struct Channel4[6] */
    public static final int ch = 70592;
}
