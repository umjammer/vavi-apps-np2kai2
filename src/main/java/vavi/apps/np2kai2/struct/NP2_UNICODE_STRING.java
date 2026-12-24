// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_UNICODE_STRING
 */
public final class NP2_UNICODE_STRING {

    private NP2_UNICODE_STRING() {}

    public static final int SIZEOF = 8;

    /** u16 */
    public static final int Length = 0;
    /** u16 */
    public static final int MaximumLength = 2;
    /** u32 */
    public static final int Buffer = 4;
}
