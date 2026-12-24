// ported from np2kai: generic/hostdrv9xdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRV9X_CALL
 */
public final class NP2HOSTDRV9X_CALL {

    private NP2HOSTDRV9X_CALL() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int signature = 0;
    /** u32 */
    public static final int version = 4;
    /** u32 */
    public static final int function = 8;
    /** u32 */
    public static final int ioreq = 12;
}
