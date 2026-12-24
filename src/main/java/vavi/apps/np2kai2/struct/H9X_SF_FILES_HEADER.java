// ported from np2kai: generic/hostdrv9x.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct H9X_SF_FILES_HEADER
 */
public final class H9X_SF_FILES_HEADER {

    private H9X_SF_FILES_HEADER() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int magic = 0;
    /** u32 */
    public static final int version = 4;
    /** u32 */
    public static final int count = 8;
}
