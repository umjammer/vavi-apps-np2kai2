// ported from np2kai: generic/hostdrvwincompat.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVWIN_HANDLE
 */
public final class HDRVWIN_HANDLE {

    private HDRVWIN_HANDLE() {}

    public static final int SIZEOF = 16440;

    /** s32 */
    public static final int type = 0;
    /** s32 */
    public static final int fd = 4;
    /** u32 */
    public static final int desiredAccess = 8;
    /** u32 */
    public static final int shareMode = 12;
    /** u32 */
    public static final int dev = 16;
    /** u64 */
    public static final int ino = 24;
    /** s8* */
    public static final int path = 32;
    /** struct HDRVWIN_LOCK* */
    public static final int locks = 36;
    /** struct HDRVWIN_HANDLE* */
    public static final int next = 40;
    /** struct  */
    public static final int find = 44;
}
