// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FP_REG
 */
public final class FP_REG {

    private FP_REG() {}

    public static final int SIZEOF = 16;

    /** struct sw_extFloat80_t */
    public static final int d = 0;
    /** f64 */
    public static final int d64 = 0;
    /** struct  */
    public static final int l = 0;
    /** struct  */
    public static final int ul = 0;
    /** s64 */
    public static final int ll = 0;
    /** u8[10] */
    public static final int b = 0;
}
