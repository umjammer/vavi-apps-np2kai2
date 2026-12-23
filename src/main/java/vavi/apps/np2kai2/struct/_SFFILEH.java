// ported from np2kai: statsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SFFILEH
 */
public final class _SFFILEH {

    private _SFFILEH() {}

    public static final int SIZEOF = 88;

    /** struct _STFLAGH */
    public static final int sfh = 0;
    /** u32 */
    public static final int stat = 28;
    /** struct FILE* */
    public static final int fh = 32;
    /** u32 */
    public static final int secpos = 36;
    /** struct NP2FHDR */
    public static final int f = 40;
}
