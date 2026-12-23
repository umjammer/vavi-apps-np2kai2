// ported from np2kai: nevent.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _NEVENTITEM
 */
public final class _NEVENTITEM {

    private _NEVENTITEM() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int clock = 0;
    /** u32 */
    public static final int flag = 4;
    /** fn* */
    public static final int proc = 8;
    /** s32 */
    public static final int userData = 12;
}
