// ported from np2kai: sdl/ini.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _INIARG
 */
public final class _INIARG {

    private _INIARG() {}

    public static final int SIZEOF = 16;

    /** s8* */
    public static final int title = 0;
    /** struct INITBL* */
    public static final int tbl = 4;
    /** struct INITBL* */
    public static final int tblterm = 8;
    /** u32 */
    public static final int count = 12;
}
