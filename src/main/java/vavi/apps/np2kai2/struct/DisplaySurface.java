// ported from np2kai: wab/cirrus_vga.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DisplaySurface
 */
public final class DisplaySurface {

    private DisplaySurface() {}

    public static final int SIZEOF = 52;

    /** u8 */
    public static final int flags = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int linesize = 12;
    /** u8* */
    public static final int data = 16;
    /** struct PixelFormat */
    public static final int pf = 20;
}
