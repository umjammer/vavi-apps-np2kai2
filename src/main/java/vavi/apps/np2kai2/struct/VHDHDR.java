// ported from np2kai: fdd/sxsihdd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VHDHDR
 */
public final class VHDHDR {

    private VHDHDR() {}

    public static final int SIZEOF = 220;

    /** s8[3] */
    public static final int sig = 0;
    /** s8[4] */
    public static final int ver = 3;
    /** s8 */
    public static final int delimita = 7;
    /** s8[128] */
    public static final int comment = 8;
    /** u8[4] */
    public static final int padding1 = 136;
    /** u8[2] */
    public static final int mbsize = 140;
    /** u8[2] */
    public static final int sectorsize = 142;
    /** u8 */
    public static final int sectors = 144;
    /** u8 */
    public static final int surfaces = 145;
    /** u8[2] */
    public static final int cylinders = 146;
    /** u8[4] */
    public static final int totals = 148;
    /** u8[68] */
    public static final int padding2 = 152;
}
