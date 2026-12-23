// ported from np2kai: sound/vermouth/midvoice.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VOICE
 */
public final class _VOICE {

    private _VOICE() {}

    public static final int SIZEOF = 120;

    /** u8 */
    public static final int phase = 0;
    /** u8 */
    public static final int flag = 1;
    /** u8 */
    public static final int note = 2;
    /** u8 */
    public static final int velocity = 3;
    /** struct _CHANNEL* */
    public static final int channel = 4;
    /** s32 */
    public static final int frequency = 8;
    /** f32 */
    public static final int freq = 12;
    /** s32 */
    public static final int panpot = 16;
    /** fn* */
    public static final int mix = 20;
    /** fn* */
    public static final int resamp = 24;
    /** struct _INSTLAYER* */
    public static final int sample = 28;
    /** s32 */
    public static final int samppos = 32;
    /** s32 */
    public static final int sampstep = 36;
    /** s32 */
    public static final int envvol = 40;
    /** s32 */
    public static final int envterm = 44;
    /** s32 */
    public static final int envstep = 48;
    /** s32 */
    public static final int envleft = 52;
    /** s32 */
    public static final int envright = 56;
    /** s32 */
    public static final int envphase = 60;
    /** s32 */
    public static final int envcount = 64;
    /** s32 */
    public static final int volleft = 68;
    /** s32 */
    public static final int volright = 72;
    /** struct VOICETRE */
    public static final int tremolo = 76;
    /** f32 */
    public static final int freqnow = 96;
    /** struct VOICEVIB */
    public static final int vibrate = 100;
}
