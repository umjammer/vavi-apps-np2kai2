// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct y8950
 */
public final class y8950 {

    private y8950() {}

    public static final int SIZEOF = 2488;

    /** u8 */
    public static final int m_address = 0;
    /** u8 */
    public static final int m_io_ddr = 1;
    /** struct fm_engine_base<opl_registers_base<1>> */
    public static final int m_fm = 4;
    /** struct adpcm_b_engine */
    public static final int m_adpcm_b = 2460;
}
