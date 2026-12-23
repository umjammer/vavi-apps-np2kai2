// ported from np2kai: sound/mamebsd/ymfm_adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct adpcm_a_channel
 */
public final class adpcm_a_channel {

    private adpcm_a_channel() {}

    public static final int SIZEOF = 40;

    /** u32 */
    public static final int m_choffs = 0;
    /** u32 */
    public static final int m_address_shift = 4;
    /** u32 */
    public static final int m_playing = 8;
    /** u32 */
    public static final int m_curnibble = 12;
    /** u32 */
    public static final int m_curbyte = 16;
    /** u32 */
    public static final int m_curaddress = 20;
    /** s32 */
    public static final int m_accumulator = 24;
    /** s32 */
    public static final int m_step_index = 28;
    /** struct adpcm_a_registers* */
    public static final int m_regs = 32;
    /** struct adpcm_a_engine* */
    public static final int m_owner = 36;
}
