// ported from np2kai: cbus/pc9861k.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PC9861CH
 */
public final class _PC9861CH {

    private _PC9861CH() {}

    public static final int SIZEOF = 24;

    /** u8 */
    public static final int result = 0;
    /** u8 */
    public static final int data = 1;
    /** u8 */
    public static final int signal = 2;
    /** u8 */
    public static final int send = 3;
    /** u32 */
    public static final int pos = 4;
    /** u32 */
    public static final int dummyinst = 8;
    /** u32 */
    public static final int speed = 12;
    /** s32 */
    public static final int clk = 16;
    /** u8 */
    public static final int dip = 20;
    /** u8 */
    public static final int vect = 21;
    /** u8 */
    public static final int irq = 22;
}
