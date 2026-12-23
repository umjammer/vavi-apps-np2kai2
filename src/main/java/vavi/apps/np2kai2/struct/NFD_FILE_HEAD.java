// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_FILE_HEAD
 */
public final class NFD_FILE_HEAD {

    private NFD_FILE_HEAD() {}

    public static final int SIZEOF = 68112;

    /** s8[15] */
    public static final int szFileID = 0;
    /** s8[1] */
    public static final int Reserve1 = 15;
    /** s8[256] */
    public static final int szComment = 16;
    /** u32 */
    public static final int dwHeadSize = 272;
    /** u8 */
    public static final int flProtect = 276;
    /** u8 */
    public static final int byHead = 277;
    /** s8[10] */
    public static final int Reserve2 = 278;
    /** struct NFD_SECT_ID[26][163] */
    public static final int si = 288;
    /** s8[16] */
    public static final int Reserve3 = 68096;
}
