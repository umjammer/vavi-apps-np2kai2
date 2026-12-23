// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CDS4
 */
public final class _CDS4 {

    private _CDS4() {}

    public static final int SIZEOF = 88;

    /** s8[67] */
    public static final int current_path = 0;
    /** u8[2] */
    public static final int flags = 67;
    /** u8[10] */
    public static final int f1 = 69;
    /** u8[2] */
    public static final int root_ofs = 79;
    /** u8[7] */
    public static final int f2 = 81;
}
