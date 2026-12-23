// ported from np2kai: sound/pcm86.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCM86
 */
public final class _PCM86 {

    private _PCM86() {}

    public static final int SIZEOF = 65648;

    /** s32 */
    public static final int divremain = 0;
    /** s32 */
    public static final int div = 4;
    /** s32 */
    public static final int div2 = 8;
    /** s32 */
    public static final int smp = 12;
    /** s32 */
    public static final int lastsmp = 16;
    /** s32 */
    public static final int smp_l = 20;
    /** s32 */
    public static final int lastsmp_l = 24;
    /** s32 */
    public static final int smp_r = 28;
    /** s32 */
    public static final int lastsmp_r = 32;
    /** u32 */
    public static final int readpos = 36;
    /** u32 */
    public static final int wrtpos = 40;
    /** s32 */
    public static final int realbuf = 44;
    /** s32 */
    public static final int virbuf = 48;
    /** s32 */
    public static final int rescue = 52;
    /** s32 */
    public static final int fifosize = 56;
    /** s32 */
    public static final int volume = 60;
    /** s32 */
    public static final int vol5 = 64;
    /** u32 */
    public static final int stepmask = 80;
    /** u8 */
    public static final int fifo = 84;
    /** u8 */
    public static final int soundflags = 85;
    /** u8 */
    public static final int dactrl = 86;
    /** u8 */
    public static final int _write = 87;
    /** u8 */
    public static final int stepbit = 88;
    /** u8 */
    public static final int irq = 89;
    /** u8 */
    public static final int reqirq = 90;
    /** u8 */
    public static final int irqflag = 91;
    /** u8[65536] */
    public static final int buffer = 92;
    /** u32 */
    public static final int rateval = 65628;
    /** u64 */
    public static final int lastclock = 65632;
    /** u64 */
    public static final int stepclock = 65640;
}
