// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct StreamState
 */
public final class StreamState {

    private StreamState() {}

    public static final int SIZEOF = 104;

    /** u32 */
    public static final int kind = 0;
    /** struct ImageRestoreState */
    public static final int image = 4;
    /** struct PixelReadState */
    public static final int pixel = 40;
    /** struct PatternExpandState */
    public static final int pattern = 64;
}
