// ported from np2kai: sdl/np2.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2OSCFG
 */
public final class NP2OSCFG {

    private NP2OSCFG() {}

    public static final int SIZEOF = 106964;

    /** u8 */
    public static final int NOWAIT = 0;
    /** u8 */
    public static final int DRAW_SKIP = 1;
    /** u8 */
    public static final int KEYBOARD = 2;
    /** u8 */
    public static final int JOYPAD1 = 3;
    /** u8 */
    public static final int JOYPAD2 = 4;
    /** u8[4] */
    public static final int JOY1BTN = 5;
    /** u8[2][2] */
    public static final int JOYAXISMAP = 9;
    /** u8[4][2] */
    public static final int JOYBTNMAP = 13;
    /** s8[4096][2] */
    public static final int JOYDEV = 21;
    /** u8 */
    public static final int resume = 8213;
    /** u8 */
    public static final int jastsnd = 8214;
    /** u8 */
    public static final int I286SAVE = 8215;
    /** u8 */
    public static final int xrollkey = 8216;
    /** u8 */
    public static final int snddrv = 8217;
    /** s8[4096][2] */
    public static final int MIDIDEV = 8218;
    /** s8[4096][2] */
    public static final int MIDIDEVA = 16410;
    /** s8[4096][2] */
    public static final int MIDIDEVB = 24602;
    /** u32 */
    public static final int MIDIWAIT = 32796;
    /** struct COMCFG */
    public static final int mpu = 32800;
    /** struct COMCFG */
    public static final int smpuA = 45160;
    /** struct COMCFG */
    public static final int smpuB = 57520;
    /** struct COMCFG[3] */
    public static final int com = 69880;
    /** u8 */
    public static final int readonly = 106960;
}
