// ported from np2kai: vram/sdraw.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SDRAW
 */
public final class _SDRAW {

    private _SDRAW() {}

    public static final int SIZEOF = 840;

    /** u8* */
    public static final int src = 0;
    /** u8* */
    public static final int src2 = 4;
    /** u8* */
    public static final int dst = 8;
    /** s32 */
    public static final int width = 12;
    /** s32 */
    public static final int xbytes = 16;
    /** s32 */
    public static final int y = 20;
    /** s32 */
    public static final int xalign = 24;
    /** s32 */
    public static final int yalign = 28;
    /** u8[800] */
    public static final int dirty = 32;
    /** u32* */
    public static final int vfDest = 832;
    /** u16 */
    public static final int vfW = 836;
}
