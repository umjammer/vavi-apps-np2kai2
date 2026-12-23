// ported from np2kai: diskimage/cd/cdd_nrg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NRG_DAO_Block32
 */
public final class NRG_DAO_Block32 {

    private NRG_DAO_Block32() {}

    public static final int SIZEOF = 30;

    /** s8[12] */
    public static final int isrc = 0;
    /** u16 */
    public static final int sector_size = 12;
    /** u8 */
    public static final int mode_code = 14;
    /** u8 */
    public static final int __dummy1__ = 15;
    /** u16 */
    public static final int __dummy2__ = 16;
    /** u32 */
    public static final int pregap_offset = 18;
    /** u32 */
    public static final int start_offset = 22;
    /** u32 */
    public static final int end_offset = 26;
}
