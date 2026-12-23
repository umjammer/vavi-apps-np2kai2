// ported from np2kai: diskimage/fd/fdd_head_vfdd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VFDD_HEAD
 */
public final class _VFDD_HEAD {

    private _VFDD_HEAD() {}

    public static final int SIZEOF = 220;

    /** s8[8] */
    public static final int verID = 0;
    /** s8[128] */
    public static final int memo = 8;
    /** s16 */
    public static final int write_protect = 136;
    /** s16 */
    public static final int spdrv = 138;
    /** s8[80] */
    public static final int dmy = 140;
}
