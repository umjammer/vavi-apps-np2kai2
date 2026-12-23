// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ymf262
 */
public final class ymf262 {

    private ymf262() {}

    public static final int SIZEOF = 17160;

    /** u16 */
    public static final int m_address = 0;
    /** struct fm_engine_base<opl_registers_base<3>> */
    public static final int m_fm = 4;
}
