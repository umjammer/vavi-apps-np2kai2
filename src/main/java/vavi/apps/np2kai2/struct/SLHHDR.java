// ported from np2kai: fdd/sxsihdd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SLHHDR
 */
public final class SLHHDR {

    private SLHHDR() {}

    public static final int SIZEOF = 96;

    /** s8[4] */
    public static final int sig = 0;
    /** u8[8] */
    public static final int drvsize = 4;
    /** u8[4] */
    public static final int sectorsize = 12;
    /** u8[4] */
    public static final int cylinders = 16;
    /** u8[4] */
    public static final int surfaces = 20;
    /** u8[4] */
    public static final int sectors = 24;
    /** u8[20] */
    public static final int serialnum = 28;
    /** u8[8] */
    public static final int revision = 48;
    /** s8[40] */
    public static final int model = 56;
}
