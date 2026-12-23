// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fm_engine_base_opl_registers_base_3
 */
public final class fm_engine_base_opl_registers_base_3 {

    private fm_engine_base_opl_registers_base_3() {}

    public static final int SIZEOF = 17156;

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
    /** struct opl_registers_base<3> */
    public static final int m_regs = 32;
    /** struct unique_ptr<fm_channel<opl_registers_base<3>>>[18] */
    public static final int m_channel = 16940;
    /** struct unique_ptr<fm_operator<opl_registers_base<3>>>[36] */
    public static final int m_operator = 17012;
}
