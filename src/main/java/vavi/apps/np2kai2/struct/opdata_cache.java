// ported from np2kai: sound/mamebsd/ymfm_fm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct opdata_cache
 */
public final class opdata_cache {

    private opdata_cache() {}

    public static final int SIZEOF = 36;

    /** u16* */
    public static final int waveform = 0;
    /** u32 */
    public static final int phase_step = 4;
    /** u32 */
    public static final int total_level = 8;
    /** u32 */
    public static final int block_freq = 12;
    /** s32 */
    public static final int detune = 16;
    /** u32 */
    public static final int multiple = 20;
    /** u32 */
    public static final int eg_sustain = 24;
    /** u8[6] */
    public static final int eg_rate = 28;
    /** u8 */
    public static final int eg_shift = 34;
}
