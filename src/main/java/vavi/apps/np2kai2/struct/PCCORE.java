// ported from np2kai: pccore.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PCCORE
 */
public final class PCCORE {

    private PCCORE() {}

    public static final int SIZEOF = 36;

    /** u32 */
    public static final int baseclock = 0;
    /** u32 */
    public static final int multiple = 4;
    /** u8 */
    public static final int cpumode = 8;
    /** u8 */
    public static final int model = 9;
    /** u8 */
    public static final int hddif = 10;
    /** u16 */
    public static final int extmem = 12;
    /** u8[3] */
    public static final int dipsw = 14;
    /** u8 */
    public static final int rom = 17;
    /** u32 */
    public static final int sound = 20;
    /** u32 */
    public static final int device = 24;
    /** u32 */
    public static final int realclock = 28;
    /** u32 */
    public static final int maxmultiple = 32;
}
