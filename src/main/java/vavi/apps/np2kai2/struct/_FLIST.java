// ported from np2kai: embed/menu/filesel.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FLIST
 */
public final class _FLIST {

    private _FLIST() {}

    public static final int SIZEOF = 4104;

    /** struct _FLIST* */
    public static final int next = 0;
    /** u32 */
    public static final int isdir = 4;
    /** s8[4096] */
    public static final int name = 8;
}
