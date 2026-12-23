// ported from np2kai: fdd/hdd_vhd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VPCVHDDYNAMIC
 */
public final class VPCVHDDYNAMIC {

    private VPCVHDDYNAMIC() {}

    public static final int SIZEOF = 584;

    /** struct FILE* */
    public static final int fh = 0;
    /** struct VPCVHDFOOTER */
    public static final int footer = 4;
    /** s64 */
    public static final int footer_pos = 520;
    /** u32 */
    public static final int footer_len = 528;
    /** u64 */
    public static final int current_size = 536;
    /** u64 */
    public static final int table_offset = 544;
    /** u32 */
    public static final int block_size = 552;
    /** u32 */
    public static final int sectors_per_block = 556;
    /** u32 */
    public static final int bitmap_size = 560;
    /** u32 */
    public static final int bat_entries = 564;
    /** u32* */
    public static final int bat = 568;
    /** u8* */
    public static final int bitmap = 572;
    /** u32 */
    public static final int bitmap_block = 576;
    /** u8 */
    public static final int bitmap_dirty = 580;
    /** u8 */
    public static final int write_failed = 581;
}
