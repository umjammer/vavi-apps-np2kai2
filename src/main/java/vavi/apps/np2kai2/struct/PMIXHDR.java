// ported from np2kai: sound/pcmmix.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PMIXHDR
 */
public final class PMIXHDR {

    private PMIXHDR() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int playing = 0;
    /** u32 */
    public static final int enable = 4;
}
