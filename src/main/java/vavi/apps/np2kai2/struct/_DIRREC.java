// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DIRREC
 */
public final class _DIRREC {

    private _DIRREC() {}

    public static final int SIZEOF = 32;

    /** u8[11] */
    public static final int file_name = 0;
    /** u8 */
    public static final int file_attr = 11;
    /** u8[10] */
    public static final int f1 = 12;
    /** u8[2] */
    public static final int file_time = 22;
    /** u8[2] */
    public static final int file_date = 24;
    /** u8[2] */
    public static final int start_sector = 26;
    /** u8[4] */
    public static final int file_size = 28;
}
