// ported from np2kai: sdl/dosio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DOSDATE
 */
public final class DOSDATE {

    private DOSDATE() {}

    public static final int SIZEOF = 4;

    /** u16 */
    public static final int year = 0;
    /** u8 */
    public static final int month = 2;
    /** u8 */
    public static final int day = 3;
}
