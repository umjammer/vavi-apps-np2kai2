// ported from np2kai: io/iocore.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _ATTINP
 */
public final class _ATTINP {

    private _ATTINP() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int port = 0;
    /** u32 */
    public static final int mask = 4;
    /** fn** */
    public static final int func = 8;
    /** u32 */
    public static final int funcs = 12;
}
