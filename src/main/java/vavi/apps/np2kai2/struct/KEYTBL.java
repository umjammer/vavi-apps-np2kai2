// ported from np2kai: generic/softkbd3.res

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct KEYTBL
 */
public final class KEYTBL {

    private KEYTBL() {}

    public static final int SIZEOF = 54;

    /** struct FULLKEY[4] */
    public static final int fk = 0;
    /** u8[5] */
    public static final int cur0 = 24;
    /** u8[5] */
    public static final int cur1 = 29;
    /** u8[20] */
    public static final int ten = 34;
}
