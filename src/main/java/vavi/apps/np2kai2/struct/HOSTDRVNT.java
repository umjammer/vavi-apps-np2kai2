// ported from np2kai: generic/hostdrvnt.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HOSTDRVNT
 */
public final class HOSTDRVNT {

    private HOSTDRVNT() {}

    public static final int SIZEOF = 4456464;

    /** s32 */
    public static final int version = 0;
    /** s32 */
    public static final int cmdBaseVersion = 4;
    /** s32 */
    public static final int cmdInvokePos = 8;
    /** u32 */
    public static final int dataAddr = 12;
    /** struct NP2HOSTDRVNT_FILEINFO[65536] */
    public static final int files = 16;
}
