// ported from np2kai: sound/fmgen/fmgen_opm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPMData
 */
public final class OPMData {

    private OPMData() {}

    public static final int SIZEOF = 5196;

    /** struct TimerData */
    public static final int timer = 0;
    /** s32 */
    public static final int fmvolume = 24;
    /** u32 */
    public static final int clock = 28;
    /** u32 */
    public static final int rate = 32;
    /** u32 */
    public static final int pcmrate = 36;
    /** u32 */
    public static final int pmd = 40;
    /** u32 */
    public static final int amd = 44;
    /** u32 */
    public static final int lfocount = 48;
    /** u32 */
    public static final int lfodcount = 52;
    /** u32 */
    public static final int lfo_count_ = 56;
    /** u32 */
    public static final int lfo_count_diff_ = 60;
    /** u32 */
    public static final int lfo_step_ = 64;
    /** u32 */
    public static final int lfo_count_prev_ = 68;
    /** u32 */
    public static final int lfowaveform = 72;
    /** u32 */
    public static final int rateratio = 76;
    /** u32 */
    public static final int noise = 80;
    /** s32 */
    public static final int noisecount = 84;
    /** u32 */
    public static final int noisedelta = 88;
    /** bool */
    public static final int interpolation = 92;
    /** u8 */
    public static final int lfofreq = 93;
    /** u8 */
    public static final int status = 94;
    /** u8 */
    public static final int reg01 = 95;
    /** u8[8] */
    public static final int kc = 96;
    /** u8[8] */
    public static final int kf = 104;
    /** u8[8] */
    public static final int pan = 112;
    /** struct Channel4Data[8] */
    public static final int ch = 120;
    /** struct ChipData */
    public static final int chip = 4920;
}
