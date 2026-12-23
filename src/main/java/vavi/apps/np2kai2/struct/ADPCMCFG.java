// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ADPCMCFG
 */
public final class ADPCMCFG {

    private ADPCMCFG() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int rate = 0;
    /** u32 */
    public static final int vol = 4;
}
