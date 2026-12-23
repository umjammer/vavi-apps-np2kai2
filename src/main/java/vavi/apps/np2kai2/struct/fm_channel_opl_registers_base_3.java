// ported from np2kai: sound/mamebsd/ymfm_fm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fm_channel_opl_registers_base_3
 */
public final class fm_channel_opl_registers_base_3 {

    private fm_channel_opl_registers_base_3() {}

    public static final int SIZEOF = 36;

    /** u32 */
    public static final int m_choffs = 0;
    /** s16[2] */
    public static final int m_feedback = 4;
    /** s16 */
    public static final int m_feedback_in = 8;
    /** struct array<fm_operator<opl_registers_base<3>>*,4> */
    public static final int m_op = 12;
    /** struct opl_registers_base<3>* */
    public static final int m_regs = 28;
    /** struct fm_engine_base<opl_registers_base<3>>* */
    public static final int m_owner = 32;
}
