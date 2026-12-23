// ported from np2kai: io/serial.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _KEYBRD
 */
public final class _KEYBRD {

    private _KEYBRD() {}

    public static final int SIZEOF = 160;

    /** u32 */
    public static final int xferclock = 0;
    /** u8 */
    public static final int data = 4;
    /** u8 */
    public static final int cmd = 5;
    /** u8 */
    public static final int mode = 6;
    /** u8 */
    public static final int status = 7;
    /** u32 */
    public static final int ctrls = 8;
    /** u32 */
    public static final int ctrpos = 12;
    /** u32 */
    public static final int buffers = 16;
    /** u32 */
    public static final int bufpos = 20;
    /** u8[8] */
    public static final int ctr = 24;
    /** u8[128] */
    public static final int buf = 32;
}
