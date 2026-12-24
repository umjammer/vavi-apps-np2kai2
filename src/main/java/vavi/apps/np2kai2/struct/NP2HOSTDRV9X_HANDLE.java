// ported from np2kai: generic/hostdrv9x.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRV9X_HANDLE
 */
public final class NP2HOSTDRV9X_HANDLE {

    private NP2HOSTDRV9X_HANDLE() {}

    public static final int SIZEOF = 16488;

    /** u8 */
    public static final int type = 0;
    /** u8 */
    public static final int findFlags = 1;
    /** u16 */
    public static final int generation = 2;
    /** struct _HDRVWIN_HANDLE* */
    public static final int handle = 4;
    /** u32 */
    public static final int desiredAccess = 8;
    /** u32 */
    public static final int shareMode = 12;
    /** u16[4096] */
    public static final int path = 16;
    /** struct WIN32_FIND_DATAW */
    public static final int findData = 8208;
    /** u32 */
    public static final int searchAttr = 16472;
    /** struct HDRVSFNENTRY* */
    public static final int sfnMap = 16476;
    /** u32 */
    public static final int sfnCount = 16480;
    /** u8 */
    public static final int sfnMapBuilt = 16484;
}
