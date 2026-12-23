// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ymf278b
 */
public final class ymf278b {

    private ymf278b() {}

    public static final int SIZEOF = 17544;

    /** u16 */
    public static final int m_address = 0;
    /** u32 */
    public static final int m_fm_pos = 4;
    /** u32 */
    public static final int m_load_remaining = 8;
    /** bool */
    public static final int m_next_status_id = 12;
    /** struct fm_engine_base<opl_registers_base<4>> */
    public static final int m_fm = 16;
    /** struct pcm_engine */
    public static final int m_pcm = 17172;
}
