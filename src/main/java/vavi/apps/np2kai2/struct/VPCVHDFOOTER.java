// ported from np2kai: fdd/hdd_vpc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VPCVHDFOOTER
 */
public final class VPCVHDFOOTER {

    private VPCVHDFOOTER() {}

    public static final int SIZEOF = 512;

    /** u8[8] */
    public static final int Cookie = 0;
    /** u8[4] */
    public static final int Features = 8;
    /** u8[4] */
    public static final int FileFormatVersion = 12;
    /** u8[8] */
    public static final int DataOffset = 16;
    /** u8[4] */
    public static final int TimeStamp = 24;
    /** u8[4] */
    public static final int CreatorApplication = 28;
    /** u8[4] */
    public static final int CreatorVersion = 32;
    /** u8[4] */
    public static final int CreatorHostOS = 36;
    /** u8[8] */
    public static final int OriginalSize = 40;
    /** u8[8] */
    public static final int CurrentSize = 48;
    /** u8[2] */
    public static final int Cylinder = 56;
    /** u8 */
    public static final int Heads = 58;
    /** u8 */
    public static final int SectorsPerCylinder = 59;
    /** u8[4] */
    public static final int DiskType = 60;
    /** u8[4] */
    public static final int CheckSum = 64;
    /** u8[16] */
    public static final int UniqueID = 68;
    /** u8[1] */
    public static final int SavedState = 84;
    /** u8[427] */
    public static final int ReservedUpto512 = 85;
}
