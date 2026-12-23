// ported from np2kai: cbus/gpibio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GPIB
 */
public final class _GPIB {

    private _GPIB() {}

    public static final int SIZEOF = 8;

    /** u8 */
    public static final int enable = 0;
    /** u8 */
    public static final int irq = 1;
    /** u8 */
    public static final int mode = 2;
    /** u8 */
    public static final int gpibaddr = 3;
    /** u8 */
    public static final int ifcflag = 4;
    /** u16 */
    public static final int exiobase = 6;
}
