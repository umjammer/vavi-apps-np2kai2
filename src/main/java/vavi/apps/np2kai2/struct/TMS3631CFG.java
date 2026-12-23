// ported from np2kai: sound/tms3631.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TMS3631CFG
 */
public final class TMS3631CFG {

    private TMS3631CFG() {}

    public static final int SIZEOF = 328;

    /** s32 */
    public static final int left = 0;
    /** s32 */
    public static final int right = 4;
    /** s32[16] */
    public static final int feet = 8;
    /** u32[64] */
    public static final int freqtbl = 72;
}
