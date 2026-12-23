// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PatternExpandState
 */
public final class PatternExpandState {

    private PatternExpandState() {}

    public static final int SIZEOF = 40;

    /** u32 */
    public static final int x = 0;
    /** u32 */
    public static final int y = 4;
    /** u32 */
    public static final int width = 8;
    /** u32 */
    public static final int height = 12;
    /** u32 */
    public static final int row = 16;
    /** u32 */
    public static final int column = 20;
    /** u8 */
    public static final int word_phase = 24;
    /** u16 */
    public static final int source_word = 26;
    /** u32 */
    public static final int foreground_color = 28;
    /** u32 */
    public static final int background_color = 32;
    /** u8 */
    public static final int foreground_mix = 36;
    /** u8 */
    public static final int background_mix = 37;
    /** bool */
    public static final int opaque = 38;
}
