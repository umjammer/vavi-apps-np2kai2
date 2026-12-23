// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_MouseMotionEvent
 */
public final class SDL_MouseMotionEvent {

    private SDL_MouseMotionEvent() {}

    public static final int SIZEOF = 36;

    /** u32 */
    public static final int type = 0;
    /** u32 */
    public static final int timestamp = 4;
    /** u32 */
    public static final int windowID = 8;
    /** u32 */
    public static final int which = 12;
    /** u32 */
    public static final int state = 16;
    /** s32 */
    public static final int x = 20;
    /** s32 */
    public static final int y = 24;
    /** s32 */
    public static final int xrel = 28;
    /** s32 */
    public static final int yrel = 32;
}
