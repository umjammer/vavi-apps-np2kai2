// ported from np2kai: wab/cirrus_vga.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PixelFormat
 */
public final class PixelFormat {

    private PixelFormat() {}

    public static final int SIZEOF = 32;

    /** u8 */
    public static final int bits_per_pixel = 0;
    /** u8 */
    public static final int bytes_per_pixel = 1;
    /** u8 */
    public static final int depth = 2;
    /** u32 */
    public static final int rmask = 4;
    /** u32 */
    public static final int gmask = 8;
    /** u32 */
    public static final int bmask = 12;
    /** u32 */
    public static final int amask = 16;
    /** u8 */
    public static final int rshift = 20;
    /** u8 */
    public static final int gshift = 21;
    /** u8 */
    public static final int bshift = 22;
    /** u8 */
    public static final int ashift = 23;
    /** u8 */
    public static final int rmax = 24;
    /** u8 */
    public static final int gmax = 25;
    /** u8 */
    public static final int bmax = 26;
    /** u8 */
    public static final int amax = 27;
    /** u8 */
    public static final int rbits = 28;
    /** u8 */
    public static final int gbits = 29;
    /** u8 */
    public static final int bbits = 30;
    /** u8 */
    public static final int abits = 31;
}
