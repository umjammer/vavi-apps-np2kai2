// ported from np2kai: common/lstarray.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _LISTARRAY
 */
public final class _LISTARRAY {

    private _LISTARRAY() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int maxitems = 0;
    /** u32 */
    public static final int listsize = 4;
    /** u32 */
    public static final int items = 8;
    /** struct _LISTARRAY* */
    public static final int laNext = 12;
}
