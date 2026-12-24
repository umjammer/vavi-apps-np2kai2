// ported from np2kai: generic/hostdrv9x.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct H9X_SF_FILE_RECORD
 */
public final class H9X_SF_FILE_RECORD {

    private H9X_SF_FILE_RECORD() {}

    public static final int SIZEOF = 8236;

    /** u32 */
    public static final int index = 0;
    /** u16 */
    public static final int generation = 4;
    /** u8 */
    public static final int type = 6;
    /** u8 */
    public static final int reserved = 7;
    /** u32 */
    public static final int desiredAccess = 8;
    /** u32 */
    public static final int shareMode = 12;
    /** u32 */
    public static final int volumeSerialNumber = 16;
    /** u32 */
    public static final int fileIndexHigh = 20;
    /** u32 */
    public static final int fileIndexLow = 24;
    /** u32 */
    public static final int fileSizeHigh = 28;
    /** u32 */
    public static final int fileSizeLow = 32;
    /** u32 */
    public static final int lastWriteTimeLow = 36;
    /** u32 */
    public static final int lastWriteTimeHigh = 40;
    /** u16[4096] */
    public static final int path = 44;
}
