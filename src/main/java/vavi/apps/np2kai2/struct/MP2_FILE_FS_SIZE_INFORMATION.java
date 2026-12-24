// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MP2_FILE_FS_SIZE_INFORMATION
 */
public final class MP2_FILE_FS_SIZE_INFORMATION {

    private MP2_FILE_FS_SIZE_INFORMATION() {}

    public static final int SIZEOF = 24;

    /** u64 */
    public static final int TotalAllocationUnits = 0;
    /** u64 */
    public static final int AvailableAllocationUnits = 8;
    /** u32 */
    public static final int SectorsPerAllocationUnit = 16;
    /** u32 */
    public static final int BytesPerSector = 20;
}
