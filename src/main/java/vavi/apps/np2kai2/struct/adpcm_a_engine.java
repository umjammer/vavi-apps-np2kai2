// ported from np2kai: sound/mamebsd/ymfm_adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct adpcm_a_engine
 */
public final class adpcm_a_engine {

    private adpcm_a_engine() {}

    public static final int SIZEOF = 76;

    /** struct ymfm_interface* */
    public static final int m_intf = 0;
    /** struct unique_ptr<adpcm_a_channel>[6] */
    public static final int m_channel = 4;
    /** struct adpcm_a_registers */
    public static final int m_regs = 28;
}
