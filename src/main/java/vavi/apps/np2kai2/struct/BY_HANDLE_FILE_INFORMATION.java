// ported from np2kai: generic/hostdrvwincompat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BY_HANDLE_FILE_INFORMATION
 */
public final class BY_HANDLE_FILE_INFORMATION {

    private BY_HANDLE_FILE_INFORMATION() {}

    public static final int SIZEOF = 52;

    /** u32 */
    public static final int dwFileAttributes = 0;
    /** struct FILETIME */
    public static final int ftCreationTime = 4;
    /** struct FILETIME */
    public static final int ftLastAccessTime = 12;
    /** struct FILETIME */
    public static final int ftLastWriteTime = 20;
    /** u32 */
    public static final int dwVolumeSerialNumber = 28;
    /** u32 */
    public static final int nFileSizeHigh = 32;
    /** u32 */
    public static final int nFileSizeLow = 36;
    /** u32 */
    public static final int nNumberOfLinks = 40;
    /** u32 */
    public static final int nFileIndexHigh = 44;
    /** u32 */
    public static final int nFileIndexLow = 48;
}
