// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNBase
 */
public final class OPNBase {

    private OPNBase() {}

    public static final int SIZEOF = 424;

    /** s32 */
    public static final int fmvolume = 28;
    /** u32 */
    public static final int clock = 32;
    /** u32 */
    public static final int rate = 36;
    /** u32 */
    public static final int psgrate = 40;
    /** u32 */
    public static final int status = 44;
    /** struct Channel4* */
    public static final int csmch = 48;
    /** u8 */
    public static final int prescale = 52;
    /** struct Chip */
    public static final int chip = 56;
    /** struct PSG */
    public static final int psg = 332;
}
