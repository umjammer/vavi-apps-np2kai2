// ported from np2kai: i386c/ia32/instructions/sse/sse.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SSEREG
 */
public final class SSEREG {

    private SSEREG() {}

    public static final int SIZEOF = 16;

    /** u8[16] */
    public static final int b = 0;
    /** u16[8] */
    public static final int w = 0;
    /** u32[4] */
    public static final int d = 0;
    /** u64[2] */
    public static final int q = 0;
    /** f32[4] */
    public static final int f32 = 0;
    /** f64[2] */
    public static final int f64 = 0;
}
