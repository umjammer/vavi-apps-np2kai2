// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_FILE_HEAD1
 */
public final class NFD_FILE_HEAD1 {

    private NFD_FILE_HEAD1() {}

    public static final int SIZEOF = 960;

    /** s8[15] */
    public static final int szFileID = 0;
    /** s8[1] */
    public static final int Reserv1 = 15;
    /** s8[256] */
    public static final int szComment = 16;
    /** u32 */
    public static final int dwHeadSize = 272;
    /** u8 */
    public static final int flProtect = 276;
    /** u8 */
    public static final int byHead = 277;
    /** s8[10] */
    public static final int Reserv2 = 278;
    /** u32[164] */
    public static final int dwTrackHead = 288;
    /** u32 */
    public static final int dwAddInfo = 944;
    /** s8[12] */
    public static final int Reserv3 = 948;
}
