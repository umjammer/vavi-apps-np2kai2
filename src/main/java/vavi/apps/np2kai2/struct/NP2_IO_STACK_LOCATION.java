// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2_IO_STACK_LOCATION
 */
public final class NP2_IO_STACK_LOCATION {

    private NP2_IO_STACK_LOCATION() {}

    public static final int SIZEOF = 36;

    /** u8 */
    public static final int majorFunction = 0;
    /** u8 */
    public static final int minorFunction = 1;
    /** u8 */
    public static final int flags = 2;
    /** u8 */
    public static final int control = 3;
    /** struct  */
    public static final int parameters = 4;
    /** u32 */
    public static final int deviceObject = 20;
    /** u32 */
    public static final int fileObject = 24;
    /** u32 */
    public static final int completionRoutine = 28;
    /** u32 */
    public static final int context = 32;
}
