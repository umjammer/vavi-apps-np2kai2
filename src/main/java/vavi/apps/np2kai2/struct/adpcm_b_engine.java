// ported from np2kai: sound/mamebsd/ymfm_adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct adpcm_b_engine
 */
public final class adpcm_b_engine {

    private adpcm_b_engine() {}

    public static final int SIZEOF = 28;

    /** struct ymfm_interface* */
    public static final int m_intf = 0;
    /** struct unique_ptr<adpcm_b_channel> */
    public static final int m_channel = 4;
    /** struct adpcm_b_registers */
    public static final int m_regs = 8;
}
