// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct IF4DOS
 */
public final class IF4DOS {

    private IF4DOS() {}

    public static final int SIZEOF = 15;

    /** u8 */
    public static final int drive_no = 0;
    /** u8 */
    public static final int dosver_major = 1;
    /** u8 */
    public static final int dosver_minor = 2;
    /** u8[2] */
    public static final int sda_off = 3;
    /** u8[2] */
    public static final int sda_seg = 5;
    /** u8[4] */
    public static final int handoff_sig = 7;
    /** u8[2] */
    public static final int cds_off = 11;
    /** u8[2] */
    public static final int cds_seg = 13;
}
