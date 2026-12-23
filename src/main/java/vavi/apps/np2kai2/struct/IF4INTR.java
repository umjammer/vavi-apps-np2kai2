// ported from np2kai: generic/hostdrv.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct IF4INTR
 */
public final class IF4INTR {

    private IF4INTR() {}

    public static final int SIZEOF = 26;

    /** u8[2] */
    public static final int es = 0;
    /** u8[2] */
    public static final int ds = 2;
    /** u8[2] */
    public static final int di = 4;
    /** u8[2] */
    public static final int si = 6;
    /** u8[2] */
    public static final int bp = 8;
    /** u8[2] */
    public static final int sp = 10;
    /** u8[2] */
    public static final int bx = 12;
    /** u8[2] */
    public static final int dx = 14;
    /** u8[2] */
    public static final int cx = 16;
    /** u8[2] */
    public static final int ax = 18;
    /** u8[2] */
    public static final int ip = 20;
    /** u8[2] */
    public static final int cs = 22;
    /** u8[2] */
    public static final int flag = 24;
}
