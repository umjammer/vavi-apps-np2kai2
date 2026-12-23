// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/specialize.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct commonNaN
 */
public final class commonNaN {

    private commonNaN() {}

    public static final int SIZEOF = 24;

    /** bool */
    public static final int sign = 0;
    /** u64 */
    public static final int v0 = 8;
    /** u64 */
    public static final int v64 = 16;
}
