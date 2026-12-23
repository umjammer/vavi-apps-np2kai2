// ported from np2kai: embed/menubase/menusys.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MSYSWND
 */
public final class _MSYSWND {

    private _MSYSWND() {}

    public static final int SIZEOF = 16;

    /** struct _VRAMHDL* */
    public static final int vram = 0;
    /** struct _MENUHDL* */
    public static final int menu = 4;
    /** s32 */
    public static final int items = 8;
    /** s32 */
    public static final int focus = 12;
}
