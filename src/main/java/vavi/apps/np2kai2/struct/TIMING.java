// ported from np2kai: timing.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TIMING
 */
public final class TIMING {

    private TIMING() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int tick = 0;
    /** u32 */
    public static final int msstep = 4;
    /** u32 */
    public static final int cnt = 8;
    /** u32 */
    public static final int fraction = 12;
}
