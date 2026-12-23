// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _INTRST
 */
public final class _INTRST {

    private _INTRST() {}

    public static final int SIZEOF = 72;

    /** bool */
    public static final int is_chardev = 0;
    /** struct  */
    public static final int r = 1;
    /** s8* */
    public static final int fcbname_ptr = 28;
    /** s8* */
    public static final int filename_ptr = 32;
    /** s8* */
    public static final int fcbname_ptr_2 = 36;
    /** s8* */
    public static final int filename_ptr_2 = 40;
    /** struct _SRCHREC* */
    public static final int srchrec_ptr = 44;
    /** struct _DIRREC* */
    public static final int dirrec_ptr = 48;
    /** struct _SRCHREC* */
    public static final int srchrec_ptr_2 = 52;
    /** struct _DIRREC* */
    public static final int dirrec_ptr_2 = 56;
    /** u8* */
    public static final int srch_attr_ptr = 60;
    /** s8* */
    public static final int root_path = 64;
    /** s8* */
    public static final int current_path = 68;
}
