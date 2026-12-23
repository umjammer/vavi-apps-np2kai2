// ported from np2kai: cbus/cbuspnp.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CBUSPNPCARD
 */
public final class CBUSPNPCARD {

    private CBUSPNPCARD() {}

    public static final int SIZEOF = 36;

    /** s8* */
    public static final int name = 0;
    /** u8* */
    public static final int serial = 4;
    /** u8* */
    public static final int resources = 8;
    /** u32 */
    public static final int resources_size = 12;
    /** u8 */
    public static final int logical_devices = 16;
    /** fn* */
    public static final int reset_config = 20;
    /** fn* */
    public static final int read_config = 24;
    /** fn* */
    public static final int write_config = 28;
    /** void* */
    public static final int userdata = 32;
}
