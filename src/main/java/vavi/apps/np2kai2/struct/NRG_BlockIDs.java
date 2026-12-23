// ported from np2kai: diskimage/cd/cdd_nrg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NRG_BlockIDs
 */
public final class NRG_BlockIDs {

    private NRG_BlockIDs() {}

    public static final int SIZEOF = 12;

    /** s8* */
    public static final int block_id = 0;
    /** s32 */
    public static final int subblock_offset = 4;
    /** s32 */
    public static final int subblock_length = 8;
}
