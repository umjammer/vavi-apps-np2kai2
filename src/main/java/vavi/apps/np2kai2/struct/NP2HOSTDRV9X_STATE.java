// ported from np2kai: generic/hostdrv9x.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRV9X_STATE
 */
public final class NP2HOSTDRV9X_STATE {

    private NP2HOSTDRV9X_STATE() {}

    public static final int SIZEOF = 67534864;

    /** u32 */
    public static final int dataAddr = 0;
    /** u32 */
    public static final int commandPos = 4;
    /** u8 */
    public static final int diagTag = 8;
    /** u8 */
    public static final int diagPos = 9;
    /** u16 */
    public static final int diagReserved = 10;
    /** u32 */
    public static final int diagValue = 12;
    /** struct NP2HOSTDRV9X_HANDLE[4096] */
    public static final int files = 16;
}
