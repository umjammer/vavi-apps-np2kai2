// ported from np2kai: lio/gput1.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PUTCNTX
 */
public final class PUTCNTX {

    private PUTCNTX() {}

    public static final int SIZEOF = 104;

    /** u8* */
    public static final int baseptr = 0;
    /** u32 */
    public static final int addr = 4;
    /** u32 */
    public static final int sft = 8;
    /** u32 */
    public static final int width = 12;
    /** u8 */
    public static final int maskl = 16;
    /** u8 */
    public static final int maskr = 17;
    /** u8 */
    public static final int masklr = 18;
    /** u8 */
    public static final int mask = 19;
    /** u8[84] */
    public static final int pat = 20;
}
