// ported from np2kai: sound/vermouth/midiout.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MIDIMOD
 */
public final class _MIDIMOD {

    private _MIDIMOD() {}

    public static final int SIZEOF = 2068;

    /** u32 */
    public static final int samprate = 0;
    /** u32 */
    public static final int lockcount = 4;
    /** struct _INSTRUMENT**[256] */
    public static final int tone = 8;
    /** struct _TONECFG*[256] */
    public static final int tonecfg = 1032;
    /** struct _PATHLIST* */
    public static final int pathlist = 2056;
    /** struct _LISTARRAY* */
    public static final int pathtbl = 2060;
    /** struct _LISTARRAY* */
    public static final int namelist = 2064;
}
