// ported from np2kai: common/profile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PFTBL
 */
public final class PFTBL {

    private PFTBL() {}

    public static final int SIZEOF = 44;

    /** s8[32] */
    public static final int item = 0;
    /** u32 */
    public static final int itemtype = 32;
    /** void* */
    public static final int value = 36;
    /** u32 */
    public static final int arg = 40;
}
