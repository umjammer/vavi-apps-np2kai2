// ported from np2kai: sdl/soundmng.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct sndbuf_t
 */
public final class sndbuf_t {

    private sndbuf_t() {}

    public static final int SIZEOF = 16;

    /** struct sndbuf* */
    public static final int next = 0;
    /** s8* */
    public static final int buf = 4;
    /** u32 */
    public static final int size = 8;
    /** u32 */
    public static final int remain = 12;
}
