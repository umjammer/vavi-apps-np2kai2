// ported from np2kai: embed/menubase/menudlg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DLGPRM
 */
public final class _DLGPRM {

    private _DLGPRM() {}

    public static final int SIZEOF = 108;

    /** struct _DLGPRM* */
    public static final int next = 0;
    /** u16 */
    public static final int width = 4;
    /** u16 */
    public static final int num = 6;
    /** struct _VRAMHDL* */
    public static final int icon = 8;
    /** s8[96] */
    public static final int str = 12;
}
