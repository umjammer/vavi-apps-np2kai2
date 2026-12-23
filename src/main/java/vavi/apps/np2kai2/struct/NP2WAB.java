// ported from np2kai: wab/wab.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2WAB
 */
public final class NP2WAB {

    private NP2WAB() {}

    public static final int SIZEOF = 44;

    /** u8 */
    public static final int relay = 0;
    /** u8 */
    public static final int paletteChanged = 1;
    /** s32 */
    public static final int realWidth = 4;
    /** s32 */
    public static final int realHeight = 8;
    /** s32 */
    public static final int wndWidth = 12;
    /** s32 */
    public static final int wndHeight = 16;
    /** s32 */
    public static final int fps = 20;
    /** s32 */
    public static final int lastWidth = 24;
    /** s32 */
    public static final int lastHeight = 28;
    /** s32 */
    public static final int relaystateint = 32;
    /** s32 */
    public static final int relaystateext = 36;
    /** s32 */
    public static final int vramoffs = 40;
}
