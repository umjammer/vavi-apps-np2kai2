// ported from np2kai: cbus/smpu98.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SMPU98
 */
public final class _SMPU98 {

    private _SMPU98() {}

    public static final int SIZEOF = 2656;

    /** u8 */
    public static final int enable = 0;
    /** u8 */
    public static final int portBready = 1;
    /** u8 */
    public static final int muteB = 2;
    /** u16 */
    public static final int port = 4;
    /** u8 */
    public static final int irqnum = 6;
    /** u8 */
    public static final int data = 7;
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
    /** u16 */
    public static final int native_status = 1316;
    /** u16 */
    public static final int native_intmask = 1318;
    /** u16[32] */
    public static final int native_immbuf_w = 1320;
    /** s32 */
    public static final int native_immbuf_w_pos = 1384;
    /** s32 */
    public static final int native_immbuf_w_len = 1388;
    /** u16[16] */
    public static final int native_immbuf_r = 1392;
    /** s32 */
    public static final int native_immbuf_r_pos = 1424;
    /** s32 */
    public static final int native_immbuf_r_len = 1428;
    /** u16[32] */
    public static final int native_seqbuf_w = 1432;
    /** s32 */
    public static final int native_seqbuf_w_pos = 1496;
    /** s32 */
    public static final int native_seqbuf_w_len = 1500;
    /** u16[32] */
    public static final int native_seqbuf_r = 1504;
    /** s32 */
    public static final int native_seqbuf_r_pos = 1568;
    /** s32 */
    public static final int native_seqbuf_r_len = 1572;
    /** u16[16] */
    public static final int native_monbuf = 1576;
    /** s32 */
    public static final int native_monbuf_pos = 1608;
    /** s32 */
    public static final int native_monbuf_len = 1612;
    /** u8 */
    public static final int native_lastmsg = 1616;
    /** u8 */
    public static final int native_runningmsg = 1617;
    /** u8 */
    public static final int native_linenum = 1618;
    /** u8 */
    public static final int native_portnum = 1619;
    /** u8[1024] */
    public static final int native_tmpbuf = 1620;
    /** u8[2] */
    public static final int native_immread_lastmsg = 2644;
    /** u16[2] */
    public static final int native_immread_portbuf = 2646;
    /** u16[2] */
    public static final int native_immread_phase = 2650;
}
