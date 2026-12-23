// ported from np2kai: sound/soundrom.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SOUNDBIOS_CHANNEL
 */
public final class SOUNDBIOS_CHANNEL {

    private SOUNDBIOS_CHANNEL() {}

    public static final int SIZEOF = 156;

    /** u16 */
    public static final int seg = 0;
    /** u16 */
    public static final int start = 2;
    /** u16 */
    public static final int capacity = 4;
    /** u16 */
    public static final int ptr = 6;
    /** u16 */
    public static final int remain = 8;
    /** u16 */
    public static final int callback_cond = 10;
    /** u16 */
    public static final int callback_off = 12;
    /** u16 */
    public static final int callback_seg = 14;
    /** u8 */
    public static final int key = 16;
    /** u8 */
    public static final int length = 17;
    /** u8 */
    public static final int touch = 18;
    /** u8 */
    public static final int active = 19;
    /** u8[12] */
    public static final int public_reserved = 20;
    /** u16 */
    public static final int wait_ = 32;
    /** u16 */
    public static final int gate = 34;
    /** u16 */
    public static final int base_fnum = 36;
    /** u16 */
    public static final int lfo_phase = 38;
    /** u16 */
    public static final int lfo_delay = 40;
    /** s16 */
    public static final int lfo_sample = 42;
    /** u8 */
    public static final int volume = 44;
    /** u8 */
    public static final int volume_valid = 45;
    /** u8 */
    public static final int block = 46;
    /** u8 */
    public static final int keyon = 47;
    /** u8 */
    public static final int keymask = 48;
    /** u8 */
    public static final int saved_keymask = 49;
    /** u8 */
    public static final int ssg_level = 50;
    /** u8 */
    public static final int lfo = 51;
    /** u8 */
    public static final int callback_pending = 52;
    /** u8 */
    public static final int lfo_sample_valid = 53;
    /** u8[2] */
    public static final int private_reserved = 54;
    /** u16[50] */
    public static final int params = 56;
}
