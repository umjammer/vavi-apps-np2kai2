// ported from np2kai: embed/menubase/menusys.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MSYSITEM
 */
public final class MSYSITEM {

    private MSYSITEM() {}

    public static final int SIZEOF = 12;

    /** s8* */
    public static final int string = 0;
    /** struct MSYSITEM* */
    public static final int child = 4;
    /** u16 */
    public static final int id = 8;
    /** u16 */
    public static final int flag = 10;
}
