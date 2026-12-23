// ported from np2kai: cxx/time.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct timeval
 */
public final class timeval {

    private timeval() {}

    public static final int SIZEOF = 16;

    /** s64 */
    public static final int tv_sec = 0;
    /** s32 */
    public static final int tv_usec = 8;
}
