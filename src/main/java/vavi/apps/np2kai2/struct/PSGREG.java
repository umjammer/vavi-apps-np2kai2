// ported from np2kai: sound/psggen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSGREG
 */
public final class PSGREG {

    private PSGREG() {}

    public static final int SIZEOF = 16;

    /** u8[2][3] */
    public static final int tune = 0;
    /** u8 */
    public static final int noise = 6;
    /** u8 */
    public static final int mixer = 7;
    /** u8[3] */
    public static final int vol = 8;
    /** u8[2] */
    public static final int envtime = 11;
    /** u8 */
    public static final int env = 13;
    /** u8 */
    public static final int io1 = 14;
    /** u8 */
    public static final int io2 = 15;
}
