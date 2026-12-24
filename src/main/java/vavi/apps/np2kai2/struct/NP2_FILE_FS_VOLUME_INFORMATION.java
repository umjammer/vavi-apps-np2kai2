// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_FS_VOLUME_INFORMATION
 */
public final class NP2_FILE_FS_VOLUME_INFORMATION {

    private NP2_FILE_FS_VOLUME_INFORMATION() {}

    public static final int SIZEOF = 36;

    /** u64 */
    public static final int volumeCreationTime = 0;
    /** u32 */
    public static final int volumeSerialNumber = 8;
    /** u32 */
    public static final int volumeLabelLength = 12;
    /** u8 */
    public static final int supportsObjects = 16;
    /** u16[8] */
    public static final int volumeLabel = 18;
}
