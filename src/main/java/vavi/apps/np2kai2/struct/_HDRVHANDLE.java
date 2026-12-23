// ported from np2kai: generic/hostdrv.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _HDRVHANDLE
 */
public final class _HDRVHANDLE {

    private _HDRVHANDLE() {}

    public static final int SIZEOF = 4104;

    /** s32 */
    public static final int hdl = 0;
    /** u32 */
    public static final int mode = 4;
    /** s8[4096] */
    public static final int path = 8;
}
