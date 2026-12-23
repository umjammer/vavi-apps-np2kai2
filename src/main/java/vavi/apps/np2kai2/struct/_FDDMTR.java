// ported from np2kai: fdd/fdd_mtr.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FDDMTR
 */
public final class _FDDMTR {

    private _FDDMTR() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int busy = 0;
    /** u8[4] */
    public static final int head = 4;
    /** u32 */
    public static final int nextevent = 8;
    /** u8 */
    public static final int curevent = 12;
}
