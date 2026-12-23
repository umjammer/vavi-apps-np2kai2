// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VFDDINFO
 */
public final class _VFDDINFO {

    private _VFDDINFO() {}

    public static final int SIZEOF = 66824;

    /** struct _XDFINFO */
    public static final int xdf = 0;
    /** s32[26][160] */
    public static final int ptr = 12;
    /** struct _VFDD_HEAD */
    public static final int head = 16652;
    /** struct _VFDD_ID[26][160] */
    public static final int id = 16872;
    /** struct _VFDD_SP */
    public static final int sp_dmy = 66792;
}
