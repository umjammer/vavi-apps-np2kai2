// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _D88INFO
 */
public final class _D88INFO {

    private _D88INFO() {}

    public static final int SIZEOF = 1356;

    /** u32 */
    public static final int fdtype_major = 0;
    /** u32 */
    public static final int fdtype_minor = 4;
    /** u32 */
    public static final int fd_size = 8;
    /** u32[164] */
    public static final int ptr = 12;
    /** struct _D88HEAD */
    public static final int head = 668;
}
