// ported from np2kai: sdl/soundmng.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct pcm_channel_t
 */
public final class pcm_channel_t {

    private pcm_channel_t() {}

    public static final int SIZEOF = 12;

    /** void* */
    public static final int cookie = 0;
    /** s8* */
    public static final int path = 4;
    /** s32 */
    public static final int volume = 8;
}
