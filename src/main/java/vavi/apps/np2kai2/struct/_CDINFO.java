// ported from np2kai: diskimage/cddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CDINFO
 */
public final class _CDINFO {

    private _CDINFO() {}

    public static final int SIZEOF = 13704;

    /** struct FILE* */
    public static final int fh = 0;
    /** u32 */
    public static final int trks = 4;
    /** struct _CDTRK[100] */
    public static final int trk = 8;
    /** s8[4096] */
    public static final int path = 9608;
}
