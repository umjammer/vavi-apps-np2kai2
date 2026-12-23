// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_Surface
 */
public final class SDL_Surface {

    private SDL_Surface() {}

    public static final int SIZEOF = 60;

    /** u32 */
    public static final int flags = 0;
    /** struct SDL_PixelFormat* */
    public static final int format = 4;
    /** s32 */
    public static final int w = 8;
    /** s32 */
    public static final int h = 12;
    /** s32 */
    public static final int pitch = 16;
    /** void* */
    public static final int pixels = 20;
    /** void* */
    public static final int userdata = 24;
    /** s32 */
    public static final int locked = 28;
    /** void* */
    public static final int list_blitmap = 32;
    /** struct SDL_Rect */
    public static final int clip_rect = 36;
    /** struct SDL_BlitMap* */
    public static final int map = 52;
    /** s32 */
    public static final int refcount = 56;
}
