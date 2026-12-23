// ported from np2kai: sound/getsnd/getwave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct RIFF_HEADER
 */
public final class RIFF_HEADER {

    private RIFF_HEADER() {}

    public static final int SIZEOF = 12;

    /** s8[4] */
    public static final int head = 0;
    /** u8[4] */
    public static final int size = 4;
    /** s8[4] */
    public static final int fmt = 8;
}
