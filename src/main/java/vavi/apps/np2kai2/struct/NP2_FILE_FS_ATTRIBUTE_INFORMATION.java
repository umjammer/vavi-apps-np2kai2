// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_FS_ATTRIBUTE_INFORMATION
 */
public final class NP2_FILE_FS_ATTRIBUTE_INFORMATION {

    private NP2_FILE_FS_ATTRIBUTE_INFORMATION() {}

    public static final int SIZEOF = 28;

    /** u32 */
    public static final int fileSystemAttributes = 0;
    /** s32 */
    public static final int maximumComponentNameLength = 4;
    /** u32 */
    public static final int fileSystemNameLength = 8;
    /** u16[7] */
    public static final int fileSystemName = 12;
}
