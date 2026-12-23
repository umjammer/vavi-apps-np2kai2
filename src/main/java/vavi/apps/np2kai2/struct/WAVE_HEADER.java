// ported from np2kai: sound/getsnd/getwave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WAVE_HEADER
 */
public final class WAVE_HEADER {

    private WAVE_HEADER() {}

    public static final int SIZEOF = 8;

    /** s8[4] */
    public static final int head = 0;
    /** u8[4] */
    public static final int size = 4;
}
