// ported from np2kai: statsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2FHDR
 */
public final class NP2FHDR {

    private NP2FHDR() {}

    public static final int SIZEOF = 48;

    /** s8[16] */
    public static final int name = 0;
    /** s8[28] */
    public static final int vername = 16;
    /** u32 */
    public static final int ver = 44;
}
