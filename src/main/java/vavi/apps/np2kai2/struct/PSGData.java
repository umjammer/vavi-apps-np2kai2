// ported from np2kai: sound/fmgen/fmgen_psg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSGData
 */
public final class PSGData {

    private PSGData() {}

    public static final int SIZEOF = 88;

    /** u8[16] */
    public static final int reg = 0;
    /** u32[3] */
    public static final int olevel = 16;
    /** u32[3] */
    public static final int scount = 28;
    /** u32[3] */
    public static final int speriod = 40;
    /** u32 */
    public static final int ecount = 52;
    /** u32 */
    public static final int eperiod = 56;
    /** u32 */
    public static final int ncount = 60;
    /** u32 */
    public static final int nperiod = 64;
    /** u32 */
    public static final int tperiodbase = 68;
    /** u32 */
    public static final int eperiodbase = 72;
    /** u32 */
    public static final int nperiodbase = 76;
    /** s32 */
    public static final int volume = 80;
    /** s32 */
    public static final int mask = 84;
}
