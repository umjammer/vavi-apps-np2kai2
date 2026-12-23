// ported from np2kai: sdl/scrnmng.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DRAWRECT
 */
public final class DRAWRECT {

    private DRAWRECT() {}

    public static final int SIZEOF = 24;

    /** s32 */
    public static final int xalign = 0;
    /** s32 */
    public static final int yalign = 4;
    /** s32 */
    public static final int width = 8;
    /** s32 */
    public static final int height = 12;
    /** s32 */
    public static final int srcpos = 16;
    /** s32 */
    public static final int dstpos = 20;
}
