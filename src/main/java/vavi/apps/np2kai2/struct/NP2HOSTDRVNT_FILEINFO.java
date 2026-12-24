// ported from np2kai: generic/hostdrvnt.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRVNT_FILEINFO
 */
public final class NP2HOSTDRVNT_FILEINFO {

    private NP2HOSTDRVNT_FILEINFO() {}

    public static final int SIZEOF = 68;

    /** u16* */
    public static final int fileName = 0;
    /** u16* */
    public static final int hostFileName = 4;
    /** u8 */
    public static final int isRoot = 8;
    /** u8 */
    public static final int isDirectory = 9;
    /** struct _HDRVWIN_HANDLE* */
    public static final int hFindFile = 12;
    /** struct _HDRVWIN_HANDLE* */
    public static final int hFile = 16;
    /** void* */
    public static final int sfnMap = 20;
    /** u32 */
    public static final int sfnCount = 24;
    /** u8 */
    public static final int sfnMapBuilt = 28;
    /** u32 */
    public static final int hostdrvWinAPIDesiredAccess = 32;
    /** u32 */
    public static final int hostdrvShareAccess = 36;
    /** u32 */
    public static final int hostdrvWinAPICreateDisposition = 40;
    /** u32 */
    public static final int hostdrvFileAttributes = 44;
    /** u8 */
    public static final int deleteOnClose = 48;
    /** u8 */
    public static final int deleteIdentityValid = 49;
    /** u8 */
    public static final int allowDeleteChild = 50;
    /** u8 */
    public static final int reservedSecurityState = 51;
    /** u16 */
    public static final int extendLength = 52;
    /** u32 */
    public static final int deleteVolumeSerialNumber = 56;
    /** u32 */
    public static final int deleteFileIndexHigh = 60;
    /** u32 */
    public static final int deleteFileIndexLow = 64;
}
