// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_SECT_ID
 */
public final class NFD_SECT_ID {

    private NFD_SECT_ID() {}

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
    public static final int byST0 = 7;
    /** u8 */
    public static final int byST1 = 8;
    /** u8 */
    public static final int byST2 = 9;
    /** u8 */
    public static final int byPDA = 10;
    /** s8[5] */
    public static final int Reserve1 = 11;
}
