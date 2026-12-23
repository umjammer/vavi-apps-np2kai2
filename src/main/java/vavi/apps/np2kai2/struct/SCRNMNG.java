// ported from np2kai: sdl/scrnmng.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SCRNMNG
 */
public final class SCRNMNG {

    private SCRNMNG() {}

    public static final int SIZEOF = 32;

    /** bool */
    public static final int enable = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int bpp = 12;
    /** s32 */
    public static final int flag = 16;
    /** struct SDL_Surface* */
    public static final int pc98surf = 20;
    /** struct SDL_Surface* */
    public static final int dispsurf = 24;
    /** struct _VRAMHDL* */
    public static final int vram = 28;
}
