// ported from np2kai: wab/cirrus_vga.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DisplayChangeListener
 */
public final class DisplayChangeListener {

    private DisplayChangeListener() {}

    public static final int SIZEOF = 48;

    /** s32 */
    public static final int idle = 0;
    /** u64 */
    public static final int gui_timer_interval = 8;
    /** fn* */
    public static final int dpy_update = 16;
    /** fn* */
    public static final int dpy_resize = 20;
    /** fn* */
    public static final int dpy_setdata = 24;
    /** fn* */
    public static final int dpy_refresh = 28;
    /** fn* */
    public static final int dpy_copy = 32;
    /** fn* */
    public static final int dpy_fill = 36;
    /** fn* */
    public static final int dpy_text_cursor = 40;
    /** struct DisplayChangeListener* */
    public static final int next = 44;
}
