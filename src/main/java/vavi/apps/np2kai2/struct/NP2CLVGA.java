// ported from np2kai: wab/cirrus_vga_extern.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2CLVGA
 */
public final class NP2CLVGA {

    private NP2CLVGA() {}

    public static final int SIZEOF = 48;

    /** u8 */
    public static final int enabled = 0;
    /** u32 */
    public static final int VRAMWindowAddr = 4;
    /** u32 */
    public static final int VRAMWindowAddr2 = 8;
    /** u32 */
    public static final int VRAMWindowAddr3 = 12;
    /** u32 */
    public static final int pciLFB_Addr = 16;
    /** u32 */
    public static final int pciLFB_Mask = 20;
    /** u32 */
    public static final int pciMMIO_Addr = 24;
    /** u32 */
    public static final int pciMMIO_Mask = 28;
    /** u8 */
    public static final int mmioenable = 32;
    /** u32 */
    public static final int gd54xxtype = 36;
    /** u32 */
    public static final int defgd54xxtype = 40;
    /** u8 */
    public static final int modex = 44;
}
