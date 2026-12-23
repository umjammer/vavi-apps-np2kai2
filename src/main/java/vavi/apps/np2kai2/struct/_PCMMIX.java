// ported from np2kai: sound/pcmmix.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCMMIX
 */
public final class _PCMMIX {

    private _PCMMIX() {}

    public static final int SIZEOF = 32;

    /** struct PMIXHDR */
    public static final int hdr = 0;
    /** struct PMIXTRK[1] */
    public static final int trk = 8;
}
