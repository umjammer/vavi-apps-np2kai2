// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct XMM_REG
 */
public final class XMM_REG {

    private XMM_REG() {}

    public static final int SIZEOF = 16;

    /** f32[4] */
    public static final int f = 0;
    /** f64[2] */
    public static final int d = 0;
    /** u8[16] */
    public static final int ul8 = 0;
    /** u16[8] */
    public static final int ul16 = 0;
    /** u32[4] */
    public static final int ul32 = 0;
    /** u64[2] */
    public static final int ul64 = 0;
}
