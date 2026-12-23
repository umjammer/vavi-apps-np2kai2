// ported from np2kai: embed/menubase/menusys.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MENUSYS
 */
public final class MENUSYS {

    private MENUSYS() {}

    public static final int SIZEOF = 300;

    /** struct _MSYSWND[8] */
    public static final int wnd = 0;
    /** struct _LISTARRAY* */
    public static final int res = 128;
    /** struct _MENUHDL* */
    public static final int lastres = 132;
    /** struct _MENUHDL* */
    public static final int root = 136;
    /** u16 */
    public static final int icon = 140;
    /** u16 */
    public static final int style = 142;
    /** fn* */
    public static final int cmd = 144;
    /** s32 */
    public static final int depth = 148;
    /** s32 */
    public static final int opened = 152;
    /** s32 */
    public static final int lastdepth = 156;
    /** s32 */
    public static final int lastpos = 160;
    /** s32 */
    public static final int popupx = 164;
    /** s32 */
    public static final int popupy = 168;
    /** s8[128] */
    public static final int title = 172;
}
