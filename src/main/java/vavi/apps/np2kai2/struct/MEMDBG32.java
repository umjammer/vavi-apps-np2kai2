// ported from np2kai: generic/memdbg32.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MEMDBG32
 */
public final class MEMDBG32 {

    private MEMDBG32() {}

    public static final int SIZEOF = 44;

    /** u32 */
    public static final int mode = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int bpp = 12;
    /** struct CMNPAL[7] */
    public static final int pal = 16;
}
