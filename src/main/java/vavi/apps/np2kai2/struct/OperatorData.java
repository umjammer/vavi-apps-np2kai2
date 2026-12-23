// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OperatorData
 */
public final class OperatorData {

    private OperatorData() {}

    public static final int SIZEOF = 144;

    /** s32 */
    public static final int out_ = 0;
    /** s32 */
    public static final int out2_ = 4;
    /** s32 */
    public static final int in2_ = 8;
    /** u32 */
    public static final int dp_ = 12;
    /** u32 */
    public static final int detune_ = 16;
    /** u32 */
    public static final int detune2_ = 20;
    /** u32 */
    public static final int multiple_ = 24;
    /** u32 */
    public static final int pg_count_ = 28;
    /** u32 */
    public static final int pg_diff_ = 32;
    /** s32 */
    public static final int pg_diff_lfo_ = 36;
    /** u32 */
    public static final int type_ = 40;
    /** u32 */
    public static final int bn_ = 44;
    /** s32 */
    public static final int eg_level_ = 48;
    /** s32 */
    public static final int eg_level_on_next_phase_ = 52;
    /** s32 */
    public static final int eg_count_ = 56;
    /** s32 */
    public static final int eg_count_diff_ = 60;
    /** s32 */
    public static final int eg_out_ = 64;
    /** s32 */
    public static final int tl_out_ = 68;
    /** s32 */
    public static final int eg_rate_ = 72;
    /** s32 */
    public static final int eg_curve_count_ = 76;
    /** s32 */
    public static final int ssg_offset_ = 80;
    /** s32 */
    public static final int ssg_vector_ = 84;
    /** s32 */
    public static final int ssg_phase_ = 88;
    /** u32 */
    public static final int key_scale_rate_ = 92;
    /** u32 */
    public static final int eg_phase_ = 96;
    /** u32 */
    public static final int ms_ = 100;
    /** u32 */
    public static final int tl_ = 104;
    /** u32 */
    public static final int tl_latch_ = 108;
    /** u32 */
    public static final int ar_ = 112;
    /** u32 */
    public static final int dr_ = 116;
    /** u32 */
    public static final int sr_ = 120;
    /** u32 */
    public static final int sl_ = 124;
    /** u32 */
    public static final int rr_ = 128;
    /** u32 */
    public static final int ks_ = 132;
    /** u32 */
    public static final int ssg_type_ = 136;
    /** bool */
    public static final int keyon_ = 140;
    /** bool */
    public static final int amon_ = 141;
    /** bool */
    public static final int param_changed_ = 142;
    /** bool */
    public static final int mute_ = 143;
}
