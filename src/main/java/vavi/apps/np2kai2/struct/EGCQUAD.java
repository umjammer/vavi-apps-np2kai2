// ported from np2kai: io/egc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct EGCQUAD
 */
public final class EGCQUAD {

    private EGCQUAD() {}

    public static final int SIZEOF = 8;

    /** u8[2][4] */
    public static final int _b = 0;
    /** u16[4] */
    public static final int w = 0;
    /** u32[2] */
    public static final int d = 0;
    /** u64 */
    public static final int q = 0;
}
