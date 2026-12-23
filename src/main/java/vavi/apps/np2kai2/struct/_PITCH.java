// ported from np2kai: io/pit.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PITCH
 */
public final class _PITCH {

    private _PITCH() {}

    public static final int SIZEOF = 8;

    /** u8 */
    public static final int ctrl = 0;
    /** u8 */
    public static final int ch = 1;
    /** u8 */
    public static final int flag = 2;
    /** u8 */
    public static final int stat = 3;
    /** u16 */
    public static final int value = 4;
    /** u16 */
    public static final int latch = 6;
}
