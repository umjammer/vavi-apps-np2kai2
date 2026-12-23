// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ym3812
 */
public final class ym3812 {

    private ym3812() {}

    public static final int SIZEOF = 8604;

    /** u8 */
    public static final int m_address = 0;
    /** struct fm_engine_base<opl_registers_base<2>> */
    public static final int m_fm = 4;
}
