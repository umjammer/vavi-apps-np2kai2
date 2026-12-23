// ported from np2kai: vram/scrnsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tagScrnSave
 */
public final class tagScrnSave {

    private tagScrnSave() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int width = 0;
    /** s32 */
    public static final int height = 4;
    /** u32 */
    public static final int pals = 8;
    /** u32 */
    public static final int type = 12;
}
