// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNAData
 */
public final class OPNAData {

    private OPNAData() {}

    public static final int SIZEOF = 266508;

    /** struct OPNABaseData */
    public static final int opnabase = 0;
    /** struct Rhythm[6] */
    public static final int rhythm = 266328;
    /** s8 */
    public static final int rhythmtl = 266496;
    /** s32 */
    public static final int rhythmtvol = 266500;
    /** u8 */
    public static final int rhythmkey = 266504;
}
