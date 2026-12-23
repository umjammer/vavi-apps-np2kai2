// ported from np2kai: sound/getsnd/getwave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WAVE_INFOS
 */
public final class WAVE_INFOS {

    private WAVE_INFOS() {}

    public static final int SIZEOF = 16;

    /** u8[2] */
    public static final int format = 0;
    /** u8[2] */
    public static final int channel = 2;
    /** u8[4] */
    public static final int rate = 4;
    /** u8[4] */
    public static final int rps = 8;
    /** u8[2] */
    public static final int block = 12;
    /** u8[2] */
    public static final int bit = 14;
}
