// ported from np2kai: embed/menubase/menudlg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DLGHDL
 */
public final class _DLGHDL {

    private _DLGHDL() {}

    public static final int SIZEOF = 56;

    /** s32 */
    public static final int type = 0;
    /** u16 */
    public static final int id = 4;
    /** u16 */
    public static final int flag = 6;
    /** u16 */
    public static final int page = 8;
    /** u16 */
    public static final int group = 10;
    /** struct RECT_T */
    public static final int rect = 12;
    /** struct _DLGPRM* */
    public static final int prm = 28;
    /** s32 */
    public static final int prmcnt = 32;
    /** s32 */
    public static final int val = 36;
    /** struct _VRAMHDL* */
    public static final int vram = 40;
    /** struct  */
    public static final int c = 44;
}
