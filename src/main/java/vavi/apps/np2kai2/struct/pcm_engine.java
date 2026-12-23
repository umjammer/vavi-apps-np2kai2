// ported from np2kai: sound/mamebsd/ymfm_pcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct pcm_engine
 */
public final class pcm_engine {

    private pcm_engine() {}

    public static final int SIZEOF = 372;

    /** struct ymfm_interface* */
    public static final int m_intf = 0;
    /** u32 */
    public static final int m_env_counter = 4;
    /** u32 */
    public static final int m_modified_channels = 8;
    /** u32 */
    public static final int m_active_channels = 12;
    /** u32 */
    public static final int m_prepare_count = 16;
    /** struct unique_ptr<pcm_channel>[24] */
    public static final int m_channel = 20;
    /** struct pcm_registers */
    public static final int m_regs = 116;
}
