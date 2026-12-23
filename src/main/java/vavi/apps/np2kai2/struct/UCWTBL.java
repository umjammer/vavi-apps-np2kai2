// ported from np2kai: bios/bios18.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct UCWTBL
 */
public final class UCWTBL {

    private UCWTBL() {}

    public static final int SIZEOF = 42;

    /** u8 */
    public static final int GBON_PTN = 0;
    /** u8 */
    public static final int GBBCC = 1;
    /** u8 */
    public static final int GBDOTU = 2;
    /** u8 */
    public static final int GBDSP = 3;
    /** u8[4] */
    public static final int GBCPC = 4;
    /** u8[2] */
    public static final int GBSX1 = 8;
    /** u8[2] */
    public static final int GBSY1 = 10;
    /** u8[2] */
    public static final int GBLNG1 = 12;
    /** u8[2] */
    public static final int GBWDPA = 14;
    /** u8[3][2] */
    public static final int GBRBUF = 16;
    /** u8[2] */
    public static final int GBSX2 = 22;
    /** u8[2] */
    public static final int GBSY2 = 24;
    /** u8[2] */
    public static final int GBMDOT = 26;
    /** u8[2] */
    public static final int GBCIR = 28;
    /** u8[2] */
    public static final int GBLNG2 = 30;
    /** u8[8] */
    public static final int GBMDOTI = 32;
    /** u8 */
    public static final int GBDTYP = 40;
    /** u8 */
    public static final int GBFILL = 41;
}
