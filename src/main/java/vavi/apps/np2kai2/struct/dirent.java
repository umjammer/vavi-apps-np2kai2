// ported from np2kai: cxx/dirent.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct dirent
 */
public final class dirent {

    private dirent() {}

    public static final int SIZEOF = 1040;

    /** u64 */
    public static final int d_ino = 0;
    /** u8 */
    public static final int d_type = 8;
    /** s8[1024] */
    public static final int d_name = 9;
}
