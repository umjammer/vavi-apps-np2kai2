// ported from np2kai: common/rect.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct RECT_T
 */
public final class RECT_T {

    private RECT_T() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int left = 0;
    /** s32 */
    public static final int top = 4;
    /** s32 */
    public static final int right = 8;
    /** s32 */
    public static final int bottom = 12;
}
