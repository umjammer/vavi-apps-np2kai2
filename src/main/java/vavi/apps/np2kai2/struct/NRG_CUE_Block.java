// ported from np2kai: diskimage/cd/cdd_nrg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NRG_CUE_Block
 */
public final class NRG_CUE_Block {

    private NRG_CUE_Block() {}

    public static final int SIZEOF = 8;

    /** u8 */
    public static final int adr_ctl = 0;
    /** u8 */
    public static final int track = 1;
    /** u8 */
    public static final int index = 2;
    /** u8 */
    public static final int __dummy1__ = 3;
    /** u32 */
    public static final int start_sector = 4;
}
