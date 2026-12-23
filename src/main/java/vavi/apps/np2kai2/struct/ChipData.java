// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ChipData
 */
public final class ChipData {

    private ChipData() {}

    public static final int SIZEOF = 276;

    /** u32 */
    public static final int ratio_ = 0;
    /** u32 */
    public static final int aml_ = 4;
    /** u32 */
    public static final int pml_ = 8;
    /** s32 */
    public static final int pmv_ = 12;
    /** u32 */
    public static final int optype_ = 16;
    /** u32[16][4] */
    public static final int multable_ = 20;
}
