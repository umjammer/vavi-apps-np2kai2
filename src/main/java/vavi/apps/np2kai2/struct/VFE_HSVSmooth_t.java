// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VFE_HSVSmooth_t
 */
public final class VFE_HSVSmooth_t {

    private VFE_HSVSmooth_t() {}

    public static final int SIZEOF = 32;

    /** struct VFE_Base_t */
    public static final int tBase = 0;
    /** u32 */
    public static final int u32Radius = 8;
    /** u32 */
    public static final int u32Sample = 12;
    /** u32 */
    public static final int u32HDiff = 16;
    /** u32 */
    public static final int u32SDiff = 20;
    /** u32 */
    public static final int u32VDiff = 24;
    /** u32 */
    public static final int u32WType = 28;
}
