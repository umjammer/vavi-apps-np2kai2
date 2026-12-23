// ported from np2kai: sound/vermouth/midinst.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _INSTLAYER
 */
public final class _INSTLAYER {

    private _INSTLAYER() {}

    public static final int SIZEOF = 104;

    /** s16* */
    public static final int data = 0;
    /** s32 */
    public static final int loopstart = 4;
    /** s32 */
    public static final int loopend = 8;
    /** s32 */
    public static final int datasize = 12;
    /** s32 */
    public static final int samprate = 16;
    /** s32 */
    public static final int freqlow = 20;
    /** s32 */
    public static final int freqhigh = 24;
    /** s32 */
    public static final int freqroot = 28;
    /** s32[6] */
    public static final int envratetbl = 32;
    /** s32[6] */
    public static final int envpostbl = 56;
    /** s32 */
    public static final int volume = 80;
    /** s32 */
    public static final int tremolo_sweep = 84;
    /** s32 */
    public static final int tremolo_step = 88;
    /** s32 */
    public static final int vibrate_sweep = 92;
    /** s32 */
    public static final int vibrate_rate = 96;
    /** u8 */
    public static final int tremolo_depth = 100;
    /** u8 */
    public static final int vibrate_depth = 101;
    /** u8 */
    public static final int mode = 102;
    /** u8 */
    public static final int panpot = 103;
}
