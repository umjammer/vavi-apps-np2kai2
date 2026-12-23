// ported from np2kai: cbus/ideio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct IDEIO
 */
public final class IDEIO {

    private IDEIO() {}

    public static final int SIZEOF = 26140;

    /** u8[2] */
    public static final int bank = 0;
    /** u8 */
    public static final int daplaying = 2;
    /** u8 */
    public static final int padding = 3;
    /** u8 */
    public static final int bios = 4;
    /** s8[16] */
    public static final int biosname = 5;
    /** u32 */
    public static final int rwait = 24;
    /** u32 */
    public static final int wwait = 28;
    /** u32 */
    public static final int mwait = 32;
    /** struct _IDEDEV[2] */
    public static final int dev = 36;
}
