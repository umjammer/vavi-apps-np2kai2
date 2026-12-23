// ported from np2kai: fdd/sxsihdd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NHDHDR
 */
public final class NHDHDR {

    private NHDHDR() {}

    public static final int SIZEOF = 512;

    /** s8[16] */
    public static final int sig = 0;
    /** s8[256] */
    public static final int comment = 16;
    /** u8[4] */
    public static final int headersize = 272;
    /** u8[4] */
    public static final int cylinders = 276;
    /** u8[2] */
    public static final int surfaces = 280;
    /** u8[2] */
    public static final int sectors = 282;
    /** u8[2] */
    public static final int sectorsize = 284;
    /** u8[226] */
    public static final int reserved = 286;
}
