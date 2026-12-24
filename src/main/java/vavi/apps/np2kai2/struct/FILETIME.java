// ported from np2kai: generic/hostdrvwincompat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FILETIME
 */
public final class FILETIME {

    private FILETIME() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int dwLowDateTime = 0;
    /** u32 */
    public static final int dwHighDateTime = 4;
}
