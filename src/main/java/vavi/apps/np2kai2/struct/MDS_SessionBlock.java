// ported from np2kai: diskimage/cd/cdd_mds.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MDS_SessionBlock
 */
public final class MDS_SessionBlock {

    private MDS_SessionBlock() {}

    public static final int SIZEOF = 24;

    /** s32 */
    public static final int session_start = 0;
    /** s32 */
    public static final int session_end = 4;
    /** u16 */
    public static final int session_number = 8;
    /** u8 */
    public static final int num_all_blocks = 10;
    /** u8 */
    public static final int num_nontrack_blocks = 11;
    /** u16 */
    public static final int first_track = 12;
    /** u16 */
    public static final int last_track = 14;
    /** u32 */
    public static final int __dummy2__ = 16;
    /** u32 */
    public static final int tracks_blocks_offset = 20;
}
