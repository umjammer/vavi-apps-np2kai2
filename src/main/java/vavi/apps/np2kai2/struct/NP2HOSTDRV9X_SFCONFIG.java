// ported from np2kai: generic/hostdrv9xdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2HOSTDRV9X_SFCONFIG
 */
public final class NP2HOSTDRV9X_SFCONFIG {

    private NP2HOSTDRV9X_SFCONFIG() {}

    public static final int SIZEOF = 20;

    /** u32 */
    public static final int version = 0;
    /** u32 */
    public static final int size = 4;
    /** u8 */
    public static final int useRealCapacity = 8;
    /** u8 */
    public static final int win95Compat = 9;
    /** u16 */
    public static final int reserved = 10;
    /** u32 */
    public static final int fakeTotalMB = 12;
    /** u32 */
    public static final int fakeFreeMB = 16;
}
