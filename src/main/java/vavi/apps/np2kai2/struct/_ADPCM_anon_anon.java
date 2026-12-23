// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _ADPCM_anon_anon
 */
public final class _ADPCM_anon_anon {

    private _ADPCM_anon_anon() {}

    public static final int SIZEOF = 196624;

    /** u8[131072] */
    public static final int dummy = 0;
    /** u8 */
    public static final int cpufifocur = 131072;
    /** u8[3] */
    public static final int padding = 131073;
    /** u32 */
    public static final int cpufiford = 131076;
    /** u32 */
    public static final int cpufifowr = 131080;
    /** u32 */
    public static final int cpufifocount = 131084;
    /** u8[65536] */
    public static final int cpufifo = 131088;
}
