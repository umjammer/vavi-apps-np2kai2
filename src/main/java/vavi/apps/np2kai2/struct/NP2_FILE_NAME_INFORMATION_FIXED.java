// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_NAME_INFORMATION_FIXED
 */
public final class NP2_FILE_NAME_INFORMATION_FIXED {

    private NP2_FILE_NAME_INFORMATION_FIXED() {}

    public static final int SIZEOF = 524;

    /** u32 */
    public static final int FileNameLength = 0;
    /** u16[260] */
    public static final int FileName = 4;
}
