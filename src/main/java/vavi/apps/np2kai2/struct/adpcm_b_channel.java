// ported from np2kai: sound/mamebsd/ymfm_adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct adpcm_b_channel
 */
public final class adpcm_b_channel {

    private adpcm_b_channel() {}

    public static final int SIZEOF = 48;

    /** u32 */
    public static final int m_address_shift = 0;
    /** u32 */
    public static final int m_status = 4;
    /** u32 */
    public static final int m_curnibble = 8;
    /** u32 */
    public static final int m_curbyte = 12;
    /** u32 */
    public static final int m_dummy_read = 16;
    /** u32 */
    public static final int m_position = 20;
    /** u32 */
    public static final int m_curaddress = 24;
    /** s32 */
    public static final int m_accumulator = 28;
    /** s32 */
    public static final int m_prev_accum = 32;
    /** s32 */
    public static final int m_adpcm_step = 36;
    /** struct adpcm_b_registers* */
    public static final int m_regs = 40;
    /** struct adpcm_b_engine* */
    public static final int m_owner = 44;
}
