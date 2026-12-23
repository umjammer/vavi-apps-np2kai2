// ported from np2kai: generic/cmndraw.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CMNBMP
 */
public final class CMNBMP {

    private CMNBMP() {}

    public static final int SIZEOF = 84;

    /** u8* */
    public static final int ptr = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int align = 12;
    /** u32 */
    public static final int pals = 16;
    /** struct RGB32[16] */
    public static final int paltbl = 20;
}
