// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ADPCMREG
 */
public final class ADPCMREG {

    private ADPCMREG() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int ctrl1 = 0;
    /** u8 */
    public static final int ctrl2 = 1;
    /** u8[2] */
    public static final int start = 2;
    /** u8[2] */
    public static final int stop = 4;
    /** u8 */
    public static final int reg06 = 6;
    /** u8 */
    public static final int reg07 = 7;
    /** u8 */
    public static final int data = 8;
    /** u8[2] */
    public static final int delta = 9;
    /** u8 */
    public static final int level = 11;
    /** u8[2] */
    public static final int limit = 12;
    /** u8 */
    public static final int reg0e = 14;
    /** u8 */
    public static final int reg0f = 15;
    /** u8 */
    public static final int flag = 16;
    /** u8 */
    public static final int reg11 = 17;
    /** u8 */
    public static final int reg12 = 18;
    /** u8 */
    public static final int reg13 = 19;
}
