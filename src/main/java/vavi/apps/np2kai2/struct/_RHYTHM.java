// ported from np2kai: sound/rhythm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _RHYTHM
 */
public final class _RHYTHM {

    private _RHYTHM() {}

    public static final int SIZEOF = 164;

    /** struct PMIXHDR */
    public static final int hdr = 0;
    /** struct PMIXTRK[6] */
    public static final int trk = 8;
    /** u32 */
    public static final int vol = 152;
    /** u8[8] */
    public static final int trkvol = 156;
}
