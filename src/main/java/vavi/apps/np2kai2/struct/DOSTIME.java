// ported from np2kai: sdl/dosio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DOSTIME
 */
public final class DOSTIME {

    private DOSTIME() {}

    public static final int SIZEOF = 3;

    /** u8 */
    public static final int hour = 0;
    /** u8 */
    public static final int minute = 1;
    /** u8 */
    public static final int second = 2;
}
