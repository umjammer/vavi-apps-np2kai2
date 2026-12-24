// ported from np2kai: generic/hostdrvntdef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HOSTDRVNT_INVOKEINFO
 */
public final class HOSTDRVNT_INVOKEINFO {

    private HOSTDRVNT_INVOKEINFO() {}

    public static final int SIZEOF = 60;

    /** struct NP2_IO_STACK_LOCATION */
    public static final int stack = 0;
    /** u32 */
    public static final int statusAddr = 36;
    /** u32 */
    public static final int inBufferAddr = 40;
    /** u32 */
    public static final int deviceFlags = 44;
    /** u32 */
    public static final int outBufferAddr = 48;
    /** u32 */
    public static final int sectionObjectPointerAddr = 52;
    /** u32 */
    public static final int version = 56;
}
