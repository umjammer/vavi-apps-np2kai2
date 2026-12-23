// ported from np2kai: diskimage/fd/fdd_head_d88.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _D88HEAD
 */
public final class _D88HEAD {

    private _D88HEAD() {}

    public static final int SIZEOF = 688;

    /** u8[17] */
    public static final int fd_name = 0;
    /** u8[9] */
    public static final int reserved1 = 17;
    /** u8 */
    public static final int protect = 26;
    /** u8 */
    public static final int fd_type = 27;
    /** u8[4] */
    public static final int fd_size = 28;
    /** u8[4][164] */
    public static final int trackp = 32;
}
