// ported from np2kai: vram/scrnsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SCRNDATA
 */
public final class SCRNDATA {

    private SCRNDATA() {}

    public static final int SIZEOF = 6555440;

    /** s32 */
    public static final int width = 0;
    /** s32 */
    public static final int height = 4;
    /** u32 */
    public static final int pals = 8;
    /** u32 */
    public static final int type = 12;
    /** struct BMPPAL[456] */
    public static final int pal = 16;
    /** u32[1638400] */
    public static final int dat = 1840;
}
