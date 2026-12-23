// ported from np2kai: sound/vermouth/midvoice.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CHANNEL
 */
public final class _CHANNEL {

    private _CHANNEL() {}

    public static final int SIZEOF = 44;

    /** u32 */
    public static final int flag = 0;
    /** s32 */
    public static final int level = 4;
    /** s32 */
    public static final int pitchbend = 8;
    /** s32 */
    public static final int pitchsens = 12;
    /** f32 */
    public static final int pitchfactor = 16;
    /** struct _INSTRUMENT* */
    public static final int inst = 20;
    /** struct _INSTRUMENT** */
    public static final int rhythm = 24;
    /** u8 */
    public static final int bank = 28;
    /** u8 */
    public static final int program = 29;
    /** u8 */
    public static final int volume = 30;
    /** u8 */
    public static final int expression = 31;
    /** u8 */
    public static final int panpot = 32;
    /** u8 */
    public static final int rpn_l = 33;
    /** u8 */
    public static final int rpn_m = 34;
    /** u8 */
    public static final int keyshift = 35;
    /** u8[2] */
    public static final int noterange = 36;
    /** u8[4] */
    public static final int gsrx = 38;
}
