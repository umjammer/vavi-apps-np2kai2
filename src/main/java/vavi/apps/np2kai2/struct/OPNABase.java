// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNABase
 */
public final class OPNABase {

    private OPNABase() {}

    public static final int SIZEOF = 70320;

    /** u8[6] */
    public static final int pan = 424;
    /** u8[9] */
    public static final int fnum2 = 430;
    /** u8 */
    public static final int reg22 = 439;
    /** u32 */
    public static final int reg29 = 440;
    /** u32 */
    public static final int stmask = 444;
    /** u32 */
    public static final int statusnext = 448;
    /** u32 */
    public static final int lfocount = 452;
    /** u32 */
    public static final int lfodcount = 456;
    /** u32[6] */
    public static final int fnum = 460;
    /** u32[3] */
    public static final int fnum3 = 484;
    /** u8* */
    public static final int adpcmbuf = 496;
    /** u32 */
    public static final int adpcmmask = 500;
    /** u32 */
    public static final int adpcmnotice = 504;
    /** u32 */
    public static final int startaddr = 508;
    /** u32 */
    public static final int stopaddr = 512;
    /** u32 */
    public static final int memaddr = 516;
    /** u32 */
    public static final int limitaddr = 520;
    /** s32 */
    public static final int adpcmlevel = 524;
    /** s32 */
    public static final int adpcmvolume = 528;
    /** s32 */
    public static final int adpcmvol = 532;
    /** u32 */
    public static final int deltan = 536;
    /** s32 */
    public static final int adplc = 540;
    /** s32 */
    public static final int adpld = 544;
    /** u32 */
    public static final int adplbase = 548;
    /** s32 */
    public static final int adpcmx = 552;
    /** s32 */
    public static final int adpcmd = 556;
    /** s32 */
    public static final int adpcmout = 560;
    /** s32 */
    public static final int apout0 = 564;
    /** s32 */
    public static final int apout1 = 568;
    /** u32 */
    public static final int adpcmreadbuf = 572;
    /** bool */
    public static final int adpcmplay = 576;
    /** s8 */
    public static final int granuality = 577;
    /** bool */
    public static final int adpcmmask_ = 578;
    /** bool */
    public static final int cpustream = 579;
    /** u32 */
    public static final int cpufiford = 580;
    /** u32 */
    public static final int cpufifowr = 584;
    /** u32 */
    public static final int cpufifocount = 588;
    /** u8 */
    public static final int cpufifocur = 592;
    /** bool */
    public static final int cpufifolow = 593;
    /** u8[65536] */
    public static final int cpufifo = 594;
    /** u8 */
    public static final int control1 = 66130;
    /** u8 */
    public static final int control2 = 66131;
    /** u8[8] */
    public static final int adpcmreg = 66132;
    /** s32 */
    public static final int rhythmmask_ = 66140;
    /** struct Channel4[6] */
    public static final int ch = 66144;
}
