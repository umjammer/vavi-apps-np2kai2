// ported from np2kai: lio/gline.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct LINEPT
 */
public final class LINEPT {

    private LINEPT() {}

    public static final int SIZEOF = 20;

    /** s32 */
    public static final int x1 = 0;
    /** s32 */
    public static final int y1 = 4;
    /** s32 */
    public static final int x2 = 8;
    /** s32 */
    public static final int y2 = 12;
    /** u8 */
    public static final int pal = 16;
}
