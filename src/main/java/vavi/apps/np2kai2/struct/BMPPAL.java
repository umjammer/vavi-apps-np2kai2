// ported from np2kai: vram/scrnsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BMPPAL
 */
public final class BMPPAL {

    private BMPPAL() {}

    public static final int SIZEOF = 4;

    /** u32 */
    public static final int d = 0;
    /** u8[4] */
    public static final int rgb = 0;
}
