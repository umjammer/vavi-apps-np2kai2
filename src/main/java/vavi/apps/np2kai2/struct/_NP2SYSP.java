// ported from np2kai: io/np2sysp.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _NP2SYSP
 */
public final class _NP2SYSP {

    private _NP2SYSP() {}

    public static final int SIZEOF = 48;

    /** s8[16] */
    public static final int substr = 0;
    /** s8[16] */
    public static final int outstr = 16;
    /** s32 */
    public static final int strpos = 32;
    /** s32 */
    public static final int outpos = 36;
    /** u32 */
    public static final int outval = 40;
    /** u32 */
    public static final int inpval = 44;
}
