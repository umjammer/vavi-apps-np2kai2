// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_MouseButtonEvent
 */
public final class SDL_MouseButtonEvent {

    private SDL_MouseButtonEvent() {}

    public static final int SIZEOF = 28;

    /** u32 */
    public static final int type = 0;
    /** u32 */
    public static final int timestamp = 4;
    /** u32 */
    public static final int windowID = 8;
    /** u32 */
    public static final int which = 12;
    /** u8 */
    public static final int button = 16;
    /** u8 */
    public static final int state = 17;
    /** u8 */
    public static final int clicks = 18;
    /** u8 */
    public static final int padding1 = 19;
    /** s32 */
    public static final int x = 20;
    /** s32 */
    public static final int y = 24;
}
