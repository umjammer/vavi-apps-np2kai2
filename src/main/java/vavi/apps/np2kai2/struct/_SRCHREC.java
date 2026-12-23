// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SRCHREC
 */
public final class _SRCHREC {

    private _SRCHREC() {}

    public static final int SIZEOF = 21;

    /** u8 */
    public static final int drive_no = 0;
    /** s8[11] */
    public static final int srch_mask = 1;
    /** u8 */
    public static final int attr_mask = 12;
    /** u8[2] */
    public static final int dir_entry_no = 13;
    /** u8[2] */
    public static final int dir_sector = 15;
    /** u8[4] */
    public static final int f1 = 17;
}
