// ported from np2kai: lio/gpaint.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PAINTCTX
 */
public final class PAINTCTX {

    private PAINTCTX() {}

    public static final int SIZEOF = 272;

    /** u8 */
    public static final int type = 0;
    /** u8 */
    public static final int pal = 1;
    /** u8 */
    public static final int bdpal = 2;
    /** u8[256] */
    public static final int pat = 3;
    /** u32 */
    public static final int patleng = 260;
    /** u32 */
    public static final int planes = 264;
    /** u32 */
    public static final int rows = 268;
}
