// ported from np2kai: fdd/hdd_vpc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VPCVHDDDH
 */
public final class VPCVHDDDH {

    private VPCVHDDDH() {}

    public static final int SIZEOF = 1024;

    /** u8[8] */
    public static final int Cookie = 0;
    /** u8[8] */
    public static final int DataOffset = 8;
    /** u8[8] */
    public static final int TableOffset = 16;
    /** u8[4] */
    public static final int HeaderVersion = 24;
    /** u8[4] */
    public static final int MaxTableEntries = 28;
    /** u8[4] */
    public static final int BlockSize = 32;
    /** u8[4] */
    public static final int CheckSum = 36;
    /** u8[16] */
    public static final int ParentUniqueID = 40;
    /** u8[4] */
    public static final int ParentTimeStamp = 56;
    /** u8[4] */
    public static final int Reserved0 = 60;
    /** u8[512] */
    public static final int ParentUnicodeName = 64;
    /** u8[192] */
    public static final int ParentLocatorEntries = 576;
    /** u8[256] */
    public static final int ReservedUpto1024 = 768;
}
