// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_SECT_ID1
 */
public final class NFD_SECT_ID1 {

    private NFD_SECT_ID1() {}

    public static final int SIZEOF = 16;

    /** u8 */
    public static final int C = 0;
    /** u8 */
    public static final int H = 1;
    /** u8 */
    public static final int R = 2;
    /** u8 */
    public static final int N = 3;
    /** u8 */
    public static final int flMFM = 4;
    /** u8 */
    public static final int flDDAM = 5;
    /** u8 */
    public static final int byStatus = 6;
    /** u8 */
    public static final int bySTS0 = 7;
    /** u8 */
    public static final int bySTS1 = 8;
    /** u8 */
    public static final int bySTS2 = 9;
    /** u8 */
    public static final int byRetry = 10;
    /** u8 */
    public static final int byPDA = 11;
    /** s8[4] */
    public static final int Reserv1 = 12;
}
