// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct Operator
 */
public final class Operator {

    private Operator() {}

    public static final int SIZEOF = 160;

    /** struct Chip* */
    public static final int chip_ = 0;
    /** s32 */
    public static final int out_ = 4;
    /** s32 */
    public static final int out2_ = 8;
    /** s32 */
    public static final int in2_ = 12;
    /** u32 */
    public static final int dp_ = 16;
    /** u32 */
    public static final int detune_ = 20;
    /** u32 */
    public static final int detune2_ = 24;
    /** u32 */
    public static final int multiple_ = 28;
    /** u32 */
    public static final int pg_count_ = 32;
    /** u32 */
    public static final int pg_diff_ = 36;
    /** s32 */
    public static final int pg_diff_lfo_ = 40;
    /** u32 */
    public static final int type_ = 44;
    /** u32 */
    public static final int bn_ = 48;
    /** s32 */
    public static final int eg_level_ = 52;
    /** s32 */
    public static final int eg_level_on_next_phase_ = 56;
    /** s32 */
    public static final int eg_count_ = 60;
    /** s32 */
    public static final int eg_count_diff_ = 64;
    /** s32 */
    public static final int eg_out_ = 68;
    /** s32 */
    public static final int tl_out_ = 72;
    /** s32 */
    public static final int eg_rate_ = 76;
    /** s32 */
    public static final int eg_curve_count_ = 80;
    /** s32 */
    public static final int ssg_offset_ = 84;
    /** s32 */
    public static final int ssg_vector_ = 88;
    /** s32 */
    public static final int ssg_phase_ = 92;
    /** u32 */
    public static final int key_scale_rate_ = 96;
    /** u32 */
    public static final int eg_phase_ = 100;
    /** u32* */
    public static final int ams_ = 104;
    /** u32 */
    public static final int ms_ = 108;
    /** u32 */
    public static final int tl_ = 112;
    /** u32 */
    public static final int tl_latch_ = 116;
    /** u32 */
    public static final int ar_ = 120;
    /** u32 */
    public static final int dr_ = 124;
    /** u32 */
    public static final int sr_ = 128;
    /** u32 */
    public static final int sl_ = 132;
    /** u32 */
    public static final int rr_ = 136;
    /** u32 */
    public static final int ks_ = 140;
    /** u32 */
    public static final int ssg_type_ = 144;
    /** bool */
    public static final int keyon_ = 148;
    /** bool */
    public static final int amon_ = 149;
    /** bool */
    public static final int param_changed_ = 150;
    /** bool */
    public static final int mute_ = 151;
    /** s32 */
    public static final int dbgopout_ = 152;
    /** s32 */
    public static final int dbgpgout_ = 156;
}
