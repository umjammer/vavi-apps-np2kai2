// ported from np2kai: vram/vram.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VRAMOP
 */
public final class _VRAMOP {

    private _VRAMOP() {}

    public static final int SIZEOF = 276;

    /** u32 */
    public static final int operate = 0;
    /** u32 */
    public static final int tramwait = 4;
    /** u32 */
    public static final int vramwait = 8;
    /** u32 */
    public static final int grcgwait = 12;
    /** u8[4] */
    public static final int mio1 = 16;
    /** u8[256] */
    public static final int mio2 = 20;
}
