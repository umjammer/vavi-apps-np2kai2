// ported from np2kai: network/lgy98dev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct LGY98
 */
public final class LGY98 {

    private LGY98() {}

    public static final int SIZEOF = 49208;

    /** u16 */
    public static final int base = 0;
    /** u8 */
    public static final int irq = 2;
    /** u8 */
    public static final int cmd = 3;
    /** u32 */
    public static final int start = 4;
    /** u32 */
    public static final int stop = 8;
    /** u8 */
    public static final int boundary = 12;
    /** u8 */
    public static final int tsr = 13;
    /** u8 */
    public static final int tpsr = 14;
    /** u16 */
    public static final int tcnt = 16;
    /** u16 */
    public static final int rcnt = 18;
    /** u32 */
    public static final int rsar = 20;
    /** u8 */
    public static final int rsr = 24;
    /** u8 */
    public static final int rxcr = 25;
    /** u8 */
    public static final int isr = 26;
    /** u8 */
    public static final int dcfg = 27;
    /** u8 */
    public static final int imr = 28;
    /** u8[6] */
    public static final int phys = 29;
    /** u8 */
    public static final int curpag = 35;
    /** u8[8] */
    public static final int mult = 36;
    /** s32 */
    public static final int isa_io_base = 44;
    /** u8[6] */
    public static final int macaddr = 48;
    /** u8[49152] */
    public static final int mem = 54;
}
