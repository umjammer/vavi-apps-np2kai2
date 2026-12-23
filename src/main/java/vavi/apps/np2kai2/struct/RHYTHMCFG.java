// ported from np2kai: sound/rhythmc.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct RHYTHMCFG
 */
public final class RHYTHMCFG {

    private RHYTHMCFG() {}

    public static final int SIZEOF = 444;

    /** u32 */
    public static final int rate = 0;
    /** u32 */
    public static final int pcmexist = 4;
    /** struct PMIXDAT[6] */
    public static final int pcm = 8;
    /** u32 */
    public static final int vol = 56;
    /** u32[96] */
    public static final int voltbl = 60;
}
