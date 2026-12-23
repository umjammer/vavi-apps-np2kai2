// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNBaseData
 */
public final class OPNBaseData {

    private OPNBaseData() {}

    public static final int SIZEOF = 412;

    /** struct TimerData */
    public static final int timer = 0;
    /** s32 */
    public static final int fmvolume = 24;
    /** u32 */
    public static final int clock = 28;
    /** u32 */
    public static final int rate = 32;
    /** u32 */
    public static final int psgrate = 36;
    /** u32 */
    public static final int status = 40;
    /** u8 */
    public static final int prescale = 44;
    /** struct ChipData */
    public static final int chip = 48;
    /** struct PSGData */
    public static final int psg = 324;
}
