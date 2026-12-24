// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_RENAME_INFORMATION
 */
public final class NP2_FILE_RENAME_INFORMATION {

    private NP2_FILE_RENAME_INFORMATION() {}

    public static final int SIZEOF = 12;

    /** u8 */
    public static final int ReplaceIfExists = 0;
    /** u32 */
    public static final int RootDirectory = 4;
    /** u32 */
    public static final int FileNameLength = 8;
}
