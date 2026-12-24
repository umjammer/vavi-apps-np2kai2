// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_STANDARD_INFORMATION
 */
public final class NP2_FILE_STANDARD_INFORMATION {

    private NP2_FILE_STANDARD_INFORMATION() {}

    public static final int SIZEOF = 24;

    /** u64 */
    public static final int AllocationSize = 0;
    /** u64 */
    public static final int EndOfFile = 8;
    /** u32 */
    public static final int NumberOfLinks = 16;
    /** u8 */
    public static final int DeletePending = 20;
    /** u8 */
    public static final int Directory = 21;
}
