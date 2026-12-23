// ported from np2kai: cbus/mpu98ii.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MPU98II
 */
public final class _MPU98II {

    private _MPU98II() {}

    public static final int SIZEOF = 1316;

    /** u8 */
    public static final int enable = 0;
    /** u16 */
    public static final int port = 2;
    /** u8 */
    public static final int irqnum = 4;
    /** u8 */
    public static final int data = 5;
    /** u32 */
    public static final int xferclock = 8;
    /** s32 */
    public static final int stepclock = 12;
    /** u8 */
    public static final int intphase = 16;
    /** u8 */
    public static final int intreq = 17;
    /** u8 */
    public static final int hclk_rem = 18;
    /** u8 */
    public static final int hclk_cnt = 19;
    /** u8[4] */
    public static final int hclk_step = 20;
    /** u8 */
    public static final int acttr = 24;
    /** u8 */
    public static final int status = 25;
    /** u8 */
    public static final int mode = 26;
    /** u8 */
    public static final int flag1 = 27;
    /** u8 */
    public static final int flag2 = 28;
    /** u8 */
    public static final int tempo = 29;
    /** u8 */
    public static final int reltempo = 30;
    /** u8 */
    public static final int curtempo = 31;
    /** u8 */
    public static final int inttimebase = 32;
    /** u8 */
    public static final int recvevent = 33;
    /** u8 */
    public static final int remainstep = 34;
    /** u8 */
    public static final int syncmode = 35;
    /** u8 */
    public static final int metromode = 36;
    /** u8 */
    public static final int midipermetero = 37;
    /** u8 */
    public static final int meteropermeas = 38;
    /** u8 */
    public static final int sendplaycnt = 39;
    /** u32 */
    public static final int accch = 40;
    /** struct MPURECV */
    public static final int r = 44;
    /** struct MPUCMDS */
    public static final int cmd = 180;
    /** struct MPUTR[8] */
    public static final int tr = 704;
    /** struct MPUCMDS */
    public static final int cond = 792;
}
