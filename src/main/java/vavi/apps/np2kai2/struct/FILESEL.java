// ported from np2kai: embed/menu/filesel.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FILESEL
 */
public final class FILESEL {

    private FILESEL() {}

    public static final int SIZEOF = 4116;

    /** bool */
    public static final int result = 0;
    /** struct _LISTARRAY* */
    public static final int flist = 4;
    /** struct _FLIST* */
    public static final int fbase = 8;
    /** s8* */
    public static final int filter = 12;
    /** s8* */
    public static final int ext = 16;
    /** s8[4096] */
    public static final int path = 20;
}
