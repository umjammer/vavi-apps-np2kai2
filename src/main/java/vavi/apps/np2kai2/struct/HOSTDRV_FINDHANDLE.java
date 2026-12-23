// ported from np2kai: generic/hostdrv.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HOSTDRV_FINDHANDLE
 */
public final class HOSTDRV_FINDHANDLE {

    private HOSTDRV_FINDHANDLE() {}

    public static final int SIZEOF = 12;

    /** struct _LISTARRAY* */
    public static final int flist = 0;
    /** u32 */
    public static final int flistpos = 4;
    /** u16 */
    public static final int flistidx = 8;
}
