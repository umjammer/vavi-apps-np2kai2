// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SFTREC
 */
public final class _SFTREC {

    private _SFTREC() {}

    public static final int SIZEOF = 43;

    /** u8[2] */
    public static final int handle_count = 0;
    /** u8[2] */
    public static final int open_mode = 2;
    /** u8 */
    public static final int file_attr = 4;
    /** u8[2] */
    public static final int dev_info_word = 5;
    /** u8[4] */
    public static final int dev_drvr_ptr = 7;
    /** u8[2] */
    public static final int start_sector = 11;
    /** u8[2] */
    public static final int file_time = 13;
    /** u8[2] */
    public static final int file_date = 15;
    /** u8[4] */
    public static final int file_size = 17;
    /** u8[4] */
    public static final int file_pos = 21;
    /** u8[2] */
    public static final int rel_sector = 25;
    /** u8[2] */
    public static final int abs_sector = 27;
    /** u8[2] */
    public static final int dir_sector = 29;
    /** u8 */
    public static final int dir_entry_no = 31;
    /** u8[11] */
    public static final int file_name = 32;
}
