// ported from np2kai: sound/mamebsd/ymfm_ssg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ssg_engine
 */
public final class ssg_engine {

    private ssg_engine() {}

    public static final int SIZEOF = 64;

    /** struct ymfm_interface* */
    public static final int m_intf = 0;
    /** u32[3] */
    public static final int m_tone_count = 4;
    /** u32[3] */
    public static final int m_tone_state = 16;
    /** u32 */
    public static final int m_envelope_count = 28;
    /** u32 */
    public static final int m_envelope_state = 32;
    /** u32 */
    public static final int m_noise_count = 36;
    /** u32 */
    public static final int m_noise_state = 40;
    /** struct ssg_registers */
    public static final int m_regs = 44;
    /** struct ssg_override* */
    public static final int m_override = 60;
}
