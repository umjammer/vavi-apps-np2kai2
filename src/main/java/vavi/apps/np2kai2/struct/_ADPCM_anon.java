// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _ADPCM_anon
 */
public final class _ADPCM_anon {

    private _ADPCM_anon() {}

    public static final int SIZEOF = 262144;

    /** u8[262144] */
    public static final int buf = 0;
    /** struct  */
    public static final int cfifo = 0;
}
