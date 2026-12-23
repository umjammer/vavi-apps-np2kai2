// ported from np2kai: sdl/mousemng.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MOUSEMNG
 */
public final class MOUSEMNG {

    private MOUSEMNG() {}

    public static final int SIZEOF = 16;

    /** s16 */
    public static final int x = 0;
    /** s16 */
    public static final int y = 2;
    /** u8 */
    public static final int btn = 4;
    /** u32 */
    public static final int flag = 8;
    /** u8 */
    public static final int showcount = 12;
}
