// ported from np2kai: sound/mamebsd/ymfm_pcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct pcm_cache
 */
public final class pcm_cache {

    private pcm_cache() {}

    public static final int SIZEOF = 32;

    /** u32 */
    public static final int step = 0;
    /** u32 */
    public static final int total_level = 4;
    /** u32 */
    public static final int pan_left = 8;
    /** u32 */
    public static final int pan_right = 12;
    /** u32 */
    public static final int eg_sustain = 16;
    /** u8[6] */
    public static final int eg_rate = 20;
    /** u8 */
    public static final int lfo_step = 26;
    /** u8 */
    public static final int am_depth = 27;
    /** u8 */
    public static final int pm_depth = 28;
}
