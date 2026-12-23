// ported from np2kai: sound/mamebsd/ymfm_opl.cpp

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct opl_registers_base_4
 */
public final class opl_registers_base_4 {

    private opl_registers_base_4() {}

    public static final int SIZEOF = 16908;

    /** u16 */
    public static final int m_lfo_am_counter = 0;
    /** u16 */
    public static final int m_lfo_pm_counter = 2;
    /** u32 */
    public static final int m_noise_lfsr = 4;
    /** u8 */
    public static final int m_lfo_am = 8;
    /** u8[512] */
    public static final int m_regdata = 9;
    /** u16[1024][8] */
    public static final int m_waveform = 522;
}
