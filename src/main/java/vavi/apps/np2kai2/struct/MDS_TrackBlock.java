// ported from np2kai: diskimage/cd/cdd_mds.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MDS_TrackBlock
 */
public final class MDS_TrackBlock {

    private MDS_TrackBlock() {}

    public static final int SIZEOF = 80;

    /** u8 */
    public static final int mode = 0;
    /** u8 */
    public static final int subchannel = 1;
    /** u8 */
    public static final int adr_ctl = 2;
    /** u8 */
    public static final int __dummy2__ = 3;
    /** u8 */
    public static final int point = 4;
    /** u32 */
    public static final int __dummy3__ = 5;
    /** u8 */
    public static final int min = 9;
    /** u8 */
    public static final int sec = 10;
    /** u8 */
    public static final int frame = 11;
    /** u32 */
    public static final int extra_offset = 12;
    /** u16 */
    public static final int sector_size = 16;
    /** u8[18] */
    public static final int __dummy4__ = 18;
    /** u32 */
    public static final int start_sector = 36;
    /** u64 */
    public static final int start_offset = 40;
    /** u8 */
    public static final int session = 48;
    /** u8[3] */
    public static final int __dummy5__ = 49;
    /** u32 */
    public static final int footer_offset = 52;
    /** u8[24] */
    public static final int __dummy6__ = 56;
}
