// ported from np2kai: sdl/scrnmng.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SCRNSURF
 */
public final class SCRNSURF {

    private SCRNSURF() {}

    public static final int SIZEOF = 28;

    /** u8* */
    public static final int ptr = 0;
    /** s32 */
    public static final int xalign = 4;
    /** s32 */
    public static final int yalign = 8;
    /** s32 */
    public static final int width = 12;
    /** s32 */
    public static final int height = 16;
    /** u32 */
    public static final int bpp = 20;
    /** s32 */
    public static final int extend = 24;
}
