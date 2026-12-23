// ported from np2kai: common/resize.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _RSZEX
 */
public final class _RSZEX {

    private _RSZEX() {}

    public static final int SIZEOF = 32;

    /** fn* */
    public static final int func = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int orgx = 12;
    /** s32 */
    public static final int orgy = 16;
    /** u32* */
    public static final int h = 20;
    /** u32* */
    public static final int buf = 24;
    /** u32 */
    public static final int bufsize = 28;
}
