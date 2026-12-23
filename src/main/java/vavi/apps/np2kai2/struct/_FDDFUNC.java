// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FDDFUNC
 */
public final class _FDDFUNC {

    private _FDDFUNC() {}

    public static final int SIZEOF = 52;

    /** fn* */
    public static final int eject = 0;
    /** fn* */
    public static final int diskaccess = 4;
    /** fn* */
    public static final int seek = 8;
    /** fn* */
    public static final int seeksector = 12;
    /** fn* */
    public static final int readdiag = 16;
    /** fn* */
    public static final int read = 20;
    /** fn* */
    public static final int write = 24;
    /** fn* */
    public static final int readid = 28;
    /** fn* */
    public static final int writeid = 32;
    /** fn* */
    public static final int formatinit = 36;
    /** fn* */
    public static final int formating = 40;
    /** fn* */
    public static final int isformating = 44;
    /** bool */
    public static final int fdcresult = 48;
}
