// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_AudioSpec
 */
public final class SDL_AudioSpec {

    private SDL_AudioSpec() {}

    public static final int SIZEOF = 24;

    /** s32 */
    public static final int freq = 0;
    /** u16 */
    public static final int format = 4;
    /** u8 */
    public static final int channels = 6;
    /** u8 */
    public static final int silence = 7;
    /** u16 */
    public static final int samples = 8;
    /** u16 */
    public static final int padding = 10;
    /** u32 */
    public static final int size = 12;
    /** fn* */
    public static final int callback = 16;
    /** void* */
    public static final int userdata = 20;
}
