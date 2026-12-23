// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_PixelFormat
 */
public final class SDL_PixelFormat {

    private SDL_PixelFormat() {}

    public static final int SIZEOF = 44;

    /** u32 */
    public static final int format = 0;
    /** struct SDL_Palette* */
    public static final int palette = 4;
    /** u8 */
    public static final int BitsPerPixel = 8;
    /** u8 */
    public static final int BytesPerPixel = 9;
    /** u8[2] */
    public static final int padding = 10;
    /** u32 */
    public static final int Rmask = 12;
    /** u32 */
    public static final int Gmask = 16;
    /** u32 */
    public static final int Bmask = 20;
    /** u32 */
    public static final int Amask = 24;
    /** u8 */
    public static final int Rloss = 28;
    /** u8 */
    public static final int Gloss = 29;
    /** u8 */
    public static final int Bloss = 30;
    /** u8 */
    public static final int Aloss = 31;
    /** u8 */
    public static final int Rshift = 32;
    /** u8 */
    public static final int Gshift = 33;
    /** u8 */
    public static final int Bshift = 34;
    /** u8 */
    public static final int Ashift = 35;
    /** s32 */
    public static final int refcount = 36;
    /** struct SDL_PixelFormat* */
    public static final int next = 40;
}
