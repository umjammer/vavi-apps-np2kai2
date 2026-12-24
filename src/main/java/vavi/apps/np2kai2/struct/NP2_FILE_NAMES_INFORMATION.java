// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_NAMES_INFORMATION
 */
public final class NP2_FILE_NAMES_INFORMATION {

    private NP2_FILE_NAMES_INFORMATION() {}

    public static final int SIZEOF = 532;

    /** u32 */
    public static final int NextEntryOffset = 0;
    /** u32 */
    public static final int FileIndex = 4;
    /** u32 */
    public static final int FileNameLength = 8;
    /** u16[260] */
    public static final int FileName = 12;
}
