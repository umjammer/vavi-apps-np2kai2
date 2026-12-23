// ported from np2kai: cxx/termios.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct termios
 */
public final class termios {

    private termios() {}

    public static final int SIZEOF = 44;

    /** u32 */
    public static final int c_iflag = 0;
    /** u32 */
    public static final int c_oflag = 4;
    /** u32 */
    public static final int c_cflag = 8;
    /** u32 */
    public static final int c_lflag = 12;
    /** u8[20] */
    public static final int c_cc = 16;
    /** u32 */
    public static final int c_ispeed = 36;
    /** u32 */
    public static final int c_ospeed = 40;
}
