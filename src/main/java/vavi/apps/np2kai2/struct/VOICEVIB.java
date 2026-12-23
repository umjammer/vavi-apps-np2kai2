// ported from np2kai: sound/vermouth/midvoice.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VOICEVIB
 */
public final class VOICEVIB {

    private VOICEVIB() {}

    public static final int SIZEOF = 20;

    /** s32 */
    public static final int sweepstep = 0;
    /** s32 */
    public static final int sweepcount = 4;
    /** s32 */
    public static final int phase = 8;
    /** s32 */
    public static final int rate = 12;
    /** s32 */
    public static final int count = 16;
}
