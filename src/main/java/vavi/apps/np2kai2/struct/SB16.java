// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SB16
 */
public final class SB16 {

    private SB16() {}

    public static final int SIZEOF = 4680;

    /** u8 */
    public static final int dmairq = 0;
    /** u8 */
    public static final int dmachnum = 1;
    /** u16 */
    public static final int base = 2;
    /** u8 */
    public static final int mixsel = 4;
    /** u8[256] */
    public static final int mixreg = 5;
    /** u32[256] */
    public static final int mixregexp = 264;
    /** struct DSP_INFO */
    public static final int dsp_info = 1288;
}
