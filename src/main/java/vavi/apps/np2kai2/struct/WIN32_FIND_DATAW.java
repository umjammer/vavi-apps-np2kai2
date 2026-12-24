// ported from np2kai: generic/hostdrvwincompat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WIN32_FIND_DATAW
 */
public final class WIN32_FIND_DATAW {

    private WIN32_FIND_DATAW() {}

    public static final int SIZEOF = 8264;

    /** u32 */
    public static final int dwFileAttributes = 0;
    /** struct FILETIME */
    public static final int ftCreationTime = 4;
    /** struct FILETIME */
    public static final int ftLastAccessTime = 12;
    /** struct FILETIME */
    public static final int ftLastWriteTime = 20;
    /** u32 */
    public static final int nFileSizeHigh = 28;
    /** u32 */
    public static final int nFileSizeLow = 32;
    /** u32 */
    public static final int dwReserved0 = 36;
    /** u32 */
    public static final int dwReserved1 = 40;
    /** u16[4096] */
    public static final int cFileName = 44;
    /** u16[14] */
    public static final int cAlternateFileName = 8236;
}
