// ported from np2kai: diskimage/cd/cdd_nrg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NRG_DAO_Header
 */
public final class NRG_DAO_Header {

    private NRG_DAO_Header() {}

    public static final int SIZEOF = 22;

    /** u32 */
    public static final int __dummy1__ = 0;
    /** s8[13] */
    public static final int mcn = 4;
    /** u8 */
    public static final int __dummy2__ = 17;
    /** u8 */
    public static final int _session_type = 18;
    /** u8 */
    public static final int _num_sessions = 19;
    /** u8 */
    public static final int first_track = 20;
    /** u8 */
    public static final int last_track = 21;
}
