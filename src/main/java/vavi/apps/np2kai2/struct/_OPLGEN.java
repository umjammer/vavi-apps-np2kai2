// ported from np2kai: sound/oplgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _OPLGEN
 */
public final class _OPLGEN {

    private _OPLGEN() {}

    public static final int SIZEOF = 1504;

    /** u32 */
    public static final int playing = 0;
    /** u8 */
    public static final int rhythm = 4;
    /** s32 */
    public static final int feedback2 = 8;
    /** s32 */
    public static final int outdc = 12;
    /** s32 */
    public static final int calcremain = 16;
    /** u32 */
    public static final int noise = 20;
    /** s32 */
    public static final int calc1024 = 24;
    /** struct OPLCH[9] */
    public static final int oplch = 28;
}
