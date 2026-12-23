// ported from np2kai: embed/menubase/menudlg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MENUPRM
 */
public final class MENUPRM {

    private MENUPRM() {}

    public static final int SIZEOF = 28;

    /** s32 */
    public static final int type = 0;
    /** u16 */
    public static final int id = 4;
    /** u16 */
    public static final int flg = 6;
    /** void* */
    public static final int arg = 8;
    /** s32 */
    public static final int posx = 12;
    /** s32 */
    public static final int posy = 16;
    /** s32 */
    public static final int width = 20;
    /** s32 */
    public static final int height = 24;
}
