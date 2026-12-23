// ported from np2kai: sound/mamebsd/np2ymfm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct opl3bsd
 */
public final class opl3bsd {

    private opl3bsd() {}

    public static final int SIZEOF = 184;

    /** struct unique_ptr<chip_wrapper<ymf262>> */
    public static final int m_chip = 0;
    /** struct ymfm_output<4>* */
    public static final int m_output = 4;
    /** s32 */
    public static final int m_outputlen = 8;
    /** struct OPL3BSD_EX */
    public static final int m_data = 12;
}
