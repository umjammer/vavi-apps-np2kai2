// ported from np2kai: generic/hostdrvwincompat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WIN32_FILE_ATTRIBUTE_DATA
 */
public final class WIN32_FILE_ATTRIBUTE_DATA {

    private WIN32_FILE_ATTRIBUTE_DATA() {}

    public static final int SIZEOF = 36;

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
}
