// ported from np2kai: statsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NEVTITEM
 */
public final class NEVTITEM {

    private NEVTITEM() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int id = 0;
    /** s32 */
    public static final int clock = 4;
    /** u32 */
    public static final int flag = 8;
    /** fn* */
    public static final int proc = 12;
}
