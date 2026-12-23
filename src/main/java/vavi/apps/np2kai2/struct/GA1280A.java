// ported from np2kai: wab/ga1280a.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GA1280A
 */
public final class GA1280A {

    private GA1280A() {}

    public static final int SIZEOF = 148;

    /** u8 */
    public static final int enabled = 0;
    /** u8 */
    public static final int active = 1;
    /** u32 */
    public static final int updated = 4;
    /** u32 */
    public static final int paletteUpdated = 8;
    /** u32 */
    public static final int width = 12;
    /** u32 */
    public static final int height = 16;
    /** struct  */
    public static final int reg = 20;
}
