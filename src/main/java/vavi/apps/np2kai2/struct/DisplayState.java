// ported from np2kai: wab/cirrus_vga.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DisplayState
 */
public final class DisplayState {

    private DisplayState() {}

    public static final int SIZEOF = 24;

    /** struct DisplaySurface* */
    public static final int surface = 0;
    /** void* */
    public static final int opaque = 4;
    /** struct DisplayChangeListener* */
    public static final int listeners = 8;
    /** fn* */
    public static final int mouse_set = 12;
    /** fn* */
    public static final int cursor_define = 16;
    /** struct DisplayState* */
    public static final int next = 20;
}
