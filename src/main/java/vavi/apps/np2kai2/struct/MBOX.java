// ported from np2kai: embed/menubase/menumbox.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MBOX
 */
public final class MBOX {

    private MBOX() {}

    public static final int SIZEOF = 1048;

    /** s32 */
    public static final int ret = 0;
    /** u32 */
    public static final int type = 4;
    /** s32 */
    public static final int width = 8;
    /** s32 */
    public static final int height = 12;
    /** s32 */
    public static final int lines = 16;
    /** s32 */
    public static final int fontsize = 20;
    /** s8[128][8] */
    public static final int string = 24;
}
