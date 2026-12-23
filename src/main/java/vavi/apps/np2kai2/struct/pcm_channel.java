// ported from np2kai: sound/mamebsd/ymfm_pcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct pcm_channel
 */
public final class pcm_channel {

    private pcm_channel() {}

    public static final int SIZEOF = 84;

    /** u32 */
    public static final int m_choffs = 0;
    /** u32 */
    public static final int m_baseaddr = 4;
    /** u32 */
    public static final int m_endpos = 8;
    /** u32 */
    public static final int m_looppos = 12;
    /** u32 */
    public static final int m_curpos = 16;
    /** u32 */
    public static final int m_nextpos = 20;
    /** u32 */
    public static final int m_lfo_counter = 24;
    /** u32 */
    public static final int m_eg_state = 28;
    /** u16 */
    public static final int m_env_attenuation = 32;
    /** u32 */
    public static final int m_total_level = 36;
    /** u8 */
    public static final int m_format = 40;
    /** u8 */
    public static final int m_key_state = 41;
    /** struct pcm_cache */
    public static final int m_cache = 44;
    /** struct pcm_registers* */
    public static final int m_regs = 76;
    /** struct pcm_engine* */
    public static final int m_owner = 80;
}
