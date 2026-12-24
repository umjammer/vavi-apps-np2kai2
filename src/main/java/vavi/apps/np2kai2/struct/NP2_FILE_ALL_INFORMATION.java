// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_FILE_ALL_INFORMATION
 */
public final class NP2_FILE_ALL_INFORMATION {

    private NP2_FILE_ALL_INFORMATION() {}

    public static final int SIZEOF = 620;

    /** struct NP2_FILE_BASIC_INFORMATION */
    public static final int BasicInformation = 0;
    /** struct NP2_FILE_STANDARD_INFORMATION */
    public static final int StandardInformation = 40;
    /** struct NP2_FILE_INTERNAL_INFORMATION */
    public static final int InternalInformation = 64;
    /** struct NP2_FILE_EA_INFORMATION */
    public static final int EaInformation = 72;
    /** struct NP2_FILE_ACCESS_INFORMATION */
    public static final int AccessInformation = 76;
    /** struct NP2_FILE_POSITION_INFORMATION */
    public static final int PositionInformation = 80;
    /** struct NP2_FILE_MODE_INFORMATION */
    public static final int ModeInformation = 88;
    /** struct NP2_FILE_ALIGNMENT_INFORMATION */
    public static final int AlignmentInformation = 92;
    /** struct NP2_FILE_NAME_INFORMATION_FIXED */
    public static final int NameInformation = 96;
}
