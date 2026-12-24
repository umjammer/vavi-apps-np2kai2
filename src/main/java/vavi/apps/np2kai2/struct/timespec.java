// ported from np2kai: cxx/time.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct timespec
 */
public final class timespec {

    private timespec() {}

    public static final int SIZEOF = 16;

    /** s64 */
    public static final int tv_sec = 0;
    /** s32 */
    public static final int tv_nsec = 8;
}
