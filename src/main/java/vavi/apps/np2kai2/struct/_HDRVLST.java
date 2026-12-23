// ported from np2kai: generic/hostdrvs.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _HDRVLST
 */
public final class _HDRVLST {

    private _HDRVLST() {}

    public static final int SIZEOF = 4128;

    /** struct HDRVFILE */
    public static final int file = 0;
    /** s8[4096] */
    public static final int szFilename = 32;
}
