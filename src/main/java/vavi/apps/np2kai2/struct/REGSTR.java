// ported from np2kai: generic/unasmstr.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct REGSTR
 */
public final class REGSTR {

    private REGSTR() {}

    public static final int SIZEOF = 3279;

    /** s8[5][8][11] */
    public static final int reg = 0;
    /** s8[8][8] */
    public static final int lea = 440;
    /** s8[12][4] */
    public static final int ptr = 504;
    /** s8[9][303] */
    public static final int ope = 552;
}
