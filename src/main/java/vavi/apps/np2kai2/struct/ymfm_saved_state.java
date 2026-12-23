// ported from np2kai: sound/mamebsd/ymfm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ymfm_saved_state
 */
public final class ymfm_saved_state {

    private ymfm_saved_state() {}

    public static final int SIZEOF = 8;

    /** struct vector<uint8_t>* */
    public static final int m_buffer = 0;
    /** s32 */
    public static final int m_offset = 4;
}
