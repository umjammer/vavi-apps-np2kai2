// ported from np2kai: embed/menubase/menudlg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MENUDLG
 */
public final class _MENUDLG {

    private _MENUDLG() {}

    public static final int SIZEOF = 60;

    /** struct _VRAMHDL* */
    public static final int vram = 0;
    /** struct _LISTARRAY* */
    public static final int dlg = 4;
    /** struct _LISTARRAY* */
    public static final int res = 8;
    /** s32 */
    public static final int locked = 12;
    /** s32 */
    public static final int closing = 16;
    /** s32 */
    public static final int sx = 20;
    /** s32 */
    public static final int sy = 24;
    /** void* */
    public static final int font = 28;
    /** u16 */
    public static final int page = 32;
    /** u16 */
    public static final int group = 34;
    /** fn* */
    public static final int proc = 36;
    /** s32 */
    public static final int dragflg = 40;
    /** s32 */
    public static final int btn = 44;
    /** s32 */
    public static final int lastx = 48;
    /** s32 */
    public static final int lasty = 52;
    /** u16 */
    public static final int lastid = 56;
}
