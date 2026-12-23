// ported from np2kai: keystat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct KEYSTAT
 */
public final class KEYSTAT {

    private KEYSTAT() {}

    public static final int SIZEOF = 135;

    /** u8[128] */
    public static final int ref = 0;
    /** u8 */
    public static final int extkey = 128;
    /** u8 */
    public static final int mouselast = 129;
    /** u8 */
    public static final int padding = 130;
    /** u8 */
    public static final int d_up = 131;
    /** u8 */
    public static final int d_dn = 132;
    /** u8 */
    public static final int d_lt = 133;
    /** u8 */
    public static final int d_rt = 134;
}
