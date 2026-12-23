// ported from np2kai: io/egc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _EGC
 */
public final class _EGC {

    private _EGC() {}

    public static final int SIZEOF = 640;

    /** u16 */
    public static final int access = 0;
    /** u16 */
    public static final int fgbg = 2;
    /** u16 */
    public static final int ope = 4;
    /** u16 */
    public static final int fg = 6;
    /** struct EGCWORD */
    public static final int mask = 8;
    /** u16 */
    public static final int bg = 10;
    /** u16 */
    public static final int sft = 12;
    /** u16 */
    public static final int leng = 14;
    /** struct EGCQUAD */
    public static final int lastvram = 16;
    /** struct EGCQUAD */
    public static final int patreg = 24;
    /** struct EGCQUAD */
    public static final int fgc = 32;
    /** struct EGCQUAD */
    public static final int bgc = 40;
    /** s32 */
    public static final int func = 48;
    /** u32 */
    public static final int remain = 52;
    /** u32 */
    public static final int stack = 56;
    /** u8* */
    public static final int inptr = 60;
    /** u8* */
    public static final int outptr = 64;
    /** struct EGCWORD */
    public static final int mask2 = 68;
    /** struct EGCWORD */
    public static final int srcmask = 70;
    /** u8 */
    public static final int srcbit = 72;
    /** u8 */
    public static final int dstbit = 73;
    /** u8 */
    public static final int sft8bitl = 74;
    /** u8 */
    public static final int sft8bitr = 75;
    /** u32[4] */
    public static final int padding_b = 76;
    /** u8[528] */
    public static final int buf = 92;
    /** u32[4] */
    public static final int padding_a = 620;
}
