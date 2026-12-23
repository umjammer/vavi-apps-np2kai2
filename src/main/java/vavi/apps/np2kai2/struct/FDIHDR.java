// ported from np2kai: diskimage/fd/fdd_xdf.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FDIHDR
 */
public final class FDIHDR {

    private FDIHDR() {}

    public static final int SIZEOF = 32;

    /** u8[4] */
    public static final int dummy = 0;
    /** u8[4] */
    public static final int fddtype = 4;
    /** u8[4] */
    public static final int headersize = 8;
    /** u8[4] */
    public static final int fddsize = 12;
    /** u8[4] */
    public static final int sectorsize = 16;
    /** u8[4] */
    public static final int sectors = 20;
    /** u8[4] */
    public static final int surfaces = 24;
    /** u8[4] */
    public static final int cylinders = 28;
}
