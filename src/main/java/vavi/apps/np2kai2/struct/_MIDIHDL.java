// ported from np2kai: sound/vermouth/midiout.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MIDIHDL
 */
public final class _MIDIHDL {

    private _MIDIHDL() {}

    public static final int SIZEOF = 3624;

    /** u32 */
    public static final int samprate = 0;
    /** u32 */
    public static final int worksize = 4;
    /** s32 */
    public static final int level = 8;
    /** u8 */
    public static final int status = 12;
    /** s8 */
    public static final int gain = 13;
    /** u8 */
    public static final int master = 14;
    /** u8 */
    public static final int moduleid = 15;
    /** struct _MIDIMOD* */
    public static final int module = 16;
    /** struct _INSTRUMENT**[2] */
    public static final int bank0 = 20;
    /** s32* */
    public static final int sampbuf = 28;
    /** s16* */
    public static final int resampbuf = 32;
    /** struct _MIDIHDL* */
    public static final int portb = 36;
    /** struct _CHANNEL[16] */
    public static final int channel = 40;
    /** struct _VOICE[24] */
    public static final int voice = 744;
}
