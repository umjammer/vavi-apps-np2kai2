// ported from np2kai: cbus/board14.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MUSICGEN_OLD
 */
public final class MUSICGEN_OLD {

    private MUSICGEN_OLD() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int porta = 0;
    /** u8 */
    public static final int portb = 1;
    /** u8 */
    public static final int portc = 2;
    /** u8 */
    public static final int mask = 3;
    /** u8[8] */
    public static final int key = 4;
    /** s32 */
    public static final int sync = 12;
    /** s32 */
    public static final int ch = 16;
}
