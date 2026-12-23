// ported from np2kai: io/mouseif.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MOUSEIF
 */
public final class _MOUSEIF {

    private _MOUSEIF() {}

    public static final int SIZEOF = 36;

    /** struct uPD8255 */
    public static final int upd8255 = 0;
    /** u32 */
    public static final int lastc = 4;
    /** u32 */
    public static final int intrclock = 8;
    /** u32 */
    public static final int moveclock = 12;
    /** s16 */
    public static final int x = 16;
    /** s16 */
    public static final int y = 18;
    /** s16 */
    public static final int rx = 20;
    /** s16 */
    public static final int ry = 22;
    /** s16 */
    public static final int sx = 24;
    /** s16 */
    public static final int sy = 26;
    /** s16 */
    public static final int latch_x = 28;
    /** s16 */
    public static final int latch_y = 30;
    /** u8 */
    public static final int timing = 32;
    /** u8 */
    public static final int rapid = 33;
    /** u8 */
    public static final int b = 34;
}
