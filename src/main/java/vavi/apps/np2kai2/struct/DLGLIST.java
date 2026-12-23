// ported from np2kai: embed/menubase/menudlg.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DLGLIST
 */
public final class DLGLIST {

    private DLGLIST() {}

    public static final int SIZEOF = 12;

    /** void* */
    public static final int font = 0;
    /** s16 */
    public static final int fontsize = 4;
    /** s16 */
    public static final int scrollbar = 6;
    /** s16 */
    public static final int dispmax = 8;
    /** s16 */
    public static final int basepos = 10;
}
