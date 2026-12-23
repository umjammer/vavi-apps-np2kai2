// ported from np2kai: sound/getsnd/getwave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WAVE_MSA_INFO
 */
public final class WAVE_MSA_INFO {

    private WAVE_MSA_INFO() {}

    public static final int SIZEOF = 6;

    /** u8[2] */
    public static final int exsize = 0;
    /** u8[2] */
    public static final int spb = 2;
    /** u8[2] */
    public static final int numcoef = 4;
}
