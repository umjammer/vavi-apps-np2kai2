// ported from np2kai: cbus/ideio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _IDEDRV
 */
public final class _IDEDRV {

    private _IDEDRV() {}

    public static final int SIZEOF = 6524;

    /** u8 */
    public static final int sxsidrv = 0;
    /** u8 */
    public static final int wp = 1;
    /** u8 */
    public static final int dr = 2;
    /** u8 */
    public static final int hd = 3;
    /** u8 */
    public static final int sc = 4;
    /** u8 */
    public static final int sn = 5;
    /** u16 */
    public static final int cy = 6;
    /** u8 */
    public static final int cmd = 8;
    /** u8 */
    public static final int status = 9;
    /** u8 */
    public static final int error = 10;
    /** u8 */
    public static final int ctrl = 11;
    /** u8 */
    public static final int device = 12;
    /** u8 */
    public static final int surfaces = 13;
    /** u8 */
    public static final int sectors = 14;
    /** u8 */
    public static final int bufdir = 15;
    /** u8 */
    public static final int buftc = 16;
    /** u8 */
    public static final int mulcnt = 17;
    /** u8 */
    public static final int multhr = 18;
    /** u8 */
    public static final int mulmode = 19;
    /** u8 */
    public static final int media = 20;
    /** u8 */
    public static final int sk = 21;
    /** u16 */
    public static final int asc = 22;
    /** u32 */
    public static final int sector = 24;
    /** u32 */
    public static final int nsectors = 28;
    /** u16 */
    public static final int secsize = 32;
    /** u16 */
    public static final int dmy = 34;
    /** u32 */
    public static final int bufpos = 36;
    /** u32 */
    public static final int bufsize = 40;
    /** u8[4096] */
    public static final int buf = 44;
    /** u32 */
    public static final int daflag = 4140;
    /** u32 */
    public static final int dacurpos = 4144;
    /** u32 */
    public static final int dalength = 4148;
    /** u32 */
    public static final int dabufrem = 4152;
    /** u8[2352] */
    public static final int dabuf = 4156;
    /** u8 */
    public static final int davolume = 6508;
    /** u8 */
    public static final int damsfbcd = 6509;
    /** u8 */
    public static final int lba48mode = 6510;
    /** u8[8] */
    public static final int lba48 = 6511;
    /** u16 */
    public static final int lba48sc = 6520;
}
