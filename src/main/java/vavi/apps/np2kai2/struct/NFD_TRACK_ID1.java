// ported from np2kai: diskimage/fd/fdd_head_nfd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NFD_TRACK_ID1
 */
public final class NFD_TRACK_ID1 {

    private NFD_TRACK_ID1() {}

    public static final int SIZEOF = 16;

    /** u16 */
    public static final int wSector = 0;
    /** u16 */
    public static final int wDiag = 2;
    /** s8[12] */
    public static final int Reserv1 = 4;
}
