// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_KeyboardEvent
 */
public final class SDL_KeyboardEvent {

    private SDL_KeyboardEvent() {}

    public static final int SIZEOF = 32;

    /** u32 */
    public static final int type = 0;
    /** u32 */
    public static final int timestamp = 4;
    /** u32 */
    public static final int windowID = 8;
    /** u8 */
    public static final int state = 12;
    /** u8 */
    public static final int repeat = 13;
    /** u8 */
    public static final int padding2 = 14;
    /** u8 */
    public static final int padding3 = 15;
    /** struct SDL_Keysym */
    public static final int keysym = 16;
}
