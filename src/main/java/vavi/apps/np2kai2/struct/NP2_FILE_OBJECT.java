// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_OBJECT
 */
public final class NP2_FILE_OBJECT {

    private NP2_FILE_OBJECT() {}

    public static final int SIZEOF = 64;

    /** s16 */
    public static final int Type = 0;
    /** s16 */
    public static final int Size = 2;
    /** u32 */
    public static final int DeviceObject = 4;
    /** u32 */
    public static final int Vpb = 8;
    /** u32 */
    public static final int FsContext = 12;
    /** u32 */
    public static final int FsContext2 = 16;
    /** u32 */
    public static final int SectionObjectPointer = 20;
    /** u32 */
    public static final int PrivateCacheMap = 24;
    /** u32 */
    public static final int FinalStatus = 28;
    /** u32 */
    public static final int RelatedFileObject = 32;
    /** u8 */
    public static final int LockOperation = 36;
    /** u8 */
    public static final int DeletePending = 37;
    /** u8 */
    public static final int ReadAccess = 38;
    /** u8 */
    public static final int WriteAccess = 39;
    /** u8 */
    public static final int DeleteAccess = 40;
    /** u8 */
    public static final int SharedRead = 41;
    /** u8 */
    public static final int SharedWrite = 42;
    /** u8 */
    public static final int SharedDelete = 43;
    /** u32 */
    public static final int Flags = 44;
    /** struct NP2_UNICODE_STRING */
    public static final int FileName = 48;
    /** u64 */
    public static final int CurrentByteOffset = 56;
}
