// ported from np2kai: sound/mamebsd/ymfm_fm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fm_channel_opll_registers
 */
public final class fm_channel_opll_registers {

    private fm_channel_opll_registers() {}

    public static final int SIZEOF = 36;

    /** u32 */
    public static final int m_choffs = 0;
    /** s16[2] */
    public static final int m_feedback = 4;
    /** s16 */
    public static final int m_feedback_in = 8;
    /** struct array<fm_operator<opll_registers>*,4> */
    public static final int m_op = 12;
    /** struct opll_registers* */
    public static final int m_regs = 28;
    /** struct fm_engine_base<opll_registers>* */
    public static final int m_owner = 32;
}
