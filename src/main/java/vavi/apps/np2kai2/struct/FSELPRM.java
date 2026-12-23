// ported from np2kai: embed/menu/filesel.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FSELPRM
 */
public final class FSELPRM {

    private FSELPRM() {}

    public static final int SIZEOF = 12;

    /** s8* */
    public static final int title = 0;
    /** s8* */
    public static final int filter = 4;
    /** s8* */
    public static final int ext = 8;
}
