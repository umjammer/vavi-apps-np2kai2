// ported from np2kai: statsave.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SFENTRY
 */
public final class SFENTRY {

    private SFENTRY() {}

    public static final int SIZEOF = 24;

    /** s8[12] */
    public static final int index = 0;
    /** u16 */
    public static final int ver = 12;
    /** u16 */
    public static final int type = 14;
    /** void* */
    public static final int arg1 = 16;
    /** u32 */
    public static final int arg2 = 20;
}
