// ported from np2kai: nevent.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _NEVENT
 */
public final class _NEVENT {

    private _NEVENT() {}

    public static final int SIZEOF = 848;

    /** u32 */
    public static final int readyevents = 0;
    /** u32 */
    public static final int waitevents = 4;
    /** u32[35] */
    public static final int level = 8;
    /** u32[35] */
    public static final int waitevent = 148;
    /** struct _NEVENTITEM[35] */
    public static final int item = 288;
}
