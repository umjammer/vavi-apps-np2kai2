// ported from np2kai: common/bmpdata.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BMPINFO
 */
public final class BMPINFO {

    private BMPINFO() {}

    public static final int SIZEOF = 40;

    /** u8[4] */
    public static final int biSize = 0;
    /** u8[4] */
    public static final int biWidth = 4;
    /** u8[4] */
    public static final int biHeight = 8;
    /** u8[2] */
    public static final int biPlanes = 12;
    /** u8[2] */
    public static final int biBitCount = 14;
    /** u8[4] */
    public static final int biCompression = 16;
    /** u8[4] */
    public static final int biSizeImage = 20;
    /** u8[4] */
    public static final int biXPelsPerMeter = 24;
    /** u8[4] */
    public static final int biYPelsPerMeter = 28;
    /** u8[4] */
    public static final int biClrUsed = 32;
    /** u8[4] */
    public static final int biClrImportant = 36;
}
