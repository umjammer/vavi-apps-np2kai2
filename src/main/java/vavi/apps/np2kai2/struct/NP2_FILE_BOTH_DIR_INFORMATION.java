// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_BOTH_DIR_INFORMATION
 */
public final class NP2_FILE_BOTH_DIR_INFORMATION {

    private NP2_FILE_BOTH_DIR_INFORMATION() {}

    public static final int SIZEOF = 616;

    /** u32 */
    public static final int NextEntryOffset = 0;
    /** u32 */
    public static final int FileIndex = 4;
    /** u64 */
    public static final int CreationTime = 8;
    /** u64 */
    public static final int LastAccessTime = 16;
    /** u64 */
    public static final int LastWriteTime = 24;
    /** u64 */
    public static final int ChangeTime = 32;
    /** u64 */
    public static final int EndOfFile = 40;
    /** u64 */
    public static final int AllocationSize = 48;
    /** u32 */
    public static final int FileAttributes = 56;
    /** u32 */
    public static final int FileNameLength = 60;
    /** u32 */
    public static final int EaSize = 64;
    /** s8 */
    public static final int ShortNameLength = 68;
    /** u16[12] */
    public static final int ShortName = 70;
    /** u16[260] */
    public static final int FileName = 94;
}
