// ported from np2kai: generic/hostdrv9xdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRV9X_CONTROL
 */
public final class NP2HOSTDRV9X_CONTROL {

    private NP2HOSTDRV9X_CONTROL() {}

    public static final int SIZEOF = 28;

    /** u32 */
    public static final int size = 0;
    /** u32 */
    public static final int version = 4;
    /** u32 */
    public static final int flags = 8;
    /** u32 */
    public static final int drive = 12;
    /** u32 */
    public static final int fakeTotalMB = 16;
    /** u32 */
    public static final int fakeFreeMB = 20;
    /** u32 */
    public static final int result = 24;
}
