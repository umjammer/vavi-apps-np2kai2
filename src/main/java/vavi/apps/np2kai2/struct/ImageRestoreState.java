// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ImageRestoreState
 */
public final class ImageRestoreState {

    private ImageRestoreState() {}

    public static final int SIZEOF = 36;

    /** u32 */
    public static final int x = 0;
    /** u32 */
    public static final int y = 4;
    /** u32 */
    public static final int width = 8;
    /** u32 */
    public static final int height = 12;
    /** u32 */
    public static final int pixel_index = 16;
    /** u32 */
    public static final int input_column = 20;
    /** u32 */
    public static final int input_row = 24;
    /** u8 */
    public static final int byte_phase = 28;
    /** u8[3] */
    public static final int byte_accumulator = 29;
    /** bool */
    public static final int xor_pixels = 32;
    /** u8 */
    public static final int direction = 33;
    /** bool */
    public static final int has_rop = 34;
    /** u8 */
    public static final int rop = 35;
}
