// ported from np2kai: generic/hostdrv.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SFHDRV
 */
public final class SFHDRV {

    private SFHDRV() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int stat = 0;
    /** u32 */
    public static final int files = 4;
    /** u32 */
    public static final int flists = 8;
}
