// ported from np2kai: sdl/dosio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FLISTH
 */
public final class _FLISTH {

    private _FLISTH() {}

    public static final int SIZEOF = 4100;

    /** s8[4096] */
    public static final int path = 0;
    /** void* */
    public static final int hdl = 4096;
}
