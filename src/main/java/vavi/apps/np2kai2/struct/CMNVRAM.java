// ported from np2kai: generic/cmndraw.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CMNVRAM
 */
public final class CMNVRAM {

    private CMNVRAM() {}

    public static final int SIZEOF = 24;

    /** u8* */
    public static final int ptr = 0;
    /** s32 */
    public static final int width = 4;
    /** s32 */
    public static final int height = 8;
    /** s32 */
    public static final int xalign = 12;
    /** s32 */
    public static final int yalign = 16;
    /** s32 */
    public static final int bpp = 20;
}
