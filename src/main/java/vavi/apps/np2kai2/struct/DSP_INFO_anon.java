// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DSP_INFO_anon
 */
public final class DSP_INFO_anon {

    private DSP_INFO_anon() {}

    public static final int SIZEOF = 72;

    /** u8[64] */
    public static final int data = 0;
    /** u32 */
    public static final int datalen = 64;
    /** u32 */
    public static final int reserved = 68;
}
