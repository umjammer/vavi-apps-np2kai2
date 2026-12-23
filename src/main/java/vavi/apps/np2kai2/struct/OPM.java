// ported from np2kai: sound/fmgen/fmgen_opm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPM
 */
public final class OPM {

    private OPM() {}

    public static final int SIZEOF = 5968;

    /** s32 */
    public static final int fmvolume = 28;
    /** u32 */
    public static final int clock = 32;
    /** u32 */
    public static final int rate = 36;
    /** u32 */
    public static final int pcmrate = 40;
    /** u32 */
    public static final int pmd = 44;
    /** u32 */
    public static final int amd = 48;
    /** u32 */
    public static final int lfocount = 52;
    /** u32 */
    public static final int lfodcount = 56;
    /** u32 */
    public static final int lfo_count_ = 60;
    /** u32 */
    public static final int lfo_count_diff_ = 64;
    /** u32 */
    public static final int lfo_step_ = 68;
    /** u32 */
    public static final int lfo_count_prev_ = 72;
    /** u32 */
    public static final int lfowaveform = 76;
    /** u32 */
    public static final int rateratio = 80;
    /** u32 */
    public static final int noise = 84;
    /** s32 */
    public static final int noisecount = 88;
    /** u32 */
    public static final int noisedelta = 92;
    /** bool */
    public static final int interpolation = 96;
    /** u8 */
    public static final int lfofreq = 97;
    /** u8 */
    public static final int status = 98;
    /** u8 */
    public static final int reg01 = 99;
    /** u8[8] */
    public static final int kc = 100;
    /** u8[8] */
    public static final int kf = 108;
    /** u8[8] */
    public static final int pan = 116;
    /** struct Channel4[8] */
    public static final int ch = 124;
    /** struct Chip */
    public static final int chip = 5692;
}
