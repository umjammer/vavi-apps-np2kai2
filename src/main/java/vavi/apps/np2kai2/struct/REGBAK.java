// ported from np2kai: bios/sxsibios.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct REGBAK
 */
public final class REGBAK {

    private REGBAK() {}

    public static final int SIZEOF = 20;

    /** u16 */
    public static final int ax = 0;
    /** u16 */
    public static final int cx = 2;
    /** u16 */
    public static final int dx = 4;
    /** u16 */
    public static final int bx = 6;
    /** u16 */
    public static final int bp = 8;
    /** u16 */
    public static final int si = 10;
    /** u16 */
    public static final int di = 12;
    /** u16 */
    public static final int es = 14;
    /** u16 */
    public static final int ds = 16;
    /** u16 */
    public static final int flag = 18;
}
