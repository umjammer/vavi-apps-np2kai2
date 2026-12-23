// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VF_Profile_t
 */
public final class VF_Profile_t {

    private VF_Profile_t() {}

    public static final int SIZEOF = 104;

    /** u8 */
    public static final int u8FilterCount = 0;
    /** struct VFE_t[3] */
    public static final int atFilters = 4;
    /** u8 */
    public static final int u8OutputNo = 100;
}
