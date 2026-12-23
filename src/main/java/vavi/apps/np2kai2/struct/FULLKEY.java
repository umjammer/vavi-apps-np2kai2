// ported from np2kai: generic/softkbd3.res

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FULLKEY
 */
public final class FULLKEY {

    private FULLKEY() {}

    public static final int SIZEOF = 6;

    /** u8 */
    public static final int left = 0;
    /** u8 */
    public static final int keys = 1;
    /** u8 */
    public static final int left1 = 2;
    /** u8 */
    public static final int left2 = 3;
    /** u8 */
    public static final int base = 4;
    /** u8 */
    public static final int right = 5;
}
