// ported from np2kai: sdl/timemng.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SYSTIME
 */
public final class _SYSTIME {

    private _SYSTIME() {}

    public static final int SIZEOF = 16;

    /** u16 */
    public static final int year = 0;
    /** u16 */
    public static final int month = 2;
    /** u16 */
    public static final int week = 4;
    /** u16 */
    public static final int day = 6;
    /** u16 */
    public static final int hour = 8;
    /** u16 */
    public static final int minute = 10;
    /** u16 */
    public static final int second = 12;
    /** u16 */
    public static final int milli = 14;
}
