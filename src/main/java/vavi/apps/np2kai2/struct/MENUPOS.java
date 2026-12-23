// ported from np2kai: embed/menubase/menusys.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MENUPOS
 */
public final class MENUPOS {

    private MENUPOS() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int depth = 0;
    /** s32 */
    public static final int pos = 4;
    /** struct _MSYSWND* */
    public static final int wnd = 8;
    /** struct _MENUHDL* */
    public static final int menu = 12;
}
