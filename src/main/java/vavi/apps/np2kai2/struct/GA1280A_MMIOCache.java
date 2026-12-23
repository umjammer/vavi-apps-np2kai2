// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GA1280A_MMIOCache
 */
public final class GA1280A_MMIOCache {

    private GA1280A_MMIOCache() {}

    public static final int SIZEOF = 52;

    /** bool */
    public static final int host_window_enabled = 0;
    /** u32 */
    public static final int host_window_base = 4;
    /** u32 */
    public static final int host_window_bytes = 8;
    /** bool */
    public static final int closed_mapped_register_enabled = 12;
    /** u32 */
    public static final int closed_mapped_register_base = 16;
    /** u32 */
    public static final int closed_mapped_register_mask = 20;
    /** bool */
    public static final int flat_aperture_enabled = 24;
    /** u32 */
    public static final int flat_aperture_base = 28;
    /** u32 */
    public static final int flat_aperture_bytes = 32;
    /** u32 */
    public static final int flat_window_bytes = 36;
    /** u32 */
    public static final int mapped_register_window_size = 40;
    /** u32 */
    public static final int mapped_register_window_bytes = 44;
    /** bool */
    public static final int mapped_register_aperture_enabled = 48;
}
