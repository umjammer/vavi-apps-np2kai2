// ported from np2kai: cxx/stat.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct stat
 */
public final class stat {

    private stat() {}

    public static final int SIZEOF = 80;

    /** u32 */
    public static final int st_dev = 0;
    /** u64 */
    public static final int st_ino = 8;
    /** u32 */
    public static final int st_mode = 16;
    /** u32 */
    public static final int st_nlink = 20;
    /** s64 */
    public static final int st_size = 24;
    /** s64 */
    public static final int st_atime = 32;
    /** s64 */
    public static final int st_mtime = 40;
    /** s64 */
    public static final int st_ctime = 48;
    /** s64 */
    public static final int st_birthtime = 56;
    /** struct timespec */
    public static final int st_birthtimespec = 64;
}
