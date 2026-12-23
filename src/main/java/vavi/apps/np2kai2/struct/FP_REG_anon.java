// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FP_REG_anon
 */
public final class FP_REG_anon {

    private FP_REG_anon() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int lower = 0;
    /** u32 */
    public static final int upper = 4;
    /** s16 */
    public static final int ext = 8;
}
