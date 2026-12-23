// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_DIAG_ID1
 */
public final class NFD_DIAG_ID1 {

    private NFD_DIAG_ID1() {}

    public static final int SIZEOF = 16;

    /** u8 */
    public static final int Cmd = 0;
    /** u8 */
    public static final int C = 1;
    /** u8 */
    public static final int H = 2;
    /** u8 */
    public static final int R = 3;
    /** u8 */
    public static final int N = 4;
    /** u8 */
    public static final int byStatus = 5;
    /** u8 */
    public static final int bySTS0 = 6;
    /** u8 */
    public static final int bySTS1 = 7;
    /** u8 */
    public static final int bySTS2 = 8;
    /** u8 */
    public static final int byRetry = 9;
    /** u32 */
    public static final int dwDataLen = 10;
    /** u8 */
    public static final int byPDA = 14;
    /** s8[1] */
    public static final int Reserv1 = 15;
}
