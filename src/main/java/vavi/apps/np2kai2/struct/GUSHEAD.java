// ported from np2kai: sound/vermouth/midinst.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GUSHEAD
 */
public final class GUSHEAD {

    private GUSHEAD() {}

    public static final int SIZEOF = 239;

    /** s8[12] */
    public static final int sig = 0;
    /** s8[10] */
    public static final int id = 12;
    /** s8[60] */
    public static final int description = 22;
    /** u8 */
    public static final int instruments = 82;
    /** u8 */
    public static final int voice = 83;
    /** u8 */
    public static final int channels = 84;
    /** u8[2] */
    public static final int waveforms = 85;
    /** u8[2] */
    public static final int volume = 87;
    /** u8[4] */
    public static final int datasize = 89;
    /** u8[36] */
    public static final int reserved1 = 93;
    /** u8[2] */
    public static final int instrument = 129;
    /** u8[16] */
    public static final int instname = 131;
    /** u8[4] */
    public static final int instsize = 147;
    /** u8 */
    public static final int layers = 151;
    /** u8[40] */
    public static final int reserved2 = 152;
    /** u8 */
    public static final int layerdupe = 192;
    /** u8 */
    public static final int layer = 193;
    /** u8[4] */
    public static final int layersize = 194;
    /** u8 */
    public static final int layersamples = 198;
    /** u8[40] */
    public static final int reserved3 = 199;
}
