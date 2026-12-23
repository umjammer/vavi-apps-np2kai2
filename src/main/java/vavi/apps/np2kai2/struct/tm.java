// ported from np2kai: cxx/time.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tm
 */
public final class tm {

    private tm() {}

    public static final int SIZEOF = 36;

    /** s32 */
    public static final int tm_sec = 0;
    /** s32 */
    public static final int tm_min = 4;
    /** s32 */
    public static final int tm_hour = 8;
    /** s32 */
    public static final int tm_mday = 12;
    /** s32 */
    public static final int tm_mon = 16;
    /** s32 */
    public static final int tm_year = 20;
    /** s32 */
    public static final int tm_wday = 24;
    /** s32 */
    public static final int tm_yday = 28;
    /** s32 */
    public static final int tm_isdst = 32;
}
