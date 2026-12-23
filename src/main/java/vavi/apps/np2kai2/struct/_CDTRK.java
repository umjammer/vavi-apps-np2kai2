// ported from np2kai: fdd/sxsicd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CDTRK
 */
public final class _CDTRK {

    private _CDTRK() {}

    public static final int SIZEOF = 96;

    /** u8 */
    public static final int adr_ctl = 0;
    /** u8 */
    public static final int point = 1;
    /** u32 */
    public static final int pos = 4;
    /** u32 */
    public static final int pos0 = 8;
    /** u32 */
    public static final int str_sec = 12;
    /** u32 */
    public static final int end_sec = 16;
    /** u32 */
    public static final int sectors = 20;
    /** u16 */
    public static final int sector_size = 24;
    /** u32 */
    public static final int pregap_sector = 28;
    /** u32 */
    public static final int start_sector = 32;
    /** u32 */
    public static final int end_sector = 36;
    /** u32 */
    public static final int img_pregap_sec = 40;
    /** u32 */
    public static final int img_start_sec = 44;
    /** u32 */
    public static final int img_end_sec = 48;
    /** u64 */
    public static final int pregap_offset = 56;
    /** u64 */
    public static final int start_offset = 64;
    /** u64 */
    public static final int end_offset = 72;
    /** u32 */
    public static final int pregap_sectors = 80;
    /** u32 */
    public static final int track_sectors = 84;
    /** u32 */
    public static final int pregap_offset_ex = 88;
}
