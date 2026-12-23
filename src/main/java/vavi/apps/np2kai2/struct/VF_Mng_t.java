// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VF_Mng_t
 */
public final class VF_Mng_t {

    private VF_Mng_t() {}

    public static final int SIZEOF = 1400;

    /** bool */
    public static final int bEnable = 0;
    /** u8 */
    public static final int u8ProfileCount = 1;
    /** struct VF_Profile_t[3] */
    public static final int atProfile = 4;
    /** u8 */
    public static final int u8ProfileNo = 316;
    /** u8 */
    public static final int u8SetProfileNo = 317;
    /** u16 */
    public static final int u16MaxWidth = 318;
    /** u16 */
    public static final int u16MaxHeight = 320;
    /** u16 */
    public static final int u16Width = 322;
    /** u16 */
    public static final int u16Height = 324;
    /** u8 */
    public static final int u8MaxRadius = 326;
    /** bool */
    public static final int bBufferMain = 327;
    /** struct VF_Dot_t* */
    public static final int ptBuffer = 328;
    /** u8* */
    public static final int pu8VRAM = 332;
    /** u8* */
    public static final int pu8Dirty = 336;
    /** u8* */
    public static final int pu8DirtyOrg = 340;
    /** u32 */
    public static final int u32Pallet = 344;
    /** u8 */
    public static final int u8WorkSize = 348;
    /** struct VF_WorkDot_t* */
    public static final int ptWork = 352;
    /** u32[256] */
    public static final int au32WorkFF = 356;
    /** u16 */
    public static final int u16WorkX = 1380;
    /** u16 */
    public static final int u16WorkY = 1382;
    /** u16 */
    public static final int u16WorkSrcX = 1384;
    /** u16 */
    public static final int u16WorkSrcY = 1386;
    /** bool */
    public static final int bWorkHSV = 1388;
    /** u8 */
    public static final int u8MaxSample = 1389;
    /** struct VF_CalcSample_t* */
    public static final int ptCalcSample = 1392;
    /** u8 */
    public static final int u8CachedRadius = 1396;
    /** u8 */
    public static final int u8CachedSample = 1397;
    /** u8 */
    public static final int u8CachedWType = 1398;
    /** bool */
    public static final int bCalcSampleValid = 1399;
}
