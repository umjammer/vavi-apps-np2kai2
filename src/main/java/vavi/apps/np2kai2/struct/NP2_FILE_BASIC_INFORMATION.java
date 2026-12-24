// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_BASIC_INFORMATION
 */
public final class NP2_FILE_BASIC_INFORMATION {

    private NP2_FILE_BASIC_INFORMATION() {}

    public static final int SIZEOF = 40;

    /** u64 */
    public static final int CreationTime = 0;
    /** u64 */
    public static final int LastAccessTime = 8;
    /** u64 */
    public static final int LastWriteTime = 16;
    /** u64 */
    public static final int ChangeTime = 24;
    /** u32 */
    public static final int FileAttributes = 32;
}
