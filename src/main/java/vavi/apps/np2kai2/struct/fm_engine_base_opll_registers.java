// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fm_engine_base_opll_registers
 */
public final class fm_engine_base_opll_registers {

    private fm_engine_base_opll_registers() {}

    public static final int SIZEOF = 4564;

    /** struct ymfm_interface* */
    public static final int m_intf = 4;
    /** u32 */
    public static final int m_env_counter = 8;
    /** u8 */
    public static final int m_status = 12;
    /** u8 */
    public static final int m_clock_prescale = 13;
    /** u8 */
    public static final int m_irq_mask = 14;
    /** u8 */
    public static final int m_irq_state = 15;
    /** u8[2] */
    public static final int m_timer_running = 16;
    /** u8 */
    public static final int m_total_clocks = 18;
    /** u32 */
    public static final int m_active_channels = 20;
    /** u32 */
    public static final int m_modified_channels = 24;
    /** u32 */
    public static final int m_prepare_count = 28;
    /** struct opll_registers */
    public static final int m_regs = 32;
    /** struct unique_ptr<fm_channel<opll_registers>>[9] */
    public static final int m_channel = 4456;
    /** struct unique_ptr<fm_operator<opll_registers>>[18] */
    public static final int m_operator = 4492;
}
