// ported from np2kai: embed/vramhdl.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VRAMHDL
 */
public final class _VRAMHDL {

    private _VRAMHDL() {}

    public static final int SIZEOF = 40;

    /** s32 */
    public static final int width = 0;
    /** s32 */
    public static final int height = 4;
    /** s32 */
    public static final int xalign = 8;
    /** s32 */
    public static final int yalign = 12;
    /** s32 */
    public static final int posx = 16;
    /** s32 */
    public static final int posy = 20;
    /** s32 */
    public static final int bpp = 24;
    /** s32 */
    public static final int scrnsize = 28;
    /** u8* */
    public static final int ptr = 32;
    /** u8* */
    public static final int alpha = 36;
}
