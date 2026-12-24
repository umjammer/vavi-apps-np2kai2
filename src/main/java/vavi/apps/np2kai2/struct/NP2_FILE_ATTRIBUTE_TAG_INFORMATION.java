// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_ATTRIBUTE_TAG_INFORMATION
 */
public final class NP2_FILE_ATTRIBUTE_TAG_INFORMATION {

    private NP2_FILE_ATTRIBUTE_TAG_INFORMATION() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int FileAttributes = 0;
    /** u32 */
    public static final int ReparseTag = 4;
}
