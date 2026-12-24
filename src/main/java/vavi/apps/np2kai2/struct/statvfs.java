// ported from np2kai: cxx/statvfs.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct statvfs
 */
public final class statvfs {

    private statvfs() {}

    public static final int SIZEOF = 32;

    /** u32 */
    public static final int f_bsize = 0;
    /** u32 */
    public static final int f_frsize = 4;
    /** u64 */
    public static final int f_blocks = 8;
    /** u64 */
    public static final int f_bfree = 16;
    /** u64 */
    public static final int f_bavail = 24;
}
