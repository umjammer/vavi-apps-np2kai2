// ported from np2kai: diskimage/cd/cdd_mds.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MDS_Header
 */
public final class MDS_Header {

    private MDS_Header() {}

    public static final int SIZEOF = 88;

    /** u8[16] */
    public static final int signature = 0;
    /** u8[2] */
    public static final int version = 16;
    /** u16 */
    public static final int medium_type = 18;
    /** u16 */
    public static final int num_sessions = 20;
    /** u16[2] */
    public static final int __dummy1__ = 22;
    /** u16 */
    public static final int bca_len = 26;
    /** u32[2] */
    public static final int __dummy2__ = 28;
    /** u32 */
    public static final int bca_data_offset = 36;
    /** u32[6] */
    public static final int __dummy3__ = 40;
    /** u32 */
    public static final int disc_structures_offset = 64;
    /** u32[3] */
    public static final int __dummy4__ = 68;
    /** u32 */
    public static final int sessions_blocks_offset = 80;
    /** u32 */
    public static final int dpm_blocks_offset = 84;
}
