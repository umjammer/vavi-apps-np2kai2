// ported from np2kai: sound/oplgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPLCH
 */
public final class OPLCH {

    private OPLCH() {}

    public static final int SIZEOF = 164;

    /** struct OPLSLOT[2] */
    public static final int slot = 0;
    /** u8 */
    public static final int algorithm = 136;
    /** u8 */
    public static final int feedback = 137;
    /** u8 */
    public static final int playing = 138;
    /** u8 */
    public static final int kcode = 139;
    /** s32 */
    public static final int op1fb = 140;
    /** s32* */
    public static final int connect1 = 144;
    /** s32* */
    public static final int connect2 = 148;
    /** u32 */
    public static final int blkfnum = 152;
    /** u32 */
    public static final int keynote = 156;
    /** u32 */
    public static final int kslbase = 160;
}
