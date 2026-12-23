// ported from np2kai: sound/vermouth/midinst.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GUSWAVE
 */
public final class GUSWAVE {

    private GUSWAVE() {}

    public static final int SIZEOF = 96;

    /** u8[7] */
    public static final int wavename = 0;
    /** u8 */
    public static final int fractions = 7;
    /** u8[4] */
    public static final int datasize = 8;
    /** u8[4] */
    public static final int loopstart = 12;
    /** u8[4] */
    public static final int loopend = 16;
    /** u8[2] */
    public static final int samprate = 20;
    /** u8[4] */
    public static final int freqlow = 22;
    /** u8[4] */
    public static final int freqhigh = 26;
    /** u8[4] */
    public static final int freqroot = 30;
    /** u8[2] */
    public static final int tune = 34;
    /** u8 */
    public static final int balance = 36;
    /** u8[6] */
    public static final int env = 37;
    /** u8[6] */
    public static final int envpos = 43;
    /** u8 */
    public static final int tre_sweep = 49;
    /** u8 */
    public static final int tre_rate = 50;
    /** u8 */
    public static final int tre_depth = 51;
    /** u8 */
    public static final int vib_sweep = 52;
    /** u8 */
    public static final int vib_rate = 53;
    /** u8 */
    public static final int vib_depth = 54;
    /** u8 */
    public static final int mode = 55;
    /** u8[2] */
    public static final int scalefreq = 56;
    /** u8[2] */
    public static final int scalefactor = 58;
    /** u8[36] */
    public static final int reserved = 60;
}
