// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNABaseData
 */
public final class OPNABaseData {

    private OPNABaseData() {}

    public static final int SIZEOF = 266328;

    /** struct OPNBaseData */
    public static final int opnbase = 0;
    /** u8[6] */
    public static final int pan = 412;
    /** u8[9] */
    public static final int fnum2 = 418;
    /** u8 */
    public static final int reg22 = 427;
    /** u32 */
    public static final int reg29 = 428;
    /** u32 */
    public static final int stmask = 432;
    /** u32 */
    public static final int statusnext = 436;
    /** u32 */
    public static final int lfocount = 440;
    /** u32 */
    public static final int lfodcount = 444;
    /** u32[6] */
    public static final int fnum = 448;
    /** u32[3] */
    public static final int fnum3 = 472;
    /** bool */
    public static final int is_adpcmbuf = 484;
    /** u8[262144] */
    public static final int adpcmbuf = 485;
    /** u32 */
    public static final int adpcmmask = 262632;
    /** u32 */
    public static final int adpcmnotice = 262636;
    /** u32 */
    public static final int startaddr = 262640;
    /** u32 */
    public static final int stopaddr = 262644;
    /** u32 */
    public static final int memaddr = 262648;
    /** u32 */
    public static final int limitaddr = 262652;
    /** s32 */
    public static final int adpcmlevel = 262656;
    /** s32 */
    public static final int adpcmvolume = 262660;
    /** s32 */
    public static final int adpcmvol = 262664;
    /** u32 */
    public static final int deltan = 262668;
    /** s32 */
    public static final int adplc = 262672;
    /** s32 */
    public static final int adpld = 262676;
    /** u32 */
    public static final int adplbase = 262680;
    /** s32 */
    public static final int adpcmx = 262684;
    /** s32 */
    public static final int adpcmd = 262688;
    /** s32 */
    public static final int adpcmout = 262692;
    /** s32 */
    public static final int apout0 = 262696;
    /** s32 */
    public static final int apout1 = 262700;
    /** u32 */
    public static final int adpcmreadbuf = 262704;
    /** bool */
    public static final int adpcmplay = 262708;
    /** s8 */
    public static final int granuality = 262709;
    /** bool */
    public static final int adpcmmask_ = 262710;
    /** u8 */
    public static final int control1 = 262711;
    /** u8 */
    public static final int control2 = 262712;
    /** u8[8] */
    public static final int adpcmreg = 262713;
    /** s32 */
    public static final int rhythmmask_ = 262724;
    /** struct Channel4Data[6] */
    public static final int ch = 262728;
}
