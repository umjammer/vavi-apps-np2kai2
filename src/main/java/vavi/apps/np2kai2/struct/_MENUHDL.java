// ported from np2kai: embed/menubase/menusys.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MENUHDL
 */
public final class _MENUHDL {

    private _MENUHDL() {}

    public static final int SIZEOF = 64;

    /** struct _MENUHDL* */
    public static final int chain = 0;
    /** struct _MENUHDL* */
    public static final int next = 4;
    /** struct _MENUHDL* */
    public static final int child = 8;
    /** u16 */
    public static final int id = 12;
    /** u16 */
    public static final int flag = 14;
    /** struct RECT_T */
    public static final int rct = 16;
    /** s8[32] */
    public static final int string = 32;
}
