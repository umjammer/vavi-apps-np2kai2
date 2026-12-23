// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VF_CalcSample_t
 */
public final class VF_CalcSample_t {

    private VF_CalcSample_t() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int u32X = 0;
    /** u32 */
    public static final int u32Y = 4;
    /** u8 */
    public static final int u8Weight = 8;
}
