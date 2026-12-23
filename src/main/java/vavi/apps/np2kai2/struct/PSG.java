// ported from np2kai: sound/fmgen/fmgen_psg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSG
 */
public final class PSG {

    private PSG() {}

    public static final int SIZEOF = 92;

    /** u8[16] */
    public static final int reg = 0;
    /** u32* */
    public static final int envelop = 16;
    /** u32[3] */
    public static final int olevel = 20;
    /** u32[3] */
    public static final int scount = 32;
    /** u32[3] */
    public static final int speriod = 44;
    /** u32 */
    public static final int ecount = 56;
    /** u32 */
    public static final int eperiod = 60;
    /** u32 */
    public static final int ncount = 64;
    /** u32 */
    public static final int nperiod = 68;
    /** u32 */
    public static final int tperiodbase = 72;
    /** u32 */
    public static final int eperiodbase = 76;
    /** u32 */
    public static final int nperiodbase = 80;
    /** s32 */
    public static final int volume = 84;
    /** s32 */
    public static final int mask = 88;
}
