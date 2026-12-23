// ported from np2kai: io/pcidev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCIDEV
 */
public final class _PCIDEV {

    private _PCIDEV() {}

    public static final int SIZEOF = 83888;

    /** u8 */
    public static final int enable = 0;
    /** u8 */
    public static final int reg_cse = 1;
    /** u8 */
    public static final int reg_trc = 2;
    /** u8 */
    public static final int reg_fwd = 3;
    /** u8 */
    public static final int reg_cms = 4;
    /** u32 */
    public static final int reg32_caddr = 8;
    /** struct _PCIDEVICE[32] */
    public static final int devices = 12;
    /** u8 */
    public static final int membankd0 = 16780;
    /** u8 */
    public static final int membankd8 = 16781;
    /** u8[32768] */
    public static final int biosrom = 16782;
    /** u8[32768] */
    public static final int biosromtmp = 49550;
    /** s8[16] */
    public static final int biosname = 82318;
    /** u8 */
    public static final int usebios32 = 82334;
    /** u32 */
    public static final int bios32svcdir = 82336;
    /** u32 */
    public static final int bios32entrypoint = 82340;
    /** struct _PCIPNP_IRQTBL */
    public static final int biosdata = 82344;
    /** u16 */
    public static final int allirqbitmap = 82858;
    /** u8[256][4] */
    public static final int unkreg = 82860;
    /** u8 */
    public static final int unkreg_bank1 = 83884;
    /** u8 */
    public static final int unkreg_bank2 = 83885;
}
