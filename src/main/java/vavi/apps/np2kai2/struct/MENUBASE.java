// ported from np2kai: embed/menubase/menubase.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MENUBASE
 */
public final class MENUBASE {

    private MENUBASE() {}

    public static final int SIZEOF = 48;

    /** s32 */
    public static final int num = 0;
    /** void* */
    public static final int font = 4;
    /** void* */
    public static final int font2 = 8;
    /** s32 */
    public static final int del = 12;
    /** struct UNIRECT */
    public static final int rect = 16;
    /** s32 */
    public static final int width = 36;
    /** s32 */
    public static final int height = 40;
    /** u32 */
    public static final int bpp = 44;
}
