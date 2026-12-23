// ported from np2kai: sound/mamebsd/ymfm_fm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct fm_operator_opl_registers_base_4
 */
public final class fm_operator_opl_registers_base_4 {

    private fm_operator_opl_registers_base_4() {}

    public static final int SIZEOF = 68;

    /** u32 */
    public static final int m_choffs = 0;
    /** u32 */
    public static final int m_opoffs = 4;
    /** u32 */
    public static final int m_phase = 8;
    /** u16 */
    public static final int m_env_attenuation = 12;
    /** u32 */
    public static final int m_env_state = 16;
    /** u8 */
    public static final int m_ssg_inverted = 20;
    /** u8 */
    public static final int m_key_state = 21;
    /** u8 */
    public static final int m_keyon_live = 22;
    /** u8 */
    public static final int m_keyon_request = 23;
    /** struct opdata_cache */
    public static final int m_cache = 24;
    /** struct opl_registers_base<4>* */
    public static final int m_regs = 60;
    /** struct fm_engine_base<opl_registers_base<4>>* */
    public static final int m_owner = 64;
}
