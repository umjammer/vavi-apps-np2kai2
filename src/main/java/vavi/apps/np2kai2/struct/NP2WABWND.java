// ported from np2kai: wab/wab.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2WABWND
 */
public final class NP2WABWND {

    private NP2WABWND() {}

    public static final int SIZEOF = 24;

    /** s32 */
    public static final int multiwindow = 0;
    /** s32 */
    public static final int ready = 4;
    /** u32* */
    public static final int pBuffer = 8;
    /** fn* */
    public static final int drawframe = 12;
    /** s32 */
    public static final int curWidth = 16;
    /** s32 */
    public static final int curHeight = 20;
}
