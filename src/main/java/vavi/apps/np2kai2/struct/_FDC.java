// ported from np2kai: io/fdc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FDC
 */
public final class _FDC {

    private _FDC() {}

    public static final int SIZEOF = 32892;

    /** u8 */
    public static final int equip = 0;
    /** u8 */
    public static final int support144 = 1;
    /** u8 */
    public static final int ctrlfd = 2;
    /** u8 */
    public static final int padding = 3;
    /** u8 */
    public static final int us = 4;
    /** u8 */
    public static final int hd = 5;
    /** u8 */
    public static final int mt = 6;
    /** u8 */
    public static final int mf = 7;
    /** u8 */
    public static final int sk = 8;
    /** u8 */
    public static final int eot = 9;
    /** u8 */
    public static final int gpl = 10;
    /** u8 */
    public static final int dtl = 11;
    /** u8 */
    public static final int C = 12;
    /** u8 */
    public static final int H = 13;
    /** u8 */
    public static final int R = 14;
    /** u8 */
    public static final int N = 15;
    /** u8 */
    public static final int srt = 16;
    /** u8 */
    public static final int hut = 17;
    /** u8 */
    public static final int hlt = 18;
    /** u8 */
    public static final int nd = 19;
    /** u8 */
    public static final int stp = 20;
    /** u8 */
    public static final int ncn = 21;
    /** u8 */
    public static final int sc = 22;
    /** u8 */
    public static final int d = 23;
    /** u8 */
    public static final int status = 24;
    /** u8 */
    public static final int intreq = 25;
    /** u8 */
    public static final int lastdata = 26;
    /** u8 */
    public static final int tc = 27;
    /** u8 */
    public static final int crcn = 28;
    /** u8 */
    public static final int ctrlreg = 29;
    /** u8 */
    public static final int chgreg = 30;
    /** u8 */
    public static final int reg144 = 31;
    /** u32[4] */
    public static final int stat = 32;
    /** u8[4] */
    public static final int treg = 48;
    /** u8[4] */
    public static final int rpm = 52;
    /** s32 */
    public static final int event = 56;
    /** s32 */
    public static final int cmdp = 60;
    /** s32 */
    public static final int cmdcnt = 64;
    /** s32 */
    public static final int datp = 68;
    /** s32 */
    public static final int datcnt = 72;
    /** s32 */
    public static final int bufp = 76;
    /** s32 */
    public static final int bufcnt = 80;
    /** u8 */
    public static final int cmd = 84;
    /** u8[15] */
    public static final int cmds = 85;
    /** u8[16] */
    public static final int data = 100;
    /** u8[32768] */
    public static final int buf = 116;
    /** u8[4] */
    public static final int int_timer = 32884;
    /** u8[4] */
    public static final int int_stat = 32888;
}
