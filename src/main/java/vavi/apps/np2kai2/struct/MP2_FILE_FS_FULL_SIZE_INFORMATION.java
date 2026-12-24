// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MP2_FILE_FS_FULL_SIZE_INFORMATION
 */
public final class MP2_FILE_FS_FULL_SIZE_INFORMATION {

    private MP2_FILE_FS_FULL_SIZE_INFORMATION() {}

    public static final int SIZEOF = 32;

    /** u64 */
    public static final int TotalAllocationUnits = 0;
    /** u64 */
    public static final int CallerAvailableAllocationUnits = 8;
    /** u64 */
    public static final int ActualAvailableAllocationUnits = 16;
    /** u32 */
    public static final int SectorsPerAllocationUnit = 24;
    /** u32 */
    public static final int BytesPerSector = 28;
}
