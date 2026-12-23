// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_Keysym
 */
public final class SDL_Keysym {

    private SDL_Keysym() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int scancode = 0;
    /** s32 */
    public static final int sym = 4;
    /** u16 */
    public static final int mod = 8;
    /** u32 */
    public static final int unused = 12;
}
