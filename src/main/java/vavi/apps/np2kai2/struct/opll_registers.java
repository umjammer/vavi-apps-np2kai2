// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct opll_registers
 */
public final class opll_registers {

    private opll_registers() {}

    public static final int SIZEOF = 4424;

    /** u16 */
    public static final int m_lfo_am_counter = 0;
    /** u16 */
    public static final int m_lfo_pm_counter = 2;
    /** u32 */
    public static final int m_noise_lfsr = 4;
    /** u8 */
    public static final int m_lfo_am = 8;
    /** u8*[9] */
    public static final int m_chinst = 12;
    /** u8*[18] */
    public static final int m_opinst = 48;
    /** u8[64] */
    public static final int m_regdata = 120;
    /** u8[144] */
    public static final int m_instdata = 184;
    /** u16[1024][2] */
    public static final int m_waveform = 328;
}
