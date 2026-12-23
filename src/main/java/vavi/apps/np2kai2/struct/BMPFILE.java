// ported from np2kai: common/bmpdata.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BMPFILE
 */
public final class BMPFILE {

    private BMPFILE() {}

    public static final int SIZEOF = 14;

    /** u8[2] */
    public static final int bfType = 0;
    /** u8[4] */
    public static final int bfSize = 2;
    /** u8[2] */
    public static final int bfReserved1 = 6;
    /** u8[2] */
    public static final int bfReserved2 = 8;
    /** u8[4] */
    public static final int bfOffBits = 10;
}
